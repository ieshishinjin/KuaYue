package cn.kycraft.kuayue.compat;

import cn.kycraft.lattice.compat.saved.SavedDataFactory;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

/** Forge 1.20.1 adapters for 1.21 SavedData.Factory storage calls. */
public final class SavedDataCompat {
    private SavedDataCompat() {}

    /** Loads or creates saved data using a 1.21-style factory. */
    public static <T extends SavedData> T computeIfAbsent(ServerLevel level, SavedDataFactory<T> factory, String name) {
        return cn.kycraft.kuayue.compat.SavedDataCompat.computeIfAbsent(level, factory.loader(level.registryAccess()), factory.constructor(), name);
    }

    /** Loads existing saved data using a 1.21-style factory, or returns {@code null}. */
    public static <T extends SavedData> T get(ServerLevel level, SavedDataFactory<T> factory, String name) {
        return cn.kycraft.kuayue.compat.SavedDataCompat.get(level, factory.loader(level.registryAccess()), name);
    }
}
