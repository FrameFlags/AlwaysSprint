package itamio.alwayssprint_test;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("alwayssprint_test")
public final class SprintProbeForgeMod {
    private static int ticks;
    public SprintProbeForgeMod() { MinecraftForge.EVENT_BUS.register(this); }
    @SubscribeEvent
    public void onLogin(PlayerEvent.PlayerLoggedInEvent e) {
        SprintProbe.onJoin((net.minecraft.server.level.ServerPlayer) e.getEntity(), ticks);
    }
    @SubscribeEvent
    public void onTick(TickEvent.ServerTickEvent e) { ticks++; SprintProbe.onTick(e.getServer(), ticks); }
}
