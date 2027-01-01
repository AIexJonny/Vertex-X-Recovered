#version 150

uniform sampler2D DiffuseSampler;
uniform sampler2D imageTexture;
uniform vec2 InSize;
uniform int extent;
uniform float radius;
uniform float glow;
uniform int mode;
uniform float time;
uniform vec2 rainbowTime;
uniform vec2 strength;
uniform float factor;
uniform int quality;
uniform int pattern;
uniform float spacing;
uniform float patternAlpha;
uniform vec4 color;
uniform vec4 color2;
uniform vec4 outlineColor;
uniform vec4 outlineColor2;
uniform int useImage;

in vec2 texCoord;
in vec2 oneTexel;
out vec4 fragColor;

const float TAU = 6.28318530718;

float edgeDistance(float horizontal) {
    float best = horizontal * horizontal;
    for (int i = 1; i <= extent; ++i) {
        float y = float(i);
        if (y * y >= best) break;
        vec2 delta = vec2(0.0, oneTexel.y * y);
        float x = min(texture(DiffuseSampler, texCoord + delta).r,
                      texture(DiffuseSampler, texCoord - delta).r) * 255.0;
        best = min(best, x * x + y * y);
    }
    return sqrt(best);
}

float hash(vec2 p) {
    vec3 q = fract(p.xyx * vec3(0.1031, 0.1030, 0.0973));
    q += dot(q, q.yzx + 33.33);
    return fract((q.x + q.y) * q.z);
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash(i), hash(i + vec2(1, 0)), f.x),
               mix(hash(i + vec2(0, 1)), hash(i + vec2(1, 1)), f.x), f.y);
}

vec4 shade(vec2 p, bool line) {
    vec4 a = line ? outlineColor : color;
    vec4 b = line ? outlineColor2 : color2;
    float t = time;
    if (mode == 0) return a;
    if (mode == 1) {
        float k = 0.5 + 0.5 * sin(dot(p, vec2(4.6, 7.0)) - t * 1.25);
        return mix(a, b, k);
    }
    if (mode == 2) {
        vec2 q = p * 3.6;
        int layers = 3 + (quality + 3) / 4;
        for (int i = 1; i <= layers; ++i) {
            float f = float(i);
            q += 0.58 / f * sin(q.yx * (f + 0.5) + vec2(t, -t) * 0.7 + f);
        }
        float d = abs(sin(q.x + q.y * 1.4 - t * 0.55));
        vec4 tint = mix(a, b, smoothstep(0.02, 0.92, d));
        tint.rgb = tint.rgb * (0.52 + 0.43 * exp(-3.0 * d)) + 0.54 * exp(-14.0 * d);
        return tint;
    }
    if (mode == 3) {
        float phase = (line ? rainbowTime.y : rainbowTime.x) * 0.145;
        vec3 wheel = 0.55 + 0.45 * cos(TAU * (dot(p, vec2(0.65, 0.88)) - phase
                                               + vec3(0.0, 0.667, 0.333)));
        return vec4(mix(a.rgb, wheel, line ? strength.y : strength.x), a.a);
    }
    if (mode == 4) {
        // Soft folds with a brighter leading edge and fine vertical light streaks.
        float bend = sin(p.x * 6.0 + t * 0.52) * 0.11 + sin(p.x * 13.0 - t * 0.48) * 0.035;
        float wave = fract((p.y + bend) * 3.8 - 0.10 * t);
        float curtain = smoothstep(0.0, 0.10, wave) * exp(-3.4 * wave);
        float rays = 0.72 + 0.28 * noise(vec2(p.x * 160.0 + t, t * 0.45));
        vec4 tint = mix(a, b, 0.5 + 0.5 * sin(p.x * 7.0 + p.y * 3.0 + t * 0.6));
        tint.rgb = tint.rgb * (0.55 + 0.48 * rays) + vec3(0.33, 0.92, 0.64) * curtain * rays;
        return tint;
    }
    if (mode == 5) {
        // Clouds drift independently of a stable star field.
        vec2 q = p * 4.5 + vec2(t * 0.09, -t * 0.05);
        float cloud = 0.56 * noise(q) + 0.29 * noise(q * 2.4) + 0.15 * noise(q * 5.3);
        vec4 tint = mix(a, b, smoothstep(0.35, 0.68, cloud));
        tint.rgb *= 0.25 + 0.95 * smoothstep(0.25, 0.74, cloud);
        vec2 grid = p * 44.0;
        vec2 cell = floor(grid);
        float seed = hash(cell);
        vec2 d = fract(grid) - 0.2 - 0.6 * vec2(hash(cell + 3.0), hash(cell + 7.0));
        float star = 1.0 - smoothstep(0.015, 0.075, length(d));
        star += 0.28 * exp(-14.0 * length(d));
        tint.rgb += vec3(1.0, 0.94, 0.86) * star * smoothstep(0.46, 0.95, seed)
                   * (0.8 + 0.35 * sin(2.3 * t + seed * 71.0));
        return tint;
    }
    if (mode == 6) {
        // Triangular cuts refract a narrow moving highlight.
        vec2 q = vec2(p.x + 0.57735 * p.y, 1.1547 * p.y) * 12.0;
        vec2 f = fract(q);
        float facet = hash(floor(q) + step(1.0, f.x + f.y) * 13.6);
        float light = 0.5 + 0.5 * cos(8.0 * p.x - 5.0 * p.y + 2.1 * facet - t);
        vec4 tint = mix(a, b, facet);
        tint.rgb *= 0.55 + 0.53 * light;
        tint.rgb += vec3(0.45, 0.38, 0.43) * pow(light, 18.0);
        return tint;
    }
    if (mode == 8) {
        // Matte: even fill and a crisp, slightly lighter contour.
        return vec4(line ? mix(a.rgb, vec3(1.0), 0.25) : a.rgb, a.a);
    }
    if (mode == 9) {
        // Frost: translucent, cool glass without screen-space texture.
        vec3 cool = mix(a.rgb, b.rgb, 0.68);
        return vec4(mix(cool, vec3(1.0), line ? 0.62 : 0.28), a.a * (line ? 1.0 : 0.66));
    }
    if (mode == 10) {
        // Fade: a single broad wash, with no repeating bands.
        float blend = smoothstep(-0.34, 0.34, p.y + 0.055 * sin(0.72 * t));
        return mix(a, b, blend);
    }
    if (mode == 11) {
        // Silk: asymmetric satin folds with a pearl highlight.
        float warp = p.y + 0.12 * sin(6.0 * p.x - 0.58 * t)
                   + 0.045 * sin(14.0 * p.x + 4.0 * p.y + 0.68 * t);
        float phase = 29.0 * warp + 6.0 * p.x - 0.82 * t;
        float fold = 0.5 + 0.5 * sin(phase + 0.48 * sin(phase));
        float shine = 0.5 + 0.5 * cos(phase - 0.7);
        vec4 tint = mix(a, b, fold);
        tint.rgb = tint.rgb * (0.42 + 0.61 * fold) + vec3(0.42, 0.38, 0.32) * pow(shine, 9.0);
        return tint;
    }
    if (mode == 12) {
        // Onyx: smoked fill with a clean accent line.
        return vec4(line ? a.rgb : a.rgb * 0.22, a.a);
    }
    if (mode == 13) {
        // Pulse: only the contour breathes. The body stays flat.
        if (!line) return vec4(b.rgb, a.a);
        float pulse = 0.5 - 0.5 * cos(t * 1.65);
        return mix(a, b, pulse);
    }
    // Ripple: interference between two moving wavefronts.
    vec2 q = p + vec2(sin(0.41 * t), cos(0.37 * t)) * 0.12;
    float wave = 40.0 * length(q) - 2.0 * t + 1.5 * sin(17.0 * length(q + vec2(0.37, 0.2)) - t);
    float ring = 0.5 + 0.5 * cos(wave);
    vec4 tint = mix(a, b, ring);
    tint.rgb = tint.rgb * (0.68 + 0.28 * ring) + 0.32 * pow(ring, 10.0);
    return tint;
}

