#version 150

in vec2 uv;
out vec4 color;

uniform sampler2D uCurrent;
uniform sampler2D uDepth;
uniform mat4 uInverse;
uniform mat4 uPrevious;
uniform vec3 uCameraDelta;
uniform float uExposure;
uniform bool uPerformance;
uniform int uHands; // 0 = world, 1 = hands, 2 = hands with tile culling
uniform sampler2D uHandMask;
uniform sampler2D uBackground;
uniform mat4 uLeft;
uniform mat4 uRight;

vec3 tap(vec2 at, vec3 background, bool hand) {
    // Never drag a neighboring piece of the world across the hand silhouette.
    if (hand && textureLod(uDepth, at, 0.0).r >= 1.0) return background;
    return textureLod(uCurrent, at, 0.0).rgb;
}

// Constant bounds let the driver unroll the saturated shutter in either mode.
vec3 fullBlur(vec3 sum, vec2 stride, vec2 border, bool hand, vec3 background, int count) {
    for (int i = 1; i <= count; ++i) {
        vec2 offset = stride * float(i);
        sum += tap(clamp(uv + offset, border, 1.0 - border), background, hand);
        sum += tap(clamp(uv - offset, border, 1.0 - border), background, hand);
    }
    return sum / float(2 * count + 1);
}

// Specialize the loop for each layer so world taps never fetch hand depth.
vec3 blur(vec3 center, vec2 stride, vec2 border, float radius, int pairs, bool hand, vec3 background) {
    if (radius >= 10.0) {
        // Double the spacing only once all ten pairs have full weight.
        // This keeps the outermost taps and fractional edges in the same place.
        if (uPerformance) return fullBlur(center, stride * 2.0, border, hand, background, 5);
        return fullBlur(center, stride, border, hand, background, 10);
    }

    vec3 sum = center;
    float total = 1.0;
    for (int i = 1; i <= pairs; ++i) {
        vec2 offset = stride * float(i);
        float weight = min(1.0, radius - float(i) + 1.0) * smoothstep(0.5, 1.0, radius);
        sum += tap(clamp(uv + offset, border, 1.0 - border), background, hand) * weight;
        sum += tap(clamp(uv - offset, border, 1.0 - border), background, hand) * weight;
        total += 2.0 * weight;
    }
    return sum / total;
}

void main() {
    vec4 center = texture(uCurrent, uv);
    color = center;
    if (uHands == 2 && texelFetch(uHandMask, ivec2(gl_FragCoord.xy) / 8, 0).r > 0.5) return;

    // Minecraft uses OpenGL depth [0,1] and camera-relative world coordinates.
    float depth = textureLod(uDepth, uv, 0.0).r;
    vec4 oldClip;
    if (uHands != 0) {
        // Just outside the silhouette, estimate travel at typical first-person depth.
        float z = depth < 1.0 ? depth : 0.92;
        vec4 clip = vec4(uv * 2.0 - 1.0, z * 2.0 - 1.0, 1.0);
        oldClip = (uv.x < 0.5 ? uLeft : uRight) * clip;
    } else {
        vec4 world = uInverse * vec4(uv * 2.0 - 1.0, depth * 2.0 - 1.0, 1.0);
        // The sky rotates with the view but has no translational parallax.
        if (depth < 1.0) world.xyz += uCameraDelta * world.w;
        oldClip = uPrevious * world;
    }
    if (oldClip.w <= 0.00001) return;

    vec2 size = vec2(textureSize(uCurrent, 0));
    vec2 motion = ((oldClip.xy / oldClip.w) * 0.5 + 0.5 - uv) * size;
    float distancePx = length(motion);
    float radius = min(24.0, distancePx * uExposure * 0.5);
    if (radius <= 0.5) return;

    // Adaptive, symmetric shutter. Fade in the outer pair for fractional travel.
    int pairs = min(10, int(ceil(radius)));
    vec2 stride = motion / distancePx * max(1.0, radius / float(pairs)) / size;
    vec2 border = 0.5 / size;
    if (uHands != 0) {
        vec3 background = depth < 1.0 ? textureLod(uBackground, uv, 0.0).rgb : center.rgb;
        color.rgb = blur(center.rgb, stride, border, radius, pairs, true, background);
    } else {
        color.rgb = blur(center.rgb, stride, border, radius, pairs, false, center.rgb);
    }
}
