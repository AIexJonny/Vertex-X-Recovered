package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.AutoEzSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.Type075;
import java.util.List;
import java.util.Random;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.player.PlayerEntity;

public class AutoEZModule extends ClientModule {
   private static final String qTts7 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
   public final List<String> x2Sv = List.of(
      "呐呐~杂鱼哥哥不会这样就被捉弄的不会说话了吧♡",
      "嘻嘻~杂鱼哥哥不会以为竖个大拇哥就能欺负我了吧~不会吧♡不会吧♡",
      "杂鱼哥哥怎么可能欺负得了别人呢~只能欺负自己哦♡~",
      "哥哥真是好欺负啊♡嘻嘻~",
      "哎♡~杂鱼说话就是无趣唉~",
      "呐呐~杂鱼哥哥发这个是想教育我吗~嘻嘻~怎么可能啊♡",
      "什么嘛~废柴哥哥会想这种事情啊~唔呃",
      "把你肮脏的目光拿开啦~很恶心哦♡",
      "咱的期待就是被你这样的笨蛋破坏了~♡"
   );
   public final List<String> field_0983cD = List.of(
      "鼠标明天到，触摸板打的",
      "转人工",
      "收徒",
      "不收徒",
      "有真人吗",
      "墨镜上车",
      "素材局",
      "不接单",
      "接单",
      "征婚",
      "4399?",
      "暂时不考虑打职业",
      "bot?",
      "叫你家大人来打",
      "假肢上门安装",
      "浪费我的网费",
      "不收残疾人",
      "下课",
      "自己找差距",
      "不接代",
      "代+",
      "这样的治好了也流口水",
      "人机",
      "人机怎么调难度啊",
      "只收不被0封的",
      "Bot吗这是",
      "领养",
      "纳亲",
      "正视差距",
      "近亲繁殖?",
      "我玩的是新手教程?",
      "来调灵敏度的",
      "来调参数的",
      "小号",
      "不是本人别加",
      "下次记得晚点玩",
      "随便玩玩,不带妹",
      "扣1上车"
   );
   private final EnumSetting<AutoEZModule.Type> type = this.register(new EnumSetting<>("Type", AutoEZModule.Type.Bot));
   final StringSetting message = this.register(new StringSetting("Message", "EZ %player%", () -> {
      boolean flag;
      if (this.type.getValue() == AutoEZModule.Type.Custom) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   final Random IJ1equ = new Random();
   private final NumberSetting range = this.register(new NumberSetting("Range", 10.0, 0.0, 20.0, 0.1));
   private final NumberSetting random = this.register(new NumberSetting("Random", 3.0, 0.0, 20.0, 1.0));
   private final AutoEzSetting file = new AutoEzSetting("File");

   public AutoEZModule() {
      super("AutoEZ", ClientModule.Category.Misc);
      this.setLocalizedName("自动嘲讽");
      this.file
         .method334(
            "Use a .txt preset from Vertex-fabric/autoez: left click to use, right click to cancel. Lines are sent in order and loop, %player% is replaced."
         );
      this.addSetting(this.file);
   }

   @Override
   public void onEnable() {
      this.file.method425();
   }

   @EventHandler
   public void method1404(Type075 var1) {
      PlayerEntity playerentity = var1.method1282();
      if (playerentity != mc.player && !Frog.FRIEND.method1585(playerentity)) {
         if (this.range.getValue() > 0.0 && mc.player.distanceTo(playerentity) > this.range.getValue()) {
            return;
         }

         String s = this.file.method426();
         if (s != null) {
            mc.getNetworkHandler().sendChatMessage(s.replace("%player%", playerentity.getName().getString()));
            return;
         }

         String s1 = this.method204(this.random.getInt());
         if (!s1.isEmpty()) {
            String s2 = s1;
            s1 = " " + s2;
         }

         switch ((AutoEZModule.Type)this.type.getValue()) {
            case Bot:
               ClientPlayNetworkHandler clientplaynetworkhandler1 = mc.getNetworkHandler();
               String s12 = this.field_0983cD.get(this.IJ1equ.nextInt(this.field_0983cD.size() - 1));
               String s13 = playerentity.getName().getString();
               String s5 = s1;
               String s4 = s13;
               String s3 = s12;
               clientplaynetworkhandler1.sendChatMessage(s3 + " " + s4 + s5);
               break;
            case Custom:
               ClientPlayNetworkHandler clientplaynetworkhandler = mc.getNetworkHandler();
               String s11 = this.message.getValue().replaceAll("%player%", playerentity.getName().getString());
               String s7 = s1;
               String s6 = s11;
               clientplaynetworkhandler.sendChatMessage(s6 + s7);
               break;
            case AutoSex:
               ClientPlayNetworkHandler clientplaynetworkhandler2 = mc.getNetworkHandler();
               String s14 = this.x2Sv.get(this.IJ1equ.nextInt(this.x2Sv.size() - 1));
               String s15 = playerentity.getName().getString();
               String s10 = s1;
               String s9 = s15;
               String s8 = s14;
               clientplaynetworkhandler2.sendChatMessage(s8 + " " + s9 + s10);
         }
      }
   }

   private String method204(int var1) {
      StringBuilder stringbuilder = new StringBuilder(var1);

      for (int i = 0; i < var1; i++) {
         int j = this.IJ1equ.nextInt("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".length());
         stringbuilder.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(j));
      }

      return stringbuilder.toString();
   }

   public enum Type {
      Bot,
      Custom,
      AutoSex;
   }
}
