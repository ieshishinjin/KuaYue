package cn.kycraft.kuayue.content.tech_tree;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Per-player tech tree progress stored in the player's persistent Forge NBT.
 *
 * <p>Forge 1.20.1 has no data attachment API, so the state lives in a compact NBT compound
 * inside {@code player.getPersistentData()} and is cached while the player is online.</p>
 */
public final class PlayerProgress {

    public static final ResourceLocation ATTACHMENT_ID = new ResourceLocation("kuayue", "tech_tree");
    private static final String TAG = "kuayue_tech_tree";
    private static final Map<UUID, UnlockState> CACHE = new ConcurrentHashMap<>();

    private PlayerProgress() {
    }

    /** Returns the live progress object for a player, loading it from persistent data on first use. */
    public static UnlockState of(ServerPlayer player) {
        return CACHE.computeIfAbsent(player.getUUID(), id -> load(player));
    }

    private static UnlockState load(ServerPlayer player) {
        UnlockState state = new UnlockState();
        CompoundTag data = player.getPersistentData();
        if (data.contains(TAG, net.minecraft.nbt.Tag.TAG_COMPOUND)) {
            state.read(data.getCompound(TAG), player.level().registryAccess());
        }
        return state;
    }

    /** Writes the cached progress back to the player's persistent data. */
    public static void save(ServerPlayer player) {
        UnlockState state = CACHE.get(player.getUUID());
        if (state == null) return;
        CompoundTag tag = new CompoundTag();
        state.write(tag, player.level().registryAccess());
        player.getPersistentData().put(TAG, tag);
    }

    /** Copies cached progress when the player entity is cloned across dimensions/death. */
    public static void clone(ServerPlayer original, ServerPlayer replacement) {
        UnlockState existing = CACHE.remove(original.getUUID());
        if (existing == null) existing = load(original);
        CACHE.put(replacement.getUUID(), existing);
    }

    /** Replaces the live cached progress for a player and persists it. */
    public static void set(ServerPlayer player, UnlockState state) {
        if (state == null) CACHE.remove(player.getUUID());
        else {
            CACHE.put(player.getUUID(), state);
            save(player);
        }
    }

    /** Drops cached state when the player disconnects. */
    public static void unload(UUID playerId) {
        CACHE.remove(playerId);
    }
}
