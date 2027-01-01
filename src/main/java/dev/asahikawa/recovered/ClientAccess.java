package dev.asahikawa.recovered;

import net.minecraft.client.MinecraftClient;

public interface ClientAccess {
   MinecraftClient mc = MinecraftClient.getInstance();
}
