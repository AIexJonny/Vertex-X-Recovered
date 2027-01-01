package dev.asahikawa.recovered.other;

import com.google.common.collect.Lists;
import dev.asahikawa.recovered.ClientAccess;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.math.Vec3d;

public class Type025 implements ClientAccess {
   public static void method592(Vec3d var0, Type025.TeleportType var1, Runnable var2) {
      switch (var1) {
         case Legacy:
            method593(var0, var2);
            break;
         case New:
            method594(var0, var2);
      }
   }

   public static void method593(Vec3d var0, Runnable var1) {
      ArrayList<Vector3> arraylist = Type076.method1631(var0);
      arraylist.removeFirst();
      arraylist.forEach(var0x -> mc.player.networkHandler.sendPacket(new PositionAndOnGround(var0x.x(), var0x.y(), var0x.z(), false)));
      var1.run();
      List<Vector3> list = Lists.reverse(arraylist);
      list.removeFirst();
      list.forEach(var0x -> mc.player.networkHandler.sendPacket(new PositionAndOnGround(var0x.x(), var0x.y(), var0x.z(), false)));
      mc.player.networkHandler.sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), false));
   }

   public static void method594(Vec3d var0, Runnable var1) {
      int j = (int)Math.ceil(mc.player.getPos().distanceTo(var0) / 10.0) - 1;

      for (int i = 0; i < j; i++) {
         mc.player.networkHandler.sendPacket(new OnGroundOnly(true));
      }

      mc.player.networkHandler.sendPacket(new PositionAndOnGround(var0.x, var0.y, var0.z, true));
      var1.run();

      for (int k = 0; k < j; k++) {
         mc.player.networkHandler.sendPacket(new OnGroundOnly(true));
      }

      mc.player.networkHandler.sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), false));
   }

   public static void method595(Vec3d var0) {
      int i = (int)Math.ceil(mc.player.getPos().distanceTo(var0) / 10.0) - 1;

      for (int j = 0; j < i; j++) {
         mc.player.networkHandler.sendPacket(new OnGroundOnly(true));
      }

      mc.player.networkHandler.sendPacket(new PositionAndOnGround(var0.x, var0.y, var0.z, true));
   }

   public enum TeleportType {
      Legacy,
      New;
   }
}
