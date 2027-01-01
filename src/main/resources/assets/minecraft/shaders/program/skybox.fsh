#version 150

uniform vec4 u_Color;
uniform vec4 u_BackgroundColor;
uniform vec2 u_Resolution;
uniform vec2 u_Mouse;
uniform float u_Scale;
uniform float u_Time;
uniform float mixFactor;
uniform float u_Style;
// 相机基向量 + 半视场角正切：直接拼出世界空间视线方向，
// 不依赖视图矩阵，天空因此锚定在世界里而不是屏幕上。
uniform vec3 u_CamForward;
uniform vec3 u_CamRight;
uniform vec3 u_CamUp;
uniform vec2 u_Tan;
// 每个样式独立的两项参数，含义随样式变化（见各样式函数）
uniform float u_PA;
uniform float u_PB;

in vec2 texCoord;
out vec4 fragColor;

#define TAU 6.28318530718
#define PI 3.14159265359
#define MAX_ITER 5
#define INTENSITY 0.005

float hash21(vec2 p) {
    p = fract(p * vec2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

float hash31(vec3 p) {
    p = fract(p * 0.1031);
    p += dot(p, p.yzx + 33.33);
    return fract((p.x + p.y) * p.z);
}

vec3 hash33(vec3 p) {
    p = fract(p * vec3(0.1031, 0.1030, 0.0973));
    p += dot(p, p.yxz + 33.33);
    return fract((p.xxy + p.yxx) * p.zyx);
}

float noise2(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    vec2 u = f * f * (3.0 - 2.0 * f);
    float a = hash21(i);
    float b = hash21(i + vec2(1.0, 0.0));
    float c = hash21(i + vec2(0.0, 1.0));
    float d = hash21(i + vec2(1.0, 1.0));
    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);
}

float fbm(vec2 p) {
    float v = 0.0;
    float amp = 0.5;
    for (int i = 0; i < 4; i++) {
        v += amp * noise2(p);
        p = p * 2.03 + vec2(17.3, 9.1);
        amp *= 0.5;
    }
    return v;
}

// 三维噪声：直接对视线方向采样，
// 绕天空一周天然闭合，不存在接缝
float noise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    vec3 u = f * f * (3.0 - 2.0 * f);
    float n000 = hash31(i);
    float n100 = hash31(i + vec3(1.0, 0.0, 0.0));
    float n010 = hash31(i + vec3(0.0, 1.0, 0.0));
    float n110 = hash31(i + vec3(1.0, 1.0, 0.0));
    float n001 = hash31(i + vec3(0.0, 0.0, 1.0));
    float n101 = hash31(i + vec3(1.0, 0.0, 1.0));
    float n011 = hash31(i + vec3(0.0, 1.0, 1.0));
    float n111 = hash31(i + vec3(1.0, 1.0, 1.0));
    return mix(mix(mix(n000, n100, u.x), mix(n010, n110, u.x), u.y),
               mix(mix(n001, n101, u.x), mix(n011, n111, u.x), u.y), u.z);
}

float fbm3(vec3 p) {
    float v = 0.0;
    float amp = 0.5;
    for (int i = 0; i < 4; i++) {
        v += amp * noise3(p);
        p = p * 2.03 + vec3(17.3, 9.1, 5.7);
        amp *= 0.5;
    }
    return v;
}

// 标准 over 混合，用于星空上叠加行星与黑洞
vec4 over(vec4 dst, vec4 src) {
    float a = src.a + dst.a * (1.0 - src.a);
    vec3 c = (src.rgb * src.a + dst.rgb * dst.a * (1.0 - src.a)) / max(a, 0.0001);
    return vec4(c, a);
}

// 绕任意轴旋转向量（Rodrigues 公式），用于行星自转采样
vec3 rotateAxis(vec3 v, vec3 axis, float a) {
    float c = cos(a);
    float s = sin(a);
    return v * c + cross(axis, v) * s + axis * (dot(axis, v) * (1.0 - c));
}

// 陨石坑高度场：每个网格撒一个坑，坑沿凸起、坑内凹陷；大小随机
float craterField(vec3 p) {
    float v = 0.0;
    for (int i = 0; i < 3; i++) {
        float fi = float(i);
        vec3 pp = p * (1.0 + fi * 1.35) + fi * 13.0;
        vec3 cell = floor(pp);
        vec3 f = fract(pp) - 0.5;
        float h = hash31(cell);
        vec3 off = (hash33(cell + 7.0) - 0.5) * 0.6;
        float d = length(f - off);
        float rad = 0.08 + 0.26 * h * h;
        float rim = exp(-pow((d - rad) * 16.0, 2.0));
        float bowl = smoothstep(rad, 0.0, d);
        float amp = 0.45 - fi * 0.10;
        v += step(0.40, h) * (rim * 0.36 - bowl * 0.44) * amp * 2.0;
    }
    return v;
}

// 0: 等离子
// 直接在球面方向上做三维迭代，任意方向都连续，
// 不会像二维投影那样在极点收缩成放射状的尖点
vec4 stylePlasma(vec3 dir) {
    vec3 p = dir * (4.6 * u_Scale);
    vec3 pos = p;
    float value = 1.0;
    float timeOffset = u_Time * 0.5 + 23.0;
    float invMaxIter = 1.0 / float(MAX_ITER);

    for (int n = 0; n < MAX_ITER; n++) {
        float iterTime = timeOffset * (1.0 - (3.5 / float(n + 1)));
        pos = p + vec3(
            cos(iterTime - pos.x) + sin(iterTime + pos.y),
            sin(iterTime - pos.y) + cos(iterTime + pos.z),
            cos(iterTime - pos.z) + sin(iterTime + pos.x)
        );

        vec3 comp = p * 0.32 / max(abs(sin(pos + iterTime)), vec3(0.001));
        // 加一个软底，避免分母接近 0 时出现刀锋般的单像素亮线
        value += inversesqrt(dot(comp, comp) + 0.55);
    }

    // u_PA：细节锐度；u_PB：亮度
    value = 1.17 - pow(value * invMaxIter, u_PA);
    float pwr = value * value;
    pwr = pwr * pwr;
    pwr = pwr * pwr;

    vec3 enhanced = clamp(vec3(abs(pwr)) * u_PB + vec3(0.0, 0.35, 0.5), 0.0, 1.0);
    float lum = dot(enhanced, vec3(0.299, 0.587, 0.114));
    return vec4(vec3(lum), lum);
}

// 1: 星云
vec4 styleNebula(vec3 dir) {
    float t = u_Time * 0.12;
    vec3 p = dir * (1.25 * u_Scale);
    vec3 q = vec3(fbm3(p + vec3(0.0, t, 0.0)),
                  fbm3(p + vec3(5.2, 1.3, 2.7) - t),
                  fbm3(p + vec3(-3.1, 0.7, 8.4) + t));
    float n1 = fbm3(p + 2.4 * q + vec3(t * 0.6, -t * 0.35, t * 0.2));
    float n2 = fbm3(p * 1.8 - 1.6 * q + vec3(-t * 0.4, t * 0.25, -t * 0.3));
    // u_PA：星云浓度；u_PB：亮度
    float density = smoothstep(0.16, 0.86, (n1 * 0.78 + n2 * 0.55) * u_PA);

    vec3 deep = vec3(0.20, 0.35, 1.00);
    vec3 mid = vec3(0.85, 0.35, 1.00);
    vec3 hot = vec3(1.00, 0.75, 0.90);
    vec3 col = mix(deep, mid, smoothstep(0.20, 0.80, n1));
    col = mix(col, hot, pow(smoothstep(0.55, 1.0, n2), 2.0));
    col *= (0.7 + 1.2 * density) * u_PB;
    return vec4(col, density);
}

// 2: 极光
vec4 styleAurora(float az, float el) {
    float t = u_Time * 0.7;
    float h = clamp(el * 3.0 + 0.35, 0.0, 1.0);
    float curtain = 0.0;

    for (int i = 0; i < 3; i++) {
        float fi = float(i);
        float speed = t * (0.55 + fi * 0.3);
        float wob = fbm(vec2(az * 9.0 + fi * 13.0, speed * 0.5)) * 3.5;
        float s = sin(az * 26.0 + wob + speed * 2.0 + fi * 2.1);
        s = pow(max(s, 0.0), 2.0);
        // u_PB：光幕高度衰减
        curtain += s * exp(-h * (1.4 + fi * 1.1) * u_PB);
    }

    vec3 green = vec3(0.20, 1.00, 0.55);
    vec3 violet = vec3(0.65, 0.40, 1.00);
    float hue = clamp(h * 1.3 + 0.15 * sin(az * 6.0 + t), 0.0, 1.0);
    vec3 col = mix(green, violet, hue);
    // u_PA：整体亮度
    return vec4(col, clamp(curtain * 1.5 * u_PA, 0.0, 1.0));
}

// 3: 漩涡
vec4 styleVortex(vec3 dir) {
    float t = u_Time * 0.55;
    float r = acos(clamp(dir.y, -1.0, 1.0));
    float a = atan(dir.z, dir.x);
    // u_PA：螺旋扭曲密度；u_PB：同心环密度
    float swirl = sin(a * u_PA + r * 16.0 - t * 4.0) * 0.5 + 0.5;
    float ring = sin(r * u_PB - t * 3.0) * 0.5 + 0.5;
    float v = pow(swirl, 1.6) * (0.30 + 0.70 * pow(ring, 2.0));
    v *= smoothstep(2.8, 0.10, r);
    vec3 tint = mix(vec3(0.35, 0.75, 1.00), vec3(0.90, 0.45, 1.00), smoothstep(0.0, 2.6, r));
    return vec4(tint, clamp(v * 1.6, 0.0, 1.0));
}

