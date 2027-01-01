package org.ladysnake.satin.api.managed;

// Compile-only declaration. Not included in the recovered library.
import net.minecraft.util.Identifier;

public interface ShaderEffectManager {
    static ShaderEffectManager getInstance() { throw new UnsupportedOperationException(); }
    ManagedShaderEffect manage(Identifier name);
    ManagedShaderEffect manage(Identifier name, java.util.function.Consumer<ManagedShaderEffect> init);
    ManagedCoreShader manageCoreShader(Identifier name, net.minecraft.client.render.VertexFormat format);
}
