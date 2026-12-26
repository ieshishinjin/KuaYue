package cn.kycraft.kuayue.client.settings;

import cn.kycraft.kuayue.client.creative.CreativeFilterClientEvents;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModContainer;

/** Client-only registration points for KuaYue settings screens. */
public final class SettingsClientEntrypoints {
    private SettingsClientEntrypoints() {
    }

    public static void install(ModContainer container) {
        CreativeFilterClientEvents.install();
        container.registerExtensionPoint(
                ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory(
                        (minecraft, parent) -> KuaYueSettingsScreens.mainScreen(parent))
        );
    }
}
