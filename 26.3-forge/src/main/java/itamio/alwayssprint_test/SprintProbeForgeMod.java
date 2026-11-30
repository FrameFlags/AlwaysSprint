package itamio.alwayssprint_test;

import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.TickEvent;

@Mod("alwayssprint_test")
public final class SprintProbeForgeMod {
    private static int ticks;
    public SprintProbeForgeMod() {
        TickEvent.ServerTickEvent.Post.BUS.addListener(event -> SprintProbe.onTick(event.server(), ++ticks));
        PlayerEvent.PlayerLoggedInEvent.BUS.addListener(event ->
                SprintProbe.onJoin((net.minecraft.server.level.ServerPlayer) event.getEntity(), ticks));
    }
}