void main() {
    vec2 mask = texture(DiffuseSampler, texCoord).rg;
    bool line = mask.g == 0.0;
    float coverage = mask.g;
    if (line) {
        if (extent == 0) { fragColor = vec4(0.0); return; }
        float d = edgeDistance(mask.r * 255.0);
        if (d > float(extent) + 0.01) { fragColor = vec4(0.0); return; }
        float core = 1.0 - smoothstep(radius, radius + 0.85, d);
        float fade = max(d - radius, 0.0) / max(1.0, float(extent) - radius);
        coverage = max(core, min(0.85, glow * 0.46) * exp(-4.0 * fade * fade));
    }
    vec2 p = (texCoord - 0.5) * InSize / min(InSize.x, InSize.y) * (0.5 / max(0.1, factor));
    vec4 tint = shade(p, line);
    if (!line) {
        if (useImage != 0) {
            vec2 size = vec2(textureSize(imageTexture, 0));
            vec2 scale = InSize / max(size, vec2(1.0));
            vec2 uv = (texCoord - 0.5) * scale / max(scale.x, scale.y) + 0.5;
            vec4 pic = texture(imageTexture, vec2(uv.x, 1.0 - uv.y));
            tint.rgb = pic.rgb;
            tint.a *= pic.a;
        }
        if (pattern != 0) {
            vec2 cell = abs(mod(gl_FragCoord.xy - 0.5 + 0.5 * spacing, spacing) - 0.5 * spacing);
            float distanceToMark = pattern == 1 ? length(cell) : min(cell.x, cell.y);
            float mark = (1.0 - smoothstep(0.2, 1.05, distanceToMark)) * patternAlpha;
            tint.rgb = mix(tint.rgb, vec3(1.0), 0.56 * mark);
        }
    }
    fragColor = vec4(clamp(tint.rgb, 0.0, 1.0), clamp(tint.a * coverage, 0.0, 1.0));
}