// 星空：四层星点叠加，近层大而亮、远层细密成片，接近真实太空的星海
// densityMul：星点数量倍率；brightMul：星点亮度倍率
vec4 starField(vec3 dir, float densityMul, float brightMul) {
    vec3 col = vec3(0.0);
    float alpha = 0.0;
    float t = u_Time * 0.6;
    // 一个像素覆盖的角尺寸，保证远处星点不会小到被采样丢掉
    float pxAng = 1.2 / max(u_Resolution.y, 1.0);

    for (int i = 0; i < 4; i++) {
        float fi = float(i);
        // 密度由稀到密：130 / 200 / 300 / 450
        float density = 130.0 + fi * 70.0 + fi * fi * 10.0;
        vec3 p = dir * density;
        vec3 cell = floor(p);
        vec3 f = fract(p) - 0.5;
        float h = hash31(cell + fi * 37.0);
        // 越远的层星点越多；densityMul 整体拉开或收紧
        float threshold = clamp(0.90 + fi * 0.007 - (densityMul - 1.0) * 0.045, 0.55, 0.99);

        if (h > threshold) {
            vec3 off = (hash33(cell + fi * 11.0) - 0.5) * 0.7;
            vec3 df = f - off;
            float d = length(df);
            // 星点尺寸不得小于约 1 像素
            float size = max(0.46 - fi * 0.09, pxAng * density * 1.2);
            float core = smoothstep(size * 0.55, 0.0, d);
            float halo = pow(smoothstep(size * 2.2, 0.0, d), 3.0) * 0.26;
            // 远层几乎不闪，避免细密星点出现噪点感
            float twinkle = mix(0.65 + 0.35 * sin(t * (1.4 + fi) + h * 90.0), 1.0, fi * 0.21);
            // 少量亮星带一点十字星芒，星芒很细，避免看起来像拉丝
            float sx = max(0.0, 1.0 - abs(df.x) * 26.0);
            float sy = max(0.0, 1.0 - abs(df.y) * 26.0);
            float spike = (sx + sy) * exp(-d * 7.0) * 0.16 * max(1.0 - fi * 0.55, 0.0);
            float bright = 0.95 - fi * 0.14;
            float b = (core + halo + spike) * twinkle * bright * brightMul;
            // 恒星色温：蓝白 / 雪白 / 金黄 / 橙红
            float ct = hash31(cell + 5.0 + fi * 3.0);
            vec3 tint = mix(vec3(0.68, 0.80, 1.00), vec3(1.00, 0.93, 0.78), smoothstep(0.0, 0.6, ct));
            tint = mix(tint, vec3(1.00, 0.74, 0.50), smoothstep(0.72, 1.0, ct));
            col += tint * clamp(b * 1.7, 0.0, 1.0);
            alpha = max(alpha, clamp(b, 0.0, 1.0));
        }
    }

    // 银河薄雾：冷色主带 + 少量暖色尘埃
    vec3 bandNormal = normalize(vec3(0.35, 0.85, 0.30));
    float band = exp(-pow(dot(dir, bandNormal) * 3.4, 2.0));
    float haze = pow(fbm(vec2(atan(dir.z, dir.x) * 2.0, dir.y * 3.0) + u_Time * 0.02), 2.4);
    float dust = pow(fbm(vec2(atan(dir.z, dir.x) * 4.5 + 11.0, dir.y * 6.0) - u_Time * 0.015), 3.0);
    col += vec3(0.42, 0.52, 0.95) * band * haze * 0.42;
    col += vec3(0.95, 0.72, 0.52) * band * dust * 0.10;
    alpha = max(alpha, band * haze * 0.42);

    return vec4(col, alpha);
}

// 行星（球面光照 + 行星环几何 + 遮挡与投影）
vec4 planet(vec3 dir, vec3 center, float radius, float seed, float ringAmount) {
    float ang = acos(clamp(dot(dir, center), -1.0, 1.0));
    if (ang > radius * 2.4) return vec4(0.0);

    vec3 up = abs(center.y) > 0.95 ? vec3(1.0, 0.0, 0.0) : vec3(0.0, 1.0, 0.0);
    vec3 t = normalize(cross(up, center));
    vec3 b = cross(center, t);
    // 正交近似下的天空平面坐标，行星半径为 1 个单位，z 轴朝向观察者
    vec2 q = vec2(dot(dir, t), dot(dir, b)) / max(sin(radius), 0.0001);

    vec3 axis = normalize(vec3(0.0, 1.0, 0.32));
    vec3 lightDir = normalize(vec3(-0.62, 0.42, 0.66));
    float r2 = dot(q, q);

    // ---- 行星环：与自转轴垂直的平面做射线求交 ----
    float zPlane = 0.0;
    float ringMask = 0.0;
    vec3 ringCol = vec3(0.88, 0.84, 0.72);
    if (ringAmount > 0.01) {
        zPlane = -(axis.x * q.x + axis.y * q.y) / max(axis.z, 0.05);
        vec3 rp = vec3(q, zPlane);
        float rr = length(rp);

        // 环的内外边界
        ringMask = smoothstep(1.35, 1.40, rr) * (1.0 - smoothstep(2.00, 2.14, rr));

        // 密度纹理：大尺度疏密 + 细密环缝 + 高频环纹
        float density = 0.45 + 0.55 * fbm(vec2(rr * 6.0, 3.7));
        float ringlets = 0.55 + 0.45 * fbm(vec2(rr * 18.0, 9.1));
        float fineRings = 0.82 + 0.18 * sin(rr * 45.0);
        ringMask *= density * ringlets * fineRings;

        // 卡西尼缝与次级缝
        float gapA = exp(-pow((rr - 1.72) * 30.0, 2.0));
        float gapB = exp(-pow((rr - 1.92) * 46.0, 2.0));
        ringMask *= (1.0 - 0.95 * gapA) * (1.0 - 0.78 * gapB);

        ringMask *= 0.45 + 0.55 * abs(dot(axis, lightDir));   // 环面受光量
        ringMask *= ringAmount;

        // 环的颜色沿半径轻微变化
        ringCol = mix(vec3(0.74, 0.68, 0.55), vec3(0.96, 0.93, 0.85),
                      fbm(vec2(rr * 4.5, 9.1)));

        // 行星本体投在环上的影子（带半影软边）
        float pdotl = dot(rp, lightDir);
        float disc = pdotl * pdotl - (dot(rp, rp) - 1.0);
        if (pdotl < 0.0 && disc > 0.0) {
            ringMask *= 1.0 - 0.90 * smoothstep(0.0, 0.045, disc);
        }
    }

    if (r2 > 1.0) {
        if (ringMask <= 0.002) return vec4(0.0);
        return vec4(ringCol, ringMask);
    }

    // ---- 球面 ----
    float z = sqrt(max(1.0 - r2, 0.0));
    vec3 n = vec3(q, z);
    if (ringMask > 0.0 && zPlane < z) ringMask = 0.0;   // 环在行星后方被遮挡

    // ---- 光照：柔和晨昏线 + 半球环境光 + 高光 + 环影（带半影） ----
    float ndl = dot(n, lightDir);
    float shadow = 1.0;
    if (ringAmount > 0.01) {
        float tHit = -dot(n, axis) / dot(lightDir, axis);
        if (tHit > 0.0) {
            float hr = length(n + lightDir * tHit);
            // 环带阴影：内外边缘做半影过渡，避免硬切
            float penumbra = smoothstep(1.30, 1.42, hr) * (1.0 - smoothstep(1.98, 2.14, hr));
            shadow = 1.0 - 0.72 * penumbra;
        }
    }
    float diff = smoothstep(-0.14, 0.30, ndl) * shadow;
    float ambient = 0.05 + 0.07 * (0.5 + 0.5 * n.y);
    vec3 halfVec = normalize(lightDir + vec3(0.0, 0.0, 1.0));
    float spec = pow(max(dot(n, halfVec), 0.0), 40.0) * smoothstep(0.0, 0.22, ndl) * shadow * 0.35;
    float rim = pow(1.0 - z, 3.5) * (0.18 + 0.82 * smoothstep(-0.10, 0.35, ndl));

    // ---- 表面纹理：把法线绕自转轴旋转后直接做三维噪声，
    //      既有真实的自转，也不会在极点收缩或出现经度接缝 ----
    float spin = u_Time * (0.30 + seed * 0.55) + seed * 15.0;
    vec3 sp = rotateAxis(n, axis, spin);
    float lat = dot(n, axis);
    vec3 base;

    if (ringAmount > 0.01) {
        // 气态巨行星：纬向条带 + 湍流 + 风暴涡旋
        float turb = fbm3(sp * vec3(1.7, 4.2, 1.7));
        float band = 0.5 + 0.5 * sin(lat * 13.0 + turb * 4.0);
        float fine = fbm3(sp * vec3(6.5, 18.0, 6.5));
        band = mix(band, 0.5 + 0.5 * sin(lat * 42.0 + fine * 2.4), 0.30);
        base = mix(vec3(0.60, 0.43, 0.25), vec3(0.98, 0.92, 0.79), band);
        base *= 0.86 + 0.30 * fine;

        // 风暴：略偏暖的涡旋
        float storm = smoothstep(0.60, 0.78, fbm3(sp * vec3(3.0, 6.5, 3.0) + 11.0));
        base = mix(base, vec3(0.93, 0.64, 0.40), storm * 0.55);
        // 极区压暗
        base *= 1.0 - 0.38 * smoothstep(0.50, 0.95, abs(lat));
    } else {
        // 卫星 / 岩质行星：月海 + 陨石坑
        float maria = fbm3(sp * 2.1 + 3.0);
        float rough = fbm3(sp * 8.0 + 1.5);
        base = mix(vec3(0.28, 0.26, 0.25), vec3(0.66, 0.63, 0.60),
                   smoothstep(0.30, 0.72, maria));
        base *= 0.84 + 0.30 * rough;

        // 陨石坑：坑沿提亮、坑内压暗
        float cr = craterField(sp * 4.0);
        base *= 1.0 + cr * 0.50;
        // 略带暖色的尘埃覆盖
        base = mix(base, base * vec3(1.08, 0.99, 0.94), 0.35);
    }

    // 晨昏线附近的大气折射红化
    float terminator = 1.0 - smoothstep(0.0, 0.42, ndl);
    base = mix(base, base * vec3(1.28, 0.72, 0.50), terminator * 0.55);

    vec3 col = base * (diff * 0.92 + ambient);
    col += vec3(1.00, 0.95, 0.86) * spec * 0.85;
    col += vec3(0.45, 0.65, 1.00) * rim * 0.55;

    // 夜面的环反照（行星环把阳光反射到暗面）
    float night = 1.0 - smoothstep(-0.28, 0.18, ndl);
    col += ringCol * night * 0.05 * ringAmount;

    // 环的前半部分压在行星上
    if (ringMask > 0.0) col = mix(col, ringCol, clamp(ringMask, 0.0, 1.0) * 0.9);

    return vec4(col, 1.0);
}

