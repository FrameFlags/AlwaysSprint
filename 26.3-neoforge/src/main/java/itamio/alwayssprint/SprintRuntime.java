package itamio.alwayssprint;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

import java.util.WeakHashMap;

/** Server-side: keeps players sprinting while they move, using vanilla rules only. */
public final class SprintRuntime {
    private SprintRuntime() {}

    private static final WeakHashMap<ServerPlayer, double[]> LAST_POSITION = new WeakHashMap<>();

    public static void tick(MinecraftServer server) {
        if (server == null) return;
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (player == null || player.isDeadOrDying()) continue;
            double[] last = LAST_POSITION.get(player);
            double dx = 0.0, dz = 0.0;
            if (last != null) {
                dx = player.getX() - last[0];
                dz = player.getZ() - last[1];
            }
            LAST_POSITION.put(player, new double[] { player.getX(), player.getZ() });
            Vec3 velocity = player.getDeltaMovement();
            boolean moving = AlwaysSprintLogic.isMoving(dx, dz, velocity.x, velocity.z);
            // canSprint() is the vanilla gate: sneaking, low hunger, air, etc.
            if (AlwaysSprintLogic.shouldSprint(moving, player.canSprint()) && !player.isSprinting()) {
                player.setSprinting(true);
            }
        }
    }
}
