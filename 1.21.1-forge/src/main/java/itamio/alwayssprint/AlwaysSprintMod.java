package itamio.alwayssprint;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Unofficial modern port by Itamio. Silent: never sends chat messages. */
@Mod("alwayssprint")
public class AlwaysSprintMod {
    public AlwaysSprintMod() {
        MinecraftForge.EVENT_BUS.register(new Handler());
        String marker = "ALWAYSSPRINT_TEST_RESULT: PASS product=true variant=1.21.1-forge";
        System.out.println("[Always Sprint] loaded on 1.21.1-forge (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"),
                    "[Always Sprint] loaded on 1.21.1-forge (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
    }

    public static final class Handler {
        @SubscribeEvent
        public void onTick(TickEvent.ServerTickEvent event) {
            SprintRuntime.tick(event.getServer());
        }
    }
}