// 黑洞中心方向
vec3 blackHoleCenter() {
    return normalize(vec3(-0.34, 0.16, -0.93));
}

// 黑洞：黑色本体 + 光子环 + 吸积盘；scale 控制天空中的张角
vec4 blackHole(vec3 dir, float scale) {
    vec3 center = blackHoleCenter();
    vec3 up = abs(center.y) > 0.95 ? vec3(1.0, 0.0, 0.0) : vec3(0.0, 1.0, 0.0);
    vec3 t = normalize(cross(up, center));
    vec3 b = cross(center, t);
    vec2 q = vec2(dot(dir, t), dot(dir, b)) / scale;
    float r = length(q);
    if (r > 0.36) return vec4(0.0);

    float t2 = u_Time * 0.9;
    float ang = atan(q.y, q.x);

    // 吸积盘（沿 b 方向压扁成椭圆）
    vec2 dq = vec2(q.x, q.y / 0.34);
    float dr = length(dq);

    // 差速自转：内圈略快，但相位差有界，避免随时间累积出摩尔纹
    float rot = ang - t2 * (0.85 + 0.40 * exp(-dr * 5.0));
    float streak = 0.5 + 0.5 * sin(rot * 5.0 + dr * 14.0);
    float turb = fbm(vec2(cos(rot), sin(rot)) * 3.0 + vec2(dr * 5.0, 0.0));
    // 高频细节层，放大时保持清晰
    float fine = fbm(vec2(cos(rot), sin(rot)) * 9.0 + vec2(dr * 24.0, 0.0));

    float disk = smoothstep(0.255, 0.062, dr) * smoothstep(0.048, 0.062, dr);
    disk *= (0.45 + 0.40 * turb) * (0.70 + 0.30 * fine);

    // 温度梯度：内侧炽白、外侧冷却为橙红
    float temp = 1.0 - smoothstep(0.055, 0.25, dr);
    vec3 diskCol = mix(vec3(0.95, 0.28, 0.05), vec3(1.00, 0.97, 0.92), pow(temp, 1.5));

    // 相对论多普勒增亮：朝向观察者的一侧更亮并偏蓝
    float beam = clamp(1.0 + 0.85 * sin(ang), 0.12, 2.2);
    disk *= beam;
    float approach = clamp(sin(ang) * 0.6 + 0.4, 0.0, 1.0);
    diskCol = mix(diskCol, diskCol * vec3(0.78, 0.90, 1.40), approach * 0.55);

    vec3 col = diskCol * disk * (0.75 + 0.5 * streak);

    // 内缘亮环（ISCO 附近最热的一圈）
    float innerRim = exp(-pow((dr - 0.070) * 55.0, 2.0));
    col += diskCol * innerRim * 0.55;

    // 光子环：更细更锐利
    float photon = smoothstep(0.0655, 0.0600, r) * (1.0 - smoothstep(0.0595, 0.0555, r));
    photon *= 0.85 + 0.15 * sin(u_Time * 2.0);
    // 光子环同样受多普勒增亮影响
    photon *= 0.72 + 0.48 * clamp(sin(ang) * 0.5 + 0.5, 0.0, 1.0);
    float glow = exp(-max(dr - 0.052, 0.0) * 26.0) * (0.55 + 0.15 * sin(u_Time * 1.7));

    // 引力透镜二次像：远侧盘面的光被弯折到阴影的上下方，形成细弧
    float arcDist = max(r - 0.056, 0.0);
    float arcBand = exp(-pow(arcDist * 26.0, 2.0)) * smoothstep(0.0, 0.004, arcDist);
    float arcVert = pow(abs(sin(ang)), 1.5);
    float arcTex = 0.5 + 0.5 * sin(rot * 7.0 + 1.7);
    float arcBeam = 0.45 + 0.95 * clamp(sin(ang) * 0.5 + 0.5, 0.0, 1.0);
    vec3 arcCol = mix(vec3(0.92, 0.32, 0.06), vec3(1.00, 0.96, 0.88), 0.5 + 0.5 * arcTex);

    col += vec3(1.00, 0.92, 0.75) * photon * 2.6;
    col += vec3(0.40, 0.58, 1.00) * glow;
    col += arcCol * arcBand * arcVert * (0.45 + 0.60 * arcTex) * arcBeam;

    float a = clamp(photon + disk + glow + arcBand * arcVert * 0.7, 0.0, 1.0);

    // 事件视界阴影：不再是纯黑的硬边圆盘
    // 1) 边缘用 smoothstep 做一段柔和过渡，避免黑色与亮环之间出现生硬切口
    // 2) 内部用极深的冷色调代替纯黑，并让靠近内缘处透出一点环的余晖
    float shadow = smoothstep(0.0565, 0.0525, r);
    if (shadow > 0.0) {
        float spill = exp(-max(0.0565 - r, 0.0) * 220.0);
        vec3 shadowCol = vec3(0.010, 0.008, 0.022) + vec3(0.55, 0.32, 0.60) * spill * 0.055;
        col = mix(col, shadowCol, shadow);
        a = max(a, shadow);
    }
    return vec4(col, a);
}

// 引力透镜：越靠近黑洞，背景星空的采样方向偏折越大；
// 偏折随角度平滑变化，避免星点被拉伸成细长的划痕
vec3 lensSky(vec3 dir, float scale) {
    vec3 center = blackHoleCenter();
    float R = 0.45 * scale;
    float ang = acos(clamp(dot(dir, center), -1.0, 1.0));
    if (ang > R) return dir;
    float c = 0.15 * scale;
    float bend = 0.009 * scale * scale * ang / (ang * ang + c * c);
    bend *= 1.0 - smoothstep(R * 0.7, R, ang);
    return normalize(dir - center * bend);
}

// 4: 星空 + 行星 + 黑洞
vec4 styleStars(vec3 dir) {
    const float scale = 1.55;
    // u_PA：星点数量；u_PB：星点亮度
    vec4 col = starField(lensSky(dir, scale), u_PA, u_PB);
    col = over(col, planet(dir, normalize(vec3(0.42, 0.30, -0.86)), 0.105, 0.35, 1.0));
    col = over(col, planet(dir, normalize(vec3(-0.06, 0.60, -0.80)), 0.050, 0.78, 0.0));
    col = over(col, blackHole(dir, scale));
    return col;
}

// 5: 螺旋星系
vec4 styleGalaxy(vec3 dir) {
    vec3 center = normalize(vec3(-0.30, 0.45, -0.84));
    vec3 up = vec3(0.0, 1.0, 0.0);
    vec3 t = normalize(cross(up, center));
    vec3 b = cross(center, t);
    vec2 q = vec2(dot(dir, t), dot(dir, b));

    float r = length(q);
    float ang = atan(q.y, q.x);
    float td = u_Time * 0.12;
    float arms = sin(ang * 2.0 - log(r + 0.03) * 8.0 + td) * 0.5 + 0.5;
    // u_PA：核心亮度；u_PB：旋臂锐度
    float disk = exp(-r * 3.0) * (0.30 + 0.70 * pow(arms, 2.0 * u_PB));
    float core = exp(-r * 14.0) * u_PA;
    float dust = fbm(q * 5.0 + vec2(td * 0.3, -td * 0.2)) * exp(-r * 3.2);

    vec3 col = mix(vec3(0.55, 0.70, 1.00), vec3(1.00, 0.85, 0.65), pow(arms, 2.0));
    col = col * disk * (0.6 + 0.7 * dust) + vec3(1.00, 0.95, 0.86) * core * 0.95;
    return vec4(col, clamp(disk * 1.3 + core, 0.0, 1.0));
}

// 6: 日落
vec4 styleSunset(float az, float el) {
    float h = clamp(el * 7.0 + 0.5, 0.0, 1.0);
    vec3 low = vec3(1.00, 0.48, 0.16);
    vec3 mid = vec3(0.95, 0.26, 0.46);
    vec3 high = vec3(0.08, 0.09, 0.34);
    vec3 col = mix(low, mid, smoothstep(0.0, 0.45, h));
    col = mix(col, high, smoothstep(0.40, 1.0, h));

    float d = length(vec2((az - 0.04) * 0.85, el * 1.6));
    // u_PA：太阳大小；u_PB：光晕强度
    float sun = smoothstep(0.030 * u_PA, 0.023 * u_PA, d);
    float halo = exp(-d * 24.0 / max(u_PA, 0.2)) * 0.8 * u_PB;
    col += vec3(1.00, 0.85, 0.55) * halo;
    col = mix(col, vec3(1.00, 0.96, 0.84), sun);

    // 云带
    float cloud = fbm(vec2(az * 9.0, el * 26.0) + vec2(u_Time * 0.03, 0.0)) * smoothstep(0.6, 0.15, h);
    col = mix(col, col * 0.55 + vec3(0.25, 0.12, 0.20), smoothstep(0.45, 0.85, cloud) * 0.6);

    return vec4(col, clamp(0.90 + halo * 0.5, 0.0, 1.0));
}

// 7: 蓝天白云
vec4 styleClouds(float el, vec3 dir) {
    float t = u_Time * 0.06;
    vec3 p = dir * (1.35 * u_Scale);
    float n1 = fbm3(p + vec3(t, t * 0.4, 0.0));
    float n2 = fbm3(p * 2.4 - vec3(t * 0.8, -t * 0.25, t * 0.3));
    // u_PA：云量（0 少云、1 多云）；u_PB：整体亮度
    float lo = mix(0.62, 0.42, u_PA);
    float hi = mix(1.02, 0.82, u_PA);
    float c = smoothstep(lo, hi, n1 * 0.72 + n2 * 0.48);

    vec3 sky = mix(vec3(0.66, 0.83, 1.00), vec3(0.14, 0.42, 0.88), smoothstep(0.0, 0.055, el));
    vec3 cloud = mix(vec3(0.82, 0.88, 1.00), vec3(1.00), n2);
    vec3 col = mix(sky, cloud, c);
    return vec4(col * u_PB, 1.0);
}

