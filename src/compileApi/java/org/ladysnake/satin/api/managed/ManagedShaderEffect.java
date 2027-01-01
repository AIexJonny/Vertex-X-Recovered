package org.ladysnake.satin.api.managed;

// Compile-only declaration. Not included in the recovered library.
public interface ManagedShaderEffect {
    net.minecraft.client.gl.PostEffectProcessor getShaderEffect();
    void render(float delta);
    void setSamplerUniform(String name, int texture);
    void setUniformValue(String name, org.joml.Matrix4f value);
    void setUniformValue(String name, float x);
    void setUniformValue(String name, float x, float y);
    void setUniformValue(String name, float x, float y, float z);
    void setUniformValue(String name, float x, float y, float z, float w);
    void setUniformValue(String name, int x);
    void setUniformValue(String name, int x, int y);
    void setUniformValue(String name, int x, int y, int z);
    void setUniformValue(String name, int x, int y, int z, int w);
}
