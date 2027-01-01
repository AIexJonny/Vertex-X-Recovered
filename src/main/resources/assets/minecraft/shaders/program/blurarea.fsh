#version 150

uniform sampler2D DiffuseSampler;
uniform float Radius;
uniform float BlurType;
uniform vec2 BlurXY;
uniform vec2 BlurCoord;
uniform float Feather;
uniform vec2 InSize;

in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec4 base = texture(DiffuseSampler, texCoord);
    float r = clamp(Radius, 0.0, 64.0);
    if (r <= 0.0) {
        fragColor = base;
        return;
    }

    vec2 spaceSize = InSize;
    if (BlurXY.x + BlurCoord.x <= InSize.x * 0.5 + 1.0 && BlurXY.y + BlurCoord.y <= InSize.y * 0.5 + 1.0) {
        spaceSize = InSize * 0.5;
    }
    vec2 p = texCoord * spaceSize;
    vec2 regionMax = BlurXY + BlurCoord;

    // 模糊区域正好铺满整屏时不做软边，否则四周会留一圈没被模糊的边框
    bool fullScreen = BlurXY.x <= 0.5 && BlurXY.y <= 0.5
            && regionMax.x >= spaceSize.x - 0.5 && regionMax.y >= spaceSize.y - 0.5;
    float mask = 1.0;
    if (!fullScreen) {
        // 软边遮罩：距离模糊矩形边界越近，模糊越弱 -> 混入原始色，
        // 避免出现生硬的矩形"方框"边界。
        vec2 dEdge = min(p - BlurXY, regionMax - p);
        float edge = min(dEdge.x, dEdge.y);
        // Feather > 0 时使用指定的硬边宽度（聊天栏用 0.5 像素 → 直角矩形）
        float feather = Feather > 0.0 ? Feather : clamp(r, 2.0, 14.0);
        mask = clamp(edge / feather, 0.0, 1.0);
        mask = mask * mask * (3.0 - 2.0 * mask);
        if (mask <= 0.0) {
            fragColor = base;
            return;
        }
    }

    int mode = int(BlurType + 0.5);
    vec2 texel = 1.0 / InSize;
    vec2 o = texel * r;

    vec4 blurred;
    if (mode == 1) {
        vec4 c00 = texture(DiffuseSampler, texCoord + vec2(-1.0, -1.0) * o);
        vec4 c01 = texture(DiffuseSampler, texCoord + vec2( 0.0, -1.0) * o);
        vec4 c02 = texture(DiffuseSampler, texCoord + vec2( 1.0, -1.0) * o);
        vec4 c10 = texture(DiffuseSampler, texCoord + vec2(-1.0,  0.0) * o);
        vec4 c11 = texture(DiffuseSampler, texCoord);
        vec4 c12 = texture(DiffuseSampler, texCoord + vec2( 1.0,  0.0) * o);
        vec4 c20 = texture(DiffuseSampler, texCoord + vec2(-1.0,  1.0) * o);
        vec4 c21 = texture(DiffuseSampler, texCoord + vec2( 0.0,  1.0) * o);
        vec4 c22 = texture(DiffuseSampler, texCoord + vec2( 1.0,  1.0) * o);

        vec4 sum = vec4(0.0);
        sum += (c00 + c02 + c20 + c22);
        sum += (c01 + c10 + c12 + c21) * 2.0;
        sum += c11 * 4.0;
        blurred = sum / 16.0;
    } else if (mode == 2) {
        float w0 = 0.252;
        float w1 = 0.153;
        float w2 = 0.034;

        vec4 sum = texture(DiffuseSampler, texCoord) * w0;
        sum += texture(DiffuseSampler, texCoord + vec2( 1.0,  0.0) * o) * w1;
        sum += texture(DiffuseSampler, texCoord + vec2(-1.0,  0.0) * o) * w1;
        sum += texture(DiffuseSampler, texCoord + vec2( 0.0,  1.0) * o) * w1;
        sum += texture(DiffuseSampler, texCoord + vec2( 0.0, -1.0) * o) * w1;
        sum += texture(DiffuseSampler, texCoord + vec2( 2.0,  0.0) * o) * w2;
        sum += texture(DiffuseSampler, texCoord + vec2(-2.0,  0.0) * o) * w2;
        sum += texture(DiffuseSampler, texCoord + vec2( 0.0,  2.0) * o) * w2;
        sum += texture(DiffuseSampler, texCoord + vec2( 0.0, -2.0) * o) * w2;
        blurred = sum;
    } else if (mode == 3) {
        vec2 d = o * 1.5;
        vec4 sum = texture(DiffuseSampler, texCoord) * 0.4;
        sum += texture(DiffuseSampler, texCoord + vec2( d.x,  d.y)) * 0.15;
        sum += texture(DiffuseSampler, texCoord + vec2(-d.x,  d.y)) * 0.15;
        sum += texture(DiffuseSampler, texCoord + vec2( d.x, -d.y)) * 0.15;
        sum += texture(DiffuseSampler, texCoord + vec2(-d.x, -d.y)) * 0.15;
        blurred = sum;
    } else if (mode == 4) {
        float TAU = 6.28318530718;
        vec2 radiusStep = r / InSize;
        vec4 color = texture(DiffuseSampler, texCoord);
        float stepAngle = TAU / 16.0;
        for (float d = 0.0; d < TAU; d += stepAngle) {
            vec2 dir = vec2(cos(d), sin(d));
            for (float i = 0.2; i <= 1.0; i += 0.2) {
                color += texture(DiffuseSampler, texCoord + dir * radiusStep * i);
            }
        }
        blurred = color / 80.0;
    } else if (mode == 5) {
        // Cross：横、竖各 7 抽样再平均，横向拖影更顺滑
        vec2 o2 = o * 2.0;
        vec2 o3 = o * 3.0;
        vec4 h = texture(DiffuseSampler, texCoord) * 0.24;
        h += (texture(DiffuseSampler, texCoord + vec2(o.x, 0.0)) + texture(DiffuseSampler, texCoord - vec2(o.x, 0.0))) * 0.2;
        h += (texture(DiffuseSampler, texCoord + vec2(o2.x, 0.0)) + texture(DiffuseSampler, texCoord - vec2(o2.x, 0.0))) * 0.13;
        h += (texture(DiffuseSampler, texCoord + vec2(o3.x, 0.0)) + texture(DiffuseSampler, texCoord - vec2(o3.x, 0.0))) * 0.05;

        vec4 v = texture(DiffuseSampler, texCoord) * 0.24;
        v += (texture(DiffuseSampler, texCoord + vec2(0.0, o.y)) + texture(DiffuseSampler, texCoord - vec2(0.0, o.y))) * 0.2;
        v += (texture(DiffuseSampler, texCoord + vec2(0.0, o2.y)) + texture(DiffuseSampler, texCoord - vec2(0.0, o2.y))) * 0.13;
        v += (texture(DiffuseSampler, texCoord + vec2(0.0, o3.y)) + texture(DiffuseSampler, texCoord - vec2(0.0, o3.y))) * 0.05;
        blurred = (h + v) * 0.5;
    } else if (mode == 6) {
        // Wide：以 2 倍半径做 3x3 格点采样，糊得更均匀、更狠
        vec2 o2 = o * 2.0;
        vec4 sum = texture(DiffuseSampler, texCoord) * 0.36;
        sum += texture(DiffuseSampler, texCoord + vec2( o2.x, 0.0)) * 0.1;
        sum += texture(DiffuseSampler, texCoord + vec2(-o2.x, 0.0)) * 0.1;
        sum += texture(DiffuseSampler, texCoord + vec2(0.0,  o2.y)) * 0.1;
        sum += texture(DiffuseSampler, texCoord + vec2(0.0, -o2.y)) * 0.1;
        sum += texture(DiffuseSampler, texCoord + vec2( o2.x,  o2.y)) * 0.06;
        sum += texture(DiffuseSampler, texCoord + vec2(-o2.x,  o2.y)) * 0.06;
        sum += texture(DiffuseSampler, texCoord + vec2( o2.x, -o2.y)) * 0.06;
        sum += texture(DiffuseSampler, texCoord + vec2(-o2.x, -o2.y)) * 0.06;
        blurred = sum;
    } else if (mode == 7) {
        // Bokeh：内外两圈环形采样，亮部会有圆斑散景感
        float TAU = 6.28318530718;
        vec2 radiusStep = r / InSize;
        vec4 color = vec4(0.0);
        for (int i = 0; i < 12; i++) {
            float a = float(i) * TAU / 12.0;
            vec2 dir = vec2(cos(a), sin(a));
            color += texture(DiffuseSampler, texCoord + dir * radiusStep * 0.55);
            color += texture(DiffuseSampler, texCoord + dir * radiusStep);
        }
        blurred = color / 24.0;
    } else {
        vec4 sum = vec4(0.0);
        sum += texture(DiffuseSampler, texCoord + vec2(-1.0, -1.0) * o);
        sum += texture(DiffuseSampler, texCoord + vec2( 0.0, -1.0) * o);
        sum += texture(DiffuseSampler, texCoord + vec2( 1.0, -1.0) * o);
        sum += texture(DiffuseSampler, texCoord + vec2(-1.0,  0.0) * o);
        sum += texture(DiffuseSampler, texCoord);
        sum += texture(DiffuseSampler, texCoord + vec2( 1.0,  0.0) * o);
        sum += texture(DiffuseSampler, texCoord + vec2(-1.0,  1.0) * o);
        sum += texture(DiffuseSampler, texCoord + vec2( 0.0,  1.0) * o);
        sum += texture(DiffuseSampler, texCoord + vec2( 1.0,  1.0) * o);
        blurred = sum / 9.0;
    }

    // The scene is already composited. Blur its RGB without spreading HUD alpha.
    fragColor = vec4(mix(base.rgb, blurred.rgb, mask), base.a);
}