// 8: 涟漪
vec4 styleRipple(vec3 dir) {
    float t = u_Time * 0.8;
    // 用弦长代替角距离：背极点处梯度自然收敛，
    // 圆环会平滑地铺开而不是挤成一个尖点
    float r = length(dir - vec3(0.0, 1.0, 0.0));      // 0 ~ 2
    // u_PA：涟漪圈数；u_PB：强度
    float wave = sin(r * u_PA * 1.62 - t * 4.0) * 0.5 + 0.5;
    wave = pow(wave, 3.0);
    // 弦长在背极点处梯度收敛，圆环会自然铺开，不需要再淡出遮丑
    float fade = 1.0 - 0.30 * smoothstep(1.55, 2.0, r);
    vec3 tint = mix(vec3(0.30, 0.90, 1.00), vec3(0.80, 0.40, 1.00), smoothstep(0.0, 1.60, r));
    return vec4(tint, clamp(wave * fade * 1.5 * u_PB, 0.0, 1.0));
}

// 9: 巨型黑洞特写（更大张角 + 更细的吸积盘细节）
vec4 styleBlackHole(vec3 dir) {
    // u_PA：黑洞张角大小；u_PB：吸积盘亮度
    float scale = clamp(u_PA, 0.5, 8.0);
    vec4 col = starField(lensSky(dir, scale), 1.0, 1.0);
    vec4 bh = blackHole(dir, scale);
    bh.rgb *= clamp(u_PB, 0.0, 3.0);
    col = over(col, bh);
    return col;
}

// 10: 熔岩
vec4 styleLava(vec3 dir) {
    float t = u_Time * 0.25;
    vec3 p = dir * (1.20 * u_Scale);
    float n1 = fbm3(p + vec3(t, -t * 0.5, t * 0.3));
    float n2 = fbm3(p * 2.2 - vec3(t * 1.3, t * 0.4, -t * 0.6));
    // u_PA：熔岩热度（0 冷却、1 炽热）；u_PB：裂纹亮度
    float heat = smoothstep(mix(0.35, 0.15, u_PA), mix(1.05, 0.65, u_PA), n1 * 0.80 + n2 * 0.50);
    float cracks = pow(max(1.0 - abs(n2 - 0.5) * 2.0, 0.0), 8.0);

    vec3 col = mix(vec3(0.30, 0.02, 0.00), vec3(1.00, 0.52, 0.08), heat);
    col += vec3(1.00, 0.90, 0.55) * cracks * 0.85 * u_PB;
    return vec4(col, clamp(0.72 + 0.40 * heat, 0.0, 1.0));
}

// 11: 冰霜
vec4 styleFrost(vec3 dir) {
    float t = u_Time * 0.05;
    vec3 p = dir * (1.70 * u_Scale);
    float n1 = fbm3(p + vec3(t, t * 0.3, 0.0));
    float veins = 1.0 - abs(fbm3(p * 2.4 - vec3(t * 0.6, 0.0, t * 0.2)) - 0.5) * 2.0;
    veins = pow(max(veins, 0.0), 7.0);

    // u_PA：整体明度；u_PB：冰纹亮度
    vec3 col = mix(vec3(0.04, 0.12, 0.28), vec3(0.72, 0.88, 1.00), smoothstep(0.18, 0.90, n1));
    col *= u_PA;
    col += vec3(0.85, 0.96, 1.00) * veins * 0.75 * u_PB;
    return vec4(col, clamp(0.65 + 0.35 * n1 + veins * 0.3, 0.0, 1.0));
}

// 12: 跃迁（放射状光条）
vec4 styleWarp(vec3 dir) {
    float t = u_Time * 0.9;
    float r = acos(clamp(dir.y, -1.0, 1.0));
    float a = atan(dir.z, dir.x);
    // u_PA：放射光条数量；u_PB：拉伸长度
    float spokes = pow(0.5 + 0.5 * sin(a * u_PA), 6.0);
    float depth = pow(1.0 - smoothstep(0.0, 2.6, r), 1.6);
    float travel = 0.5 + 0.5 * sin(r * 22.0 * u_PB - t * 7.0);

    vec3 col = mix(vec3(0.35, 0.60, 1.00), vec3(1.00), spokes);
    float v = spokes * depth * (0.55 + 0.75 * travel);
    v += pow(1.0 - smoothstep(0.0, 0.55, r), 4.0) * 0.8;   // 中心高亮
    return vec4(col, clamp(v, 0.0, 1.0));
}

// 13: 深海焦散（水下的光纹与深蓝水体）
vec4 styleOcean(vec3 dir) {
    float t = u_Time * 0.18;
    vec3 p = dir * (1.19 * u_Scale);

    // 迭代扰动求焦散光纹
    vec3 q = p * 3.0;
    float caustic = 0.0;
    for (int i = 0; i < 3; i++) {
        float fi = float(i);
        q += vec3(sin(q.y + t * (1.0 + fi * 0.4)), cos(q.x - t * 0.8), sin(q.z + t * 0.6));
        caustic += 1.0 / (abs(sin(q.x + q.y + q.z)) + 0.35);
    }
    caustic = smoothstep(1.05, 2.40, caustic * 0.30);

    // 水体本身的深浅起伏
    float depth = fbm3(p * 0.9 + vec3(0.0, t * 0.5, 0.0));
    vec3 deep = vec3(0.004, 0.020, 0.070);
    vec3 shallow = vec3(0.020, 0.190, 0.340);
    vec3 col = mix(deep, shallow, depth);
    // u_PA：光纹强度；u_PB：整体亮度
    col += vec3(0.55, 0.92, 1.00) * caustic * 0.55 * u_PA;
    return vec4(col * u_PB, 1.0);
}

// 14: 数字雨（绿色字符列自天而降）
vec4 styleMatrix(vec2 uv) {
    const float COLS = 52.0;
    const float ROWS = 64.0;

    float ci = floor(uv.x * COLS);
    float fx = fract(uv.x * COLS);

    // 每列下落速度与相位不同
    float rnd = hash21(vec2(ci, 3.7));
    float t = u_Time * (0.45 + rnd * 0.90);
    float headPos = fract(rnd * 6.0 + t * 0.35);
    // 到落点前的距离：0 在头部，越大越靠尾
    float d = mod(headPos - uv.y, 1.0);

    // 点阵化的字符格
    float fy = fract(uv.y * ROWS);
    float ry = smoothstep(0.44, 0.14, abs(fy - 0.5));
    float ch = hash21(vec2(ci, floor(uv.y * ROWS)));
    float glyph = step(0.30, ch) * ry * smoothstep(0.42, 0.20, abs(fx - 0.5));

    float trail = exp(-d * 8.0) * step(d, 0.60);
    float head = exp(-d * 40.0);

    // u_PA：拖尾长度亮度；u_PB：整体亮度
    vec3 col = mix(vec3(0.06, 0.68, 0.30), vec3(0.82, 1.00, 0.90), head);
    float v = clamp((trail * u_PA + head * 1.3) * glyph * u_PB, 0.0, 1.0);
    return vec4(col, v);
}

// 15: 隧道穿梭（环形舱壁向远处推进）
vec4 styleTunnel(vec3 dir) {
    vec3 center = normalize(vec3(0.0, 0.05, -1.0));
    float t = u_Time * 1.4;
    float r = acos(clamp(dot(dir, center), -1.0, 1.0));

    vec3 up = vec3(0.0, 1.0, 0.0);
    vec3 tx = normalize(cross(up, center));
    vec3 ty = cross(center, tx);
    float a = atan(dot(dir, ty), dot(dir, tx));

    // 远处的墙用 1/r 拉近，形成纵深感；中心做限幅避免走样
    float depth = min(1.0 / max(r, 0.05), 14.0);
    float z = depth * 0.35 + t;
    float ring = fract(z);
    float band = smoothstep(0.0, 0.14, ring) * (1.0 - smoothstep(0.62, 1.0, ring));

    // u_PA：舱壁纵向筋条数
    float stripes = pow(0.5 + 0.5 * sin(a * u_PA + depth * 0.55), 4.0);
    float glow = exp(-r * 3.0);

    vec3 col = mix(vec3(0.10, 0.45, 1.00), vec3(0.90, 0.25, 0.85), stripes);
    // u_PB：整体亮度
    float v = (band * (0.40 + 0.80 * stripes) + glow * 0.85) * u_PB;
    return vec4(col, clamp(v, 0.0, 1.0));
}

// 16: 万花筒（角向折叠的对称云纹）
vec4 styleKaleido(vec3 dir) {
    vec3 center = normalize(vec3(0.0, 0.0, -1.0));
    float t = u_Time * 0.25;
    float r = acos(clamp(dot(dir, center), -1.0, 1.0));

    vec3 up = vec3(0.0, 1.0, 0.0);
    vec3 tx = normalize(cross(up, center));
    vec3 ty = cross(center, tx);
    float a = atan(dot(dir, ty), dot(dir, tx));

    // u_PA：对称扇区数
    float seg = TAU / max(u_PA, 3.0);
    float aa = mod(a, seg);
    aa = abs(aa - seg * 0.5);

    vec2 p = vec2(cos(aa), sin(aa)) * r * 1.4;
    float n1 = fbm(p * 2.0 + vec2(t, -t * 0.6));
    float n2 = fbm(p * 5.0 - vec2(t * 0.4, t));
    float v = pow(n1 * 0.70 + n2 * 0.50, 2.0);

    vec3 col = mix(vec3(0.15, 0.05, 0.45), vec3(1.00, 0.55, 0.85), v);
    col = mix(col, vec3(0.45, 0.95, 1.00), pow(v, 3.0));
    // u_PB：整体亮度
    return vec4(col, clamp(v * 1.6 * u_PB, 0.0, 1.0));
}

