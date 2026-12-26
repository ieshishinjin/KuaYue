package cn.kycraft.kuayue.update.alias;

import com.mojang.logging.LogUtils;
import net.minecraftforge.registries.RegisterEvent;
import org.slf4j.Logger;

/**
 * Forge 1.20.1 has no registry alias API (added in a later Minecraft/NeoForge version).
 * Legacy ID migration is handled by the data upgraders instead.
 */
public final class LegacyAliasRegistrar {
    private static final Logger LOGGER = LogUtils.getLogger();

    private LegacyAliasRegistrar() {}

    public static void onRegister(RegisterEvent event) {
        // No registry aliases exist on Forge 1.20.1.
    }
}
