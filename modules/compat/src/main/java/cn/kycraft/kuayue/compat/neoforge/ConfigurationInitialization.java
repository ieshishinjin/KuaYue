package cn.kycraft.kuayue.compat.neoforge;

import cn.kycraft.kuayue.compat.mc.ServerConfigurationPacketListener;
import cn.kycraft.kuayue.compat.mc.ConfigurationTask;

import java.util.function.Consumer;

/**
 * Forge 1.20.1 compile-time stand-in for NeoForge's configuration initialization hook.
 */
public final class ConfigurationInitialization {
    private ConfigurationInitialization() {}

    /** Retained for mixin compatibility; Forge 1.20.1 has no configuration phase. */
    public static void configureEarlyTasks(ServerConfigurationPacketListener listener, Consumer<ConfigurationTask> tasks) {
    }
}