// 17: 太阳特写（临边昏暗 + 米粒组织 + 黑子 + 日冕耀斑）
vec4 styleSolarFlare(vec3 dir) {
    vec3 center = normalize(vec3(0.32, 0.18, -0.93));
    // u_PA：太阳视半径
    float rad = 0.45 * u_PA;

    vec3 up = abs(center.y) > 0.95 ? vec3(1.0, 0.0, 0.0) : vec3(0.0, 1.0, 0.0);
    vec3 t = normalize(cross(up, center));
    vec3 b = cross(center, t);
    // 盘面坐标：长度为 1 正好落在日面边缘
    vec2 q = vec2(dot(dir, t), dot(dir, b)) / max(sin(rad), 0.0001);
    float r = length(q);
    float t2 = u_Time * 0.30;

    vec3 col = vec3(0.0);
    float alpha = 0.0;

    if (r < 1.0) {
        float z = sqrt(max(1.0 - r * r, 0.0));

        // 米粒组织用三维噪声，盘心不会出现 atan 的放射状奇点
        float gran = fbm3(vec3(q * 3.2, 1.7) + vec3(t2 * 0.8, -t2 * 0.4, t2 * 0.3));
        float fine = fbm3(vec3(q * 12.0, 4.3) - vec3(t2 * 1.2, t2 * 0.9, t2 * 0.6));
        float m = gran * 0.70 + fine * 0.45;

        // 临边昏暗：边缘保留约 35% 亮度，只轻微偏橙，不会出现一圈暗环
        float limb = 0.35 + 0.65 * pow(z, 0.55);
        vec3 coreCol = vec3(1.00, 0.98, 0.90);
        vec3 midCol = vec3(1.00, 0.80, 0.45);
        vec3 edgeCol = vec3(1.00, 0.45, 0.12);
        vec3 base = mix(midCol, coreCol, smoothstep(0.25, 0.85, m));
        base = mix(edgeCol, base, smoothstep(0.05, 0.55, z));
        // 米粒之间的暗纹
        col = base * limb * (0.84 + 0.16 * smoothstep(0.30, 0.70, m));

        // 黑子：本影 + 半影
        float spotMask = smoothstep(0.66, 0.78, fbm3(vec3(q * 2.6, 8.0)));
        spotMask *= smoothstep(0.55, 0.90, z);
        float umbra = smoothstep(0.68, 0.80, fbm3(vec3(q * 6.0, 2.0)));
        col *= 1.0 - spotMask * (0.42 + 0.40 * umbra);

        // 色球薄亮环
        col += vec3(1.00, 0.42, 0.12) * pow(1.0 - z, 8.0) * 0.70;
        alpha = 1.0;
    }

    // ---- 盘外：日冕 + 耀斑 ----
    // 用 smoothstep 把这两项限制在日面之外，盘心处自然为零；
    // 从 0.96 开始过渡，让日冕在日面边缘已经达到满亮度，不会露出一圈暗边
    float outside = smoothstep(0.96, 1.005, r);
    float d = max(r, 1.0);

    // 日冕：内层锐利 + 外层柔和的双层衰减，边缘处总强度约 1.4
    float corona = 0.95 * pow(1.0 / d, 2.2) + 0.45 * pow(1.0 / d, 6.0);

    // 耀斑火舌：细而长的舌状火焰，带轻微抖动
    float ang = atan(q.y, q.x);
    float flare = 0.0;
    for (int i = 0; i < 4; i++) {
        float fi = float(i);
        float wob = fbm3(vec3(cos(ang) * 2.0, sin(ang) * 2.0, t2 * 0.8 + fi * 3.0));
        float tongue = pow(max(sin(ang * (4.0 + fi * 2.0) + fi * 1.7 + t2 * (0.5 + fi * 0.2) + wob * 2.0), 0.0), 12.0);
        tongue *= exp(-max(r - 1.0, 0.0) * (3.0 + fi * 1.4));
        flare += tongue;
    }
    flare *= outside * 1.6;

    vec3 flareCol = mix(vec3(1.00, 0.24, 0.04), vec3(1.00, 0.80, 0.42), 0.42);
    // u_PB：日冕与耀斑亮度
    col += vec3(1.00, 0.48, 0.10) * corona * outside * 0.42 * u_PB;
    col += flareCol * flare * 0.75 * u_PB;

    // 高光压缩，避免日面糊成一整片纯白
    col = 1.0 - exp(-col * 1.55);

    alpha = max(alpha, clamp((corona * outside * 0.95 + flare * 0.6) * u_PB, 0.0, 1.0));
    return vec4(col, alpha);
}

// 18: 赛博地平线（霓虹网格地面 + 紫粉天幕）
vec4 styleCyberGrid(vec3 dir) {
    float el = asin(clamp(dir.y, -1.0, 1.0));
    float az = atan(dir.x, -dir.z);

    vec3 col = vec3(0.02, 0.01, 0.06);

    // 地面：用仰角的倒数还原平面距离，做透视网格
    if (el < 0.0) {
        float d = min(1.0 / max(-el, 0.004), 26.0);
        // u_PA：网格密度
        vec2 g = vec2(az * d * 0.75, d) * u_PA * 0.32;
        vec2 gl = abs(fract(g) - 0.5);
        float line = 1.0 - smoothstep(0.0, 0.045, min(gl.x, gl.y));
        float fade = exp(-d * 0.16);
        vec3 gridCol = mix(vec3(0.85, 0.10, 0.90), vec3(0.10, 0.85, 1.00), fract(d * 0.06));
        col += gridCol * line * fade * 1.5;
    }

    // 地平线辉光
    col += vec3(0.40, 0.05, 0.60) * exp(-abs(el) * 11.0) * 0.55;
    // 天顶方向的落日
    float sun = exp(-length(vec2(az, el * 2.2)) * 8.0);
    col += vec3(1.00, 0.32, 0.55) * sun * 0.85;

    // u_PB：整体亮度
    return vec4(col * u_PB, 1.0);
}

// =====================================================================
// 19: 末地星云（移植自 Solas Shader 3.8 的末地天空）
// 保留原包结构：螺旋扭曲星云 + 星点 + 黑洞（光子环 / 环面）。
// 原包依赖 512x512 噪声图，这里改用本文件已有的程序化噪声。
// u_PA：星云亮度；u_PB：曝光
// =====================================================================
float solasNebulaSample(vec2 coord, out float colorMixer) {
    colorMixer = noise2(coord * 1.35);
    float n = noise2(coord * 2.70) * colorMixer * noise2(coord * 0.68);
    return max(n, 0.0) * 2.0 + n * n * 20.0;
}

vec3 solasUncharted2(vec3 x) {
    const float A = 0.40;
    const float B = 0.20;
    const float C = 0.25;
    const float D = 0.15;
    float E = 0.01 * 3.4;
    const float F = 0.35;
    return ((x * (A * x + C * B) + D * E) / (x * (A * x + B) + D * F)) - E / F;
}

vec4 styleSolasEnd(vec3 dir) {
    const vec3 lightSqrt = vec3(195.0, 170.0, 165.0) / 255.0 * 1.45;
    const vec3 ambSqrt = vec3(225.0, 205.0, 195.0) / 255.0 * 0.25;
    const vec3 nebASqrt = vec3(208.0, 132.0, 44.0) / 255.0 * 2.60;
    const vec3 nebBSqrt = vec3(32.0, 244.0, 184.0) / 255.0 * 1.60;

    vec3 lightCol = lightSqrt * lightSqrt;
    vec3 nebA = nebASqrt * nebASqrt;
    vec3 nebB = nebBSqrt * nebBSqrt;
    vec3 bhColor = vec3(5.6, 3.2, 0.7) * lightCol;

    // 末地光照方向（原包 sunPathRotation = -70）
    const float sunRot = -1.2217305;
    vec3 wSun = normalize(vec3(1.0, cos(sunRot) * 2000.0, -sin(sunRot) * 2000.0));

    vec3 worldPos = dir * 1000.0;
    float VoS = clamp(dot(dir, wSun), 0.0, 1.0);
    float absVoU = abs(dir.y);
    float sqrtAbsVoU = sqrt(absVoU);

    // 阴影随视线与光轴夹角收缩：VoS^32 -> ^128
    float p32 = VoS * VoS;
    p32 *= p32;
    p32 *= p32;
    p32 *= p32;
    p32 *= p32;
    float hole = p32 * p32 * p32 * p32;
    float gravityLens = hole;
    float hole4 = hole * hole;
    hole = hole4 * hole4;

    // 螺旋扭曲（越靠近黑洞扭曲越强）
    vec2 sunCoord = wSun.xz / (wSun.y + length(wSun));
    vec2 bhCoord = worldPos.xz / max(length(worldPos) + worldPos.y, 1e-3 * length(worldPos)) - sunCoord;
    vec2 spiralCoord = vec2(atan(bhCoord.y, bhCoord.x) + u_Time * 0.1, length(bhCoord));
    float spiralCenter = pow(max(1.0 - spiralCoord.y, 0.0), 8.0) * 24.0;
    float warping = sin((spiralCoord.x - 15.0 * sqrt(max(spiralCoord.y, 0.0))) * 15.0) + spiralCenter - spiralCoord.y;
    warping = clamp(warping * 0.025, 0.0, 1.0);

    bhCoord.x *= 0.75 - absVoU * 0.25;
    bhCoord.y *= 5.0;
    bhCoord.y += bhCoord.x * bhCoord.x * 2.25 * sqrtAbsVoU;

    // 星云
    vec2 nebulaCoord = worldPos.xz / (length(worldPos.y) + length(worldPos));
    nebulaCoord += warping * gravityLens;
    float nebulaMix;
    float nebulaNoise = solasNebulaSample(nebulaCoord, nebulaMix);
    nebulaMix = pow(max(nebulaMix, 0.0), 3.0) * 4.5;
    float nebulaVis = (0.175 - VoS * VoS * VoS * 0.175) + pow(VoS, 20.0) * 0.425;
    vec3 nebula = mix(nebA, nebB, clamp(nebulaMix, 0.0, 1.0)) * nebulaNoise * nebulaNoise * nebulaVis;
    nebula *= 1.0 + bhColor * pow(VoS, 24.0) * 0.25;
    nebula *= max(1.0 - p32, 0.0);
    nebula *= length(nebula) * 3.0 * u_PA;

    // 黑洞：光子环 + 环面
    float photonRing = hole * hole * 9.0;
    photonRing *= (photonRing > 0.2 ? 1.0 : 0.0) * (1.0 - 6.0 * hole) * 64.0;
    photonRing = max(photonRing, 0.0);

    float torus = 1.0 - clamp(length(bhCoord), 0.0, 1.0);
    torus = max(torus, 0.0);
    torus = pow(pow(torus * torus, 1.0 + (180.0 - 70.0) / 8.0 * (0.5 + 0.5 * sqrtAbsVoU)), 1.5);

    // 盘面噪声（原包用旋转 PI，等价于取反）
    vec2 noiseCoord = hole * hole - bhCoord;
    noiseCoord -= vec2(u_Time * 0.025, 0.0);
    noiseCoord.y *= 0.33;
    noiseCoord *= 2.0;
    float bhNoise = noise2(noiseCoord * 4.0);

    vec3 color = ambSqrt * ambSqrt * 0.175;
    color += nebula;
    color += mix(bhColor, vec3(4.0 + hole * hole * 2.0), hole * hole) * hole * hole * 3.0 * bhNoise;
    color *= 1.0 - clamp(hole * 8.0, 0.0, 1.0);
    color += vec3(photonRing);
    color += mix(bhColor, vec3(2.0 + torus * 6.0), pow(torus, 0.33)) * torus * pow(max(1.0 - torus * 0.65, 0.0), 2.0) * bhNoise * 3.0;

    // 星点
    vec2 starCoord = worldPos.xz / (length(worldPos.y) + length(worldPos));
    starCoord *= 0.8;
    float baseRing = pow(VoS, 320.0);
    starCoord *= clamp(1.0 - baseRing * 4.0, 0.0, 1.0);
    starCoord += baseRing;
    starCoord += u_Time * 0.001;
    vec2 s0 = floor(starCoord * 800.0) / 800.0;
    vec2 s1 = floor(starCoord * 1600.0) / 1600.0;
    float starNoise = hash21(s0 + 8.0) * hash21(s1 + 14.0);
    float stars = clamp(starNoise - 0.825, 0.0, 1.0);
    stars *= stars * stars * 512.0;
    stars = clamp(stars, 0.0, 16.0);
    color = mix(color, color * (4.0 + pow(stars, 4.0)) * 1.2, min(1.0, stars));

    // 色调映射（Uncharted2）与 gamma
    color = solasUncharted2(color * 3.6) / solasUncharted2(vec3(10.0));
    color = pow(max(color, vec3(0.0)), vec3(1.0 / 2.2));
    // main() 里还会乘 1.4，这里先除回来
    color *= u_PB / 1.4;
    return vec4(color, 1.0);
}

