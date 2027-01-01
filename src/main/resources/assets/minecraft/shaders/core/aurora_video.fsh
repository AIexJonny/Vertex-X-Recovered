#version 150
uniform sampler2D Sampler0;
uniform sampler2D Sampler1;
uniform vec4 View;
in vec2 texCoord0;
out vec4 fragColor;

mat2 rotation(float angle) {
    float c = cos(angle), s = sin(angle);
    return mat2(c, s, -s, c);
}

void main() {
    vec3 ray = vec3((texCoord0 - 0.5) * vec2(View.x, 1.0), 1.3);
    ray.yz *= rotation(View.z);
    ray.xz *= rotation(View.y);
    vec2 uv = vec2(atan(ray.x, ray.z) / 6.28318530718 + 0.5,
                   asin(normalize(ray).y) * 0.5 + 0.5);
    fragColor = mix(texture(Sampler0, uv), texture(Sampler1, uv), View.w);
}
