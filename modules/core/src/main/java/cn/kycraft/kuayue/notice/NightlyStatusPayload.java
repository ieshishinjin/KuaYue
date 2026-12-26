package cn.kycraft.kuayue.notice;

import cn.kycraft.kuayue.KuaYue;

import net.minecraft.network.FriendlyByteBuf;
import cn.kycraft.lattice.compat.network.ByteBufCodecs;
import cn.kycraft.lattice.compat.network.StreamCodec;
import cn.kycraft.lattice.compat.network.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** Tells a joining client whether the server runs a nightly KuaYue build. */
public record NightlyStatusPayload(boolean serverNightly) implements CustomPacketPayload {
    public static final Type<NightlyStatusPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(KuaYue.MODID, "nightly/status"));
    public static final StreamCodec<FriendlyByteBuf, NightlyStatusPayload> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.BOOL,
                    NightlyStatusPayload::serverNightly,
                    NightlyStatusPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