// =====================================================================
// 20: 黑洞吸积盘 + 行星（移植自 iterationT 3.2 的末地天空）
// 50 步体积 raymarch 压到 24 步、fbm 降到 2 个 octave 以保证帧率。
// u_PA：吸积盘亮度；u_PB：曝光
// =====================================================================
vec3 iterationBlackbody(float temperature) {
    float rt = 1.0 / temperature;
    float rt2 = rt * rt;
    vec4 coeffX = vec4(rt2 * rt, rt2, rt, 1.0);

    vec4 splineX0 = vec4(-0.2661293e9, -0.2343589e6, 0.8776956e3, 0.179910);
    vec4 splineX1 = vec4(-3.0258469e9, 2.1070479e6, 0.2226347e3, 0.240390);
    float x = dot(coeffX, temperature < 4000.0 ? splineX0 : splineX1);

    float x2 = x * x;
    vec4 coeffY = vec4(x2 * x, x2, x, 1.0);
    vec4 splineY0 = vec4(-1.1063814, -1.34811020, 2.18555832, -0.20219683);
    vec4 splineY1 = vec4(-0.9549476, -1.37418593, 2.09137015, -0.16748867);
    vec4 splineY2 = vec4(3.0817580, -5.87338670, 3.75112997, -0.37001483);
    vec4 splineY = temperature < 2222.0 ? splineY0 : (temperature < 4000.0 ? splineY1 : splineY2);

    float z = 1.0 / dot(coeffY, splineY);
    vec3 xyz = vec3(x * z, 1.0, z);
    xyz.z -= xyz.x + 1.0;

    const mat3 xyzToSrgb = mat3(3.24097, -0.96924, 0.05563,
                               -1.53738, 1.87597, -0.20398,
                               -0.49861, 0.04156, 1.05697);
    return max(xyzToSrgb * xyz, vec3(0.0));
}

vec3 iterationAgX(vec3 color) {
    color *= 2.3;
    color *= mat3(0.842479062253094, 0.0784335999999992, 0.0792237451477643,
                  0.0423282422610123, 0.878468636469772, 0.0791661274605434,
                  0.0423756549057051, 0.0784336, 0.879142973793104);

    const float ev = 13.0;
    const float hev = ev * 0.5;
    const float middleGrey = 0.18;
    color = clamp(log2(max(color, vec3(1e-10)) / middleGrey), -hev, hev);
    color = (color + hev) / ev;
    color = (((((15.5 * color - 40.14) * color + 31.96) * color - 6.868) * color + 0.4298) * color + 0.1191) * color - 0.00232;

    color *= mat3(1.19687900512017, -0.0980208811401368, -0.0990297440797205,
                  -0.0528968517574562, 1.15190312990417, -0.0989611768448433,
                  -0.0529716355144438, -0.0980434501171241, 1.15107367264116);
    return color;
}

// 末地光照方向：原包用固定旋转矩阵的第三行
vec3 iterationShadowVector() {
    vec3 a = vec3(0.28, -1.1, 1.0);
    mat3 rotX = mat3(1.0, 0.0, 0.0, 0.0, cos(a.x), sin(a.x), 0.0, -sin(a.x), cos(a.x));
    mat3 rotY = mat3(cos(a.y), 0.0, -sin(a.y), 0.0, 1.0, 0.0, sin(a.y), 0.0, cos(a.y));
    mat3 rotZ = mat3(cos(a.z), sin(a.z), 0.0, -sin(a.z), cos(a.z), 0.0, 0.0, 0.0, 1.0);
    return transpose(rotZ * rotX * rotY)[2];
}

// 2 个 octave 的 3D fbm，替代原包的 4 octave 以降低开销
float iterationFbm(vec3 p) {
    float v = 0.0;
    float amp = 0.6;
    for (int i = 0; i < 2; i++) {
        v += amp * noise3(p);
        p = p * 2.5 + vec3(1.7, 3.1, 5.3);
        amp *= 0.55;
    }
    return v;
}

vec3 iterationAccretionDisc(vec3 rayDir, vec3 lightDir) {
    const int steps = 24;
    const float stepLength = 0.2;
    const float discRadius = 2.25;
    const float discWidth = 3.5;
    const float discInner = discRadius - discWidth * 0.5;

    vec3 eye = -lightDir * 8.0;
    vec3 rayPos = eye + rayDir * 3.0;

    vec3 c = vec3(0.10, 0.0, -0.35);
    mat3 rot = mat3(1.0, 0.0, 0.0, 0.0, cos(c.x), sin(c.x), 0.0, -sin(c.x), cos(c.x));
    mat3 rotY = mat3(cos(c.y), 0.0, -sin(c.y), 0.0, 1.0, 0.0, sin(c.y), 0.0, cos(c.y));
    mat3 rotZ = mat3(cos(c.z), sin(c.z), 0.0, -sin(c.z), cos(c.z), 0.0, 0.0, 0.0, 1.0);
    rot = rotY * rot * rotZ;

    vec3 result = vec3(0.0);
    float transmittance = 1.0;
    rayPos += rayDir * stepLength * hash21(gl_FragCoord.xy);

    for (int i = 0; i < steps; i++) {
        if (transmittance < 0.0001) break;

        // 引力扭曲：越靠近奇点光线偏折越强
        float singularityDist = length(rayPos);
        float warpFactor = 1.0 / (singularityDist * singularityDist + 0.000001);
        rayDir = normalize(rayDir + normalize(-rayPos) * warpFactor * 0.06);
        rayPos += rayDir * stepLength;

        vec3 discPos = rot * rayPos;
        float r = length(discPos);
        float p = atan(-discPos.x, -discPos.z);
        float h = discPos.y;

        float radialGradient = 1.0 - clamp((r - discInner) / discWidth * 0.5, 0.0, 1.0);
        float dist = abs(h);
        float discThickness = max(0.1 * radialGradient, 1e-4);

        float fr = abs(r - discInner) + 0.4;
        fr = fr * fr;
        float fade = fr * fr * 0.04;
        float bloomFactor = 1.0 / (h * h * 40.0 + fade + 0.00002);
        bloomFactor *= clamp(2.0 - dist / discThickness, 0.0, 1.0);
        bloomFactor = bloomFactor * bloomFactor;

        float dr = 12.207 * radialGradient * radialGradient * radialGradient * radialGradient * (1.0 - radialGradient);
        float density = clamp(dr * clamp(1.0 - dist / discThickness, 0.0, 1.0) * 0.7, 0.0, 1.0);
        density = clamp(density + bloomFactor * 0.1, 0.0, 1.0);

        if (density > 0.0001) {
            vec3 discCoord = vec3(r, 0.0, h * 0.1) * 3.5;
            float f = iterationFbm(discCoord + u_Time * vec3(0.03, 0.05, 0.0));
            f = f * f;
            f = f * f;
            density *= f * dr;

            float gr = 1.0 - radialGradient;
            gr = gr * gr;
            float glowStrength = 1.0 / (gr * gr * 400.0 + 0.002);
            vec3 glow = iterationBlackbody(2700.0 + glowStrength * 50.0) * glowStrength;
            // 多普勒增亮
            glow *= sin(p - 1.07) * 0.75 + 1.0;

            float stepTransmittance = exp2(-density * 7.0);
            result += (1.0 - stepTransmittance) * transmittance * glow;
            transmittance *= stepTransmittance;
        }

        // 光子环
        vec2 torusSize = vec2(1.0, 0.01);
        float torusDist = length(length(discPos + vec3(0.0, -0.05, 0.0)) - torusSize);
        float bloomDisc = 1.0 / (pow(torusDist, 3.5) + 0.001);
        bloomDisc *= step(0.5, r);
        result += iterationBlackbody(12000.0) * bloomDisc * 0.1 * transmittance;
    }
    return result / float(steps);
}

