package net.neoforged.neoforge.network.configuration;

import cn.kycraft.lattice.compat.network.CustomPacketPayload;
import net.minecraft.server.network.ConfigurationTask;

import java.util.function.Consumer;

/**
 * Forge 1.20.1 compile-time stand-in for NeoForge's custom configuration task contract.
 */
public interface ICustomConfigurationTask extends ConfigurationTask {
    /** Runs the task body. */
    void run(Consumer<CustomPacketPayload> sender);

    @Override
    default void start(Consumer<CustomPacketPayload> sender) {
        run(sender);
    }
}
