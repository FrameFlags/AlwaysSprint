package itamio.alwayssprint_test;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.nio.file.Files;
import java.nio.file.Path;

/** Silent CI probe: simulates movement and verifies sprint is applied and sustained. */
public final class SprintProbe {
    private SprintProbe() {}

    private static final String PREFIX = "AS_SPRINT_TEST_RESULT:";
    private static ServerPlayer targetPlayer;
    private static int startTick, firstCheckTick, secondCheckTick;
    private static boolean finished, sprintOk, sustainedOk;

    public static void onJoin(ServerPlayer player, int tick) {
        if (targetPlayer == null && player != null) {
            targetPlayer = player;
            startTick = tick;
            firstCheckTick = tick + 30;
            secondCheckTick = tick + 60;
            System.out.println("[AS_PROBE] step=begin");
        }
    }

    public static void onTick(MinecraftServer server, int tick) {
        if (finished || targetPlayer == null || server == null) return;
        ServerPlayer player = server.getPlayerList().getPlayers().stream()
                .filter(p -> p == targetPlayer).findFirst().orElse(null);
        if (player == null) {
            if (tick - startTick > 1200) emit();
            return;
        }
        // Request movement every tick: the runtime detects velocity/position change.
        player.setDeltaMovement(0.5, 0.0, 0.0);

        if (tick >= firstCheckTick && !sprintOk) {
            sprintOk = player.isSprinting();
            System.out.println("[AS_PROBE] step=first sprint=" + sprintOk);
        }
        if (tick >= secondCheckTick) {
            sustainedOk = player.isSprinting();
            emit();
        } else if (tick - startTick > 1800) {
            emit();
        }
    }

    private static void emit() {
        boolean ok = sprintOk && sustainedOk;
        String line = PREFIX + " " + (ok ? "PASS" : "FAIL")
                + " sprint=" + sprintOk + " sustained=" + sustainedOk;
        String text = line + "\n";
        try {
            Files.writeString(Path.of("as-sprint-result.txt"), text);
            Files.writeString(Path.of("run/as-sprint-result.txt"), text);
        } catch (Exception ignored) {}
        System.out.println("[AS_PROBE] " + line);
        finished = true;
    }
}