vec4 styleIterationtEnd(vec3 dir) {
    vec3 shadowVec = iterationShadowVector();
    vec3 color = iterationAccretionDisc(dir, shadowVec) * u_PA * 8.0;

    // 巨行星（复用本文件的行星，带环）
    vec4 planetCol = planet(dir, normalize(vec3(0.30, 0.24, -0.92)), 0.075, 0.45, 1.0);
    color = mix(color, planetCol.rgb, planetCol.a);

    color *= u_PB;
    color = iterationAgX(max(color, vec3(1e-10)));
    // main() 里还会乘 1.4，这里先除回来
    color /= 1.4;
    return vec4(color, 1.0);
}

// =====================================================================
// 21: 末地天空（完整移植自 iterationT 3.2 的 Lib/IndividualFounctions/EndSky.glsl）
// 组成：星点（按色温着色）+ 黑洞吸积盘（体积 raymarch + 光子环 + 多普勒增亮）
//       + 带环巨行星（含行星环阴影、环面反照、大气 mie 散射）
// 全部以世界方向为输入，因此任意维度看到的都是同一片末地天空。
// u_PA：行星大小；u_PB：曝光
// =====================================================================
float endSat(float x) {
    return clamp(x, 0.0, 1.0);
}

float endCurve(float x) {
    x = endSat(x);
    return x * x * (3.0 - 2.0 * x);
}

float endRemapSat(float x, float e0, float e1) {
    return endSat((x - e0) / (e1 - e0));
}

vec2 endRaySphere(vec3 ori, vec3 dir, float radius) {
    float b = dot(ori, dir);
    float c = -radius * radius + dot(ori, ori);
    float d = b * b - c;
    vec2 isect = vec2(1e10, -1e10);
    if (d >= 0.0) {
        d = sqrt(d);
        isect = vec2(-b - d, -b + d);
    }
    return isect;
}

vec3 endRayPlane(vec3 ori, vec3 dir, vec3 normal) {
    float angle = dot(dir, normal);
    float dist = 1e8;
    vec3 p = dir * dist;
    if (angle > 0.0001 || angle < -0.0001) {
        dist = dot(-ori, normal) / angle;
        p = ori + dir * dist;
    }
    return p;
}

float endMie(float g, float nu) {
    float gg = g * g;
    float k = 0.1193662 * (1.0 - gg) / (2.0 + gg);
    return k * (1.0 + nu * nu) * pow(max(1.0 + gg - 2.0 * g * nu, 1e-4), -1.5);
}

// 原包采样 512x512 噪声纹理来生成环面密度，这里用程序化噪声近似
float endRingNoise(float x) {
    return noise2(vec2(fract(x) * 96.0, 0.5));
}

// 返回 accum + octShift，行星环影与天空环面共用
float endRingAccum(float rayRadius) {
    const float octAlpha = 0.5;
    const float octScale = 4.0;
    const float octShift = (octAlpha / octScale) / 5.0;
    float accum = 0.0;
    float alpha = 0.5;
    float position = rayRadius * 0.5 + 0.69;
    for (int i = 0; i < 5; i++) {
        accum += alpha * endRingNoise(position);
        position *= octScale;
        alpha *= octAlpha;
    }
    return accum + octShift;
}

float endDisc(float a, float s, float h) {
    float d = endCurve(endSat((a - (1.0 - s)) * h));
    return d * d;
}

// 原包 H()：带多次散射的漫反射项
vec3 endDiffuse(vec3 albedo, float a) {
    a = max(a, 1e-4);
    vec3 R = sqrt(max(vec3(1.0) - albedo, vec3(0.0)));
    vec3 r = (1.0 - R) / (1.0 + R);
    vec3 h = r + (0.5 - r * a) * log((1.0 + a) / a);
    return 1.0 / (1.0 - albedo * a * h);
}

vec3 endPpss(vec3 albedo, vec3 normal, vec3 eyeDir, vec3 lightDir) {
    float NdotL = dot(normal, lightDir);
    float NdotV = dot(normal, eyeDir);
    albedo *= endCurve(endSat(NdotL));
    vec3 col = albedo * endDiffuse(albedo, NdotL) * endDiffuse(albedo, NdotV)
             / (4.0 * PI * max(NdotL + NdotV, 1e-4));
    return clamp(col, 0.0, 1.0);
}

// 星点：三维网格 + 色温黑体着色，随时间极缓慢转动
vec3 endStars(vec3 worldDir, vec3 sunVec) {
    float angleY = u_Time * 0.0003;
    mat3 rotY = mat3(cos(angleY), 0.0, sin(angleY), 0.0, 1.0, 0.0, -sin(angleY), 0.0, cos(angleY));
    worldDir = rotY * worldDir;

    float cosine = dot(sunVec, vec3(0.0, 0.0, 1.0));
    vec3 axis = cross(sunVec, vec3(0.0, 0.0, 1.0));
    float cosecantSquared = 1.0 / max(dot(axis, axis), 1e-6);
    worldDir = cosine * worldDir + cross(axis, worldDir)
             + (cosecantSquared - cosecantSquared * cosine) * dot(axis, worldDir) * axis;

    vec3 p = worldDir * 384.0;
    vec3 i = floor(p);
    vec3 f = p - i;
    float r = dot(f - 0.5, f - 0.5);

    vec3 i3 = fract(i * vec3(443.897, 441.423, 437.195));
    i3 += dot(i3, i3.yzx + 19.19);
    vec2 starHash = fract((i3.xx + i3.yz) * i3.zy);
    starHash.y = 2.0 * starHash.y - 4.0 * starHash.y * starHash.y + 3.0 * starHash.y * starHash.y * starHash.y;

    float c = endRemapSat(starHash.x, 0.993, 1.0);
    float luminance = 0.04 * endRemapSat(r, 0.25, 0.0) * c * c;
    return luminance * iterationBlackbody(mix(4000.0, 8000.0, starHash.y));
}

// 带环巨行星：球面着色 + 环面遮挡/投影 + 大气散射
void endPlanet(inout vec3 color, vec3 rayDir, vec3 lightDir, vec3 shadowVec) {
    const float Rground = 20e6;
    const float Ratmo = 20.1e6;
    // 视点离地心越远，行星在天球上的张角越小
    vec3 eye = vec3(0.0, Rground + 15e6 / max(u_PA, 0.2), 0.0);

    float timeFactor = fract(u_Time * 0.0004 + 0.282) * TAU;
    float planetShadow = smoothstep(0.62, 0.35, timeFactor) + smoothstep(1.6, 1.87, timeFactor);
    float mie = endMie(0.8, dot(shadowVec, rayDir));

    float angleX = -1.57079633 + (0.2 * sin(timeFactor + 3.0) - 0.1);
    float angleY = timeFactor;
    mat3 rotX = mat3(1.0, 0.0, 0.0, 0.0, cos(angleX), -sin(angleX), 0.0, sin(angleX), cos(angleX));
    mat3 rotY = mat3(cos(angleY), 0.0, sin(angleY), 0.0, 1.0, 0.0, -sin(angleY), 0.0, cos(angleY));
    mat3 eyeRot = rotX * rotY;

    float ringAngle = 0.008 * sin(timeFactor + 4.6);
    mat3 ringRot = mat3(1.0, 0.0, 0.0, 0.0, cos(ringAngle), sin(ringAngle), 0.0, -sin(ringAngle), cos(ringAngle));
    mat3 ringRotInv = transpose(ringRot);

    rayDir = eyeRot * rayDir;
    lightDir = eyeRot * lightDir;
    vec3 rayDirRing = ringRot * rayDir;
    vec3 lightDirRing = ringRot * lightDir;

    vec3 ringOrigin = vec3(0.0, cos(ringAngle), sin(ringAngle)) * (eye.y / Rground);
    vec2 ringRadius = vec2(1.6, 2.6);

    vec3 surface = vec3(0.0);
    vec2 groundHit = endRaySphere(eye, rayDir, Rground);
    vec2 atmoHit = endRaySphere(eye, rayDir, Ratmo);
    vec3 surfacePos = rayDir * groundHit.x;
    vec3 surfaceNormal = normalize(surfacePos + vec3(0.0, eye.y, 0.0));

    if (groundHit.y > 0.0) {
        // 行星本体挡住背后的星空与吸积盘
        color = vec3(0.0);

        vec3 surfaceAlbedo = vec3(0.98, 0.87, 0.55);
        surface = endPpss(surfaceAlbedo, surfaceNormal, -rayDir, lightDir);

        // 行星环投在本体上的阴影
        vec3 origin = ringOrigin + surfacePos / Rground;
        vec3 ringPos = endRayPlane(origin, lightDirRing, vec3(0.0, 0.0, 1.0));
        float ringR = length(ringPos);
        if (ringR > ringRadius.x && ringR < ringRadius.y && dot(ringPos - origin, lightDirRing) > 0.0) {
            float accum = endRingAccum(ringR);
            surface *= exp(-pow(endSat(accum - 0.1) * 1.5, 3.0) * smoothstep(ringRadius.x, ringRadius.x * 1.1, ringR));
        }

        // 环面反射到行星上的微弱亮边
        float UdotN = endSat(dot(ringRotInv[2], surfaceNormal));
        float DdotN = endSat(dot(-ringRotInv[2], surfaceNormal));
        float OLdotN = endSat(dot(ringRotInv * normalize(vec3(-lightDir.xy, 0.0)), surfaceNormal));
        float ringLighting = endDisc(UdotN, 1.2, 1.5) * (1.0 - endDisc(UdotN, 3.4, 0.3));
        ringLighting += endDisc(DdotN, 1.2, 1.5) * (1.0 - endDisc(DdotN, 3.4, 0.3));
        ringLighting *= 1.0 - endDisc(OLdotN, 0.7, 1.3);

        surface += surfaceAlbedo * (1.5e-4 + ringLighting * 0.01);
    }

    // 大气：越贴近地面越明显
    if (atmoHit.y > 0.0) {
        float isGround = step(0.0, groundHit.y);
        float thickness = (atmoHit.y - atmoHit.x - (groundHit.y - groundHit.x) * isGround) * 1e-7;
        float topAtmoMie = mie * thickness * thickness;
        topAtmoMie *= mix(1.0, smoothstep(0.9, 0.4, dot(surfaceNormal, normalize(eye))), isGround);
        surface += topAtmoMie * vec3(0.65, 0.7, 1.0);
    }

    color += surface * 0.6;

    // 天空中的环面（环面倾角交替穿过视平面时淡入淡出）
    float inRing = endSat(abs(ringAngle) * 3000.0 - 0.8);
    float ring = 0.0;
    float transmittance = 1.0;

    if (rayDirRing.z * ringAngle < 0.0) {
        vec3 ringPos = endRayPlane(ringOrigin, rayDirRing, vec3(0.0, 0.0, 1.0));
        float rr = length(ringPos);
        if (rr > ringRadius.x && rr < ringRadius.y) {
            float accum = endRingAccum(rr);
            ring += pow(endSat(accum - 0.1) * 1.5, 3.0);
            ring *= smoothstep(ringRadius.x, ringRadius.x * 1.1, rr);

            if (ringPos.y < 0.0 && groundHit.y > 0.0) {
                ring *= 0.0;
            } else {
                transmittance *= exp2(-ring * 3.0);
            }

            float d = length(cross(lightDirRing, ringPos));
            ring *= 0.98 * max(smoothstep(0.8, 1.2, d), step(0.0, dot(lightDirRing, ringPos))) + 0.02;
        }
    }

    ring = mix(planetShadow * 0.49 + 0.01, ring, inRing);
    transmittance = mix(0.7, transmittance, inRing);

    color *= transmittance;
    ring *= 1.0 + mie * 10.0 * planetShadow;
    color += ring * 0.012 * vec3(1.0, 0.85, 0.60);
}

