#version 150

uniform sampler2D DiffuseSampler;
uniform int extent;
in vec2 texCoord;
in vec2 oneTexel;
out vec4 fragColor;

// Red stores the nearest horizontal hit in pixels, green the original coverage.
// The vertical pass completes the distance search without a square sample kernel.
void main() {
    float mask = texture(DiffuseSampler, texCoord).a;
    float nearest = mask > 0.0 ? 0.0 : 255.0;
    if (mask == 0.0) {
        for (int x = 1; x <= extent; ++x) {
            vec2 dx = vec2(oneTexel.x * float(x), 0.0);
            if (max(texture(DiffuseSampler, texCoord - dx).a,
                    texture(DiffuseSampler, texCoord + dx).a) > 0.0) {
                nearest = float(x);
                break;
            }
        }
    }
    fragColor = vec4(nearest / 255.0, mask, 0.0, 1.0);
}
