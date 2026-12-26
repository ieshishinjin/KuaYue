package net.minecraft.server.network;

import cn.kycraft.lattice.compat.network.CustomPacketPayload;

import java.util.function.Consumer;

/**
 * Forge 1.20.1 compile-time stand-in for Minecraft 1.21's configuration-phase task.
 *
 * <p>1.20.1 has no configuration protocol phase; KuaYue's pack-set gate compiles against this
 * interface but is not executed during connection setup on Forge 1.20.1.</p>
 */
public interface ConfigurationTask {
    /** Starts the task, sending any configuration payloads through {@code sender}. */
    void start(Consumer<CustomPacketPayload> sender);

    /** Returns the task type identifier. */
    Type type();

    /** Identifier of a configuration task. */
    final class Type {
        private final String id;

        public Type(String id) {
            this.id = id;
        }

        public String id() {
            return id;
        }
    }
}
