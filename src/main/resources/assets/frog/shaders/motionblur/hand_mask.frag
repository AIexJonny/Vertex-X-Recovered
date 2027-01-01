#version 150

uniform sampler2D uSource;
uniform ivec2 uTileSize;
out float emptyTile;

void main() {
    ivec2 cell = ivec2(gl_FragCoord.xy);
    float nearest = 1.0;
    if (uTileSize.x == 0) {
        // A cleared first-person depth pixel is 1.0. Include partial tiles at the edges.
        ivec2 last = textureSize(uSource, 0) - 1;
        for (int y = 0; y < 8; ++y)
            for (int x = 0; x < 8; ++x)
                nearest = min(nearest, texelFetch(uSource, min(cell * 8 + ivec2(x, y), last), 0).r);
    } else {
        // Include three neighboring tiles in each direction for the 24px maximum radius.
        for (int y = -3; y <= 3; ++y)
            for (int x = -3; x <= 3; ++x)
                nearest = min(nearest, texelFetch(uSource, clamp(cell + ivec2(x, y), ivec2(0), uTileSize - 1), 0).r);
    }
    emptyTile = step(1.0, nearest);
}
