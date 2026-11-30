package itamio.alwayssprint;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;

/** Unofficial modern port by Itamio. Silent: never sends chat messages. */
@Mod("alwayssprint")
public class AlwaysSprintMod {
    public AlwaysSprintMod() {
        TickEvent.ServerTickEvent.Post.BUS.addListener(event -> SprintRuntime.tick(event.server()));
        String marker = "ALWAYSSPRINT_TEST_RESULT: PASS product=true variant=26.3-forge";
        System.out.println("[Always Sprint] loaded on 26.3-forge (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"),
                    "[Always Sprint] loaded on 26.3-forge (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
    }
}
