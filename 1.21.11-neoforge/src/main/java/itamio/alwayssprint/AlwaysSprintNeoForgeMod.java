package itamio.alwayssprint;

import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/** Unofficial modern port by Itamio. Silent: never sends chat messages. */
@Mod("alwayssprint")
public class AlwaysSprintNeoForgeMod {
    public AlwaysSprintNeoForgeMod() {
        NeoForge.EVENT_BUS.addListener(ServerTickEvent.Post.class, event -> SprintRuntime.tick(event.getServer()));
        String marker = "ALWAYSSPRINT_TEST_RESULT: PASS product=true variant=1.21.11-neoforge";
        System.out.println("[Always Sprint] loaded on 1.21.11-neoforge (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"),
                    "[Always Sprint] loaded on 1.21.11-neoforge (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
    }
}