// 黑洞吸积盘：50 步压到 48 步，保证形状平滑的同时控制开销
void endBlackHole(inout vec3 color, vec3 rayDir, vec3 lightDir) {
    const int steps = 48;
    const float rSteps = 1.0 / 48.0;
    const float stepLength = 0.2;
    const float discRadius = 2.25;
    const float discWidth = 3.5;
    const float discInner = discRadius - discWidth * 0.5;

    float dither = fract(52.9829189 * fract(0.06711056 * gl_FragCoord.x + 0.00583715 * gl_FragCoord.y));

    vec3 eye = -lightDir * 8.0;
    vec3 rayPos = eye + rayDir * 3.0;

    // RotateMatrix(0.1, 0.0, -0.35)，y 轴为 0 时简化成 matx * matz
    float rx = 0.1;
    float rz = -0.35;
    mat3 matx = mat3(1.0, 0.0, 0.0, 0.0, cos(rx), sin(rx), 0.0, -sin(rx), cos(rx));
    mat3 matz = mat3(cos(rz), sin(rz), 0.0, -sin(rz), cos(rz), 0.0, 0.0, 0.0, 1.0);
    mat3 rotation = matx * matz;

    vec3 result = vec3(0.0);
    float transmittance = 1.0;
    rayPos += rayDir * stepLength * dither;

    // 便宜包围盒：视线离奇点太远就不可能命中盘面
    vec3 toOrigin = cross(eye, rayDir);
    if (dot(toOrigin, toOrigin) < 49.0) {
        for (int i = 0; i < steps; i++) {
            if (transmittance < 1e-4) break;

            // 引力扭曲：越靠近奇点光线偏折越强
            float singularityDist = length(rayPos);
            float warpFactor = 1.0 / (singularityDist * singularityDist + 0.000001);
            rayDir = normalize(rayDir + normalize(-rayPos) * warpFactor * 0.06);
            rayPos += rayDir * stepLength;

            vec3 discPos = rotation * rayPos;
            float r = length(discPos);
            float p = atan(-discPos.x, -discPos.z);
            float h = discPos.y;

            float radialGradient = 1.0 - endSat((r - discInner) / discWidth * 0.5);
            float dist = abs(h);
            float discThickness = max(0.1 * radialGradient, 1e-4);

            float fr = abs(r - discInner) + 0.4;
            fr = fr * fr;
            float fade = fr * fr * 0.04;
            float bloomFactor = 1.0 / (h * h * 40.0 + fade + 0.00002);
            bloomFactor *= endSat(2.0 - dist / discThickness);
            bloomFactor = bloomFactor * bloomFactor;

            float dr = 12.207 * pow(radialGradient, 4.0) * (1.0 - radialGradient);
            float density = dr * endSat(1.0 - dist / discThickness);
            density = endSat(density * 0.7);
            density = endSat(density + bloomFactor * 0.1);

            if (density > 0.0001) {
                vec3 discCoord = vec3(r, 0.0, h * 0.1) * 3.5;
                float fbmValue = iterationFbm(discCoord + u_Time * vec3(0.03, 0.05, 0.0));
                fbmValue *= fbmValue;
                fbmValue *= fbmValue;
                density *= fbmValue * dr;

                float gr = 1.0 - radialGradient;
                gr = gr * gr;
                float glowStrength = 1.0 / (gr * gr * 400.0 + 0.002);
                vec3 glow = iterationBlackbody(2700.0 + glowStrength * 50.0) * glowStrength;
                // 多普勒增亮
                glow *= sin(p - 1.07) * 0.75 + 1.0;

                float stepTransmittance = exp2(-density * 7.0);
                result += (1.0 - stepTransmittance) * transmittance * glow;
                transmittance *= stepTransmittance;
            }

            // 光子环
            vec2 torusSize = vec2(1.0, 0.01);
            float torusDist = length(length(discPos + vec3(0.0, -0.05, 0.0)) - torusSize);
            float bloomDisc = 1.0 / (pow(torusDist, 3.5) + 0.001);
            bloomDisc *= step(0.5, r);
            result += iterationBlackbody(12000.0) * bloomDisc * 0.1 * transmittance;
        }
    }

    result *= rSteps;

    color += endStars(rayDir, -lightDir);
    color *= transmittance;
    color += result;
}

vec4 styleIterationtEndSky(vec3 dir) {
    vec3 shadowVec = iterationShadowVector();
    vec3 sunVec = -shadowVec;

    vec3 color = vec3(0.0);
    endBlackHole(color, dir, shadowVec);
    endPlanet(color, dir, sunVec, shadowVec);

    // u_PB：曝光
    color *= u_PB;
    color = iterationAgX(max(color, vec3(1e-10)));
    // main() 里还会乘 1.4，这里先除回来
    color /= 1.4;
    return vec4(color, 1.0);
}

void main() {
    // 由相机基向量拼出每个像素的世界空间视线方向：
    // 图案锚定在世界里，转动视角时不会跟着屏幕一起转
    vec2 ndc = texCoord * 2.0 - 1.0;
    vec3 dir = normalize(u_CamForward + u_CamRight * (ndc.x * u_Tan.x) + u_CamUp * (ndc.y * u_Tan.y));

    // 等距柱状投影：绕天空一周正好循环 5 次（整数），保证左右接缝无缝
    float azimuth = atan(dir.x, -dir.z) / TAU;
    float elevation = asin(clamp(dir.y, -1.0, 1.0)) / TAU;

    // 横向绕天空的重复次数必须取整，否则在方位角 ±180° 处会留下一条接缝
    float repX = max(1.0, floor(5.0 * u_Scale + 0.5));
    vec2 uv = vec2(azimuth * repX, elevation * 5.0 * u_Scale + 0.5);

    vec4 style;
    if (u_Style < 0.5) {
        style = stylePlasma(dir);
    } else if (u_Style < 1.5) {
        style = styleNebula(dir);
    } else if (u_Style < 2.5) {
        style = styleAurora(azimuth, elevation);
    } else if (u_Style < 3.5) {
        style = styleVortex(dir);
    } else if (u_Style < 4.5) {
        style = styleStars(dir);
    } else if (u_Style < 5.5) {
        style = styleGalaxy(dir);
    } else if (u_Style < 6.5) {
        style = styleSunset(azimuth, elevation);
    } else if (u_Style < 7.5) {
        style = styleClouds(elevation, dir);
    } else if (u_Style < 8.5) {
        style = styleRipple(dir);
    } else if (u_Style < 9.5) {
        style = styleBlackHole(dir);
    } else if (u_Style < 10.5) {
        style = styleLava(dir);
    } else if (u_Style < 11.5) {
        style = styleFrost(dir);
    } else if (u_Style < 12.5) {
        style = styleWarp(dir);
    } else if (u_Style < 13.5) {
        style = styleOcean(dir);
    } else if (u_Style < 14.5) {
        style = styleMatrix(uv);
    } else if (u_Style < 15.5) {
        style = styleTunnel(dir);
    } else if (u_Style < 16.5) {
        style = styleKaleido(dir);
    } else if (u_Style < 17.5) {
        style = styleSolarFlare(dir);
    } else if (u_Style < 18.5) {
        style = styleCyberGrid(dir);
    } else if (u_Style < 19.5) {
        style = styleSolasEnd(dir);
    } else if (u_Style < 20.5) {
        style = styleIterationtEnd(dir);
    } else {
        style = styleIterationtEndSky(dir);
    }

    float alpha = clamp(style.a * clamp(mixFactor, 0.0, 1.0), 0.0, 1.0);
    vec3 background = mix(vec3(0.01, 0.02, 0.05), u_BackgroundColor.rgb, clamp(u_BackgroundColor.a, 0.0, 1.0));
    vec3 overlay = style.rgb * clamp(u_Color.rgb, 0.0, 1.0) * 1.4;
    fragColor = vec4(mix(background, overlay, alpha), 1.0);
}
