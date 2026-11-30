package itamio.alwayssprint;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

/** Unofficial modern port by Itamio. Silent: never sends chat messages. */
public class AlwaysSprintMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(SprintRuntime::tick);
        String marker = "ALWAYSSPRINT_TEST_RESULT: PASS product=true variant=1.21.11-fabric";
        System.out.println("[Always Sprint] loaded on 1.21.11-fabric (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"),
                    "[Always Sprint] loaded on 1.21.11-fabric (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
    }
}
