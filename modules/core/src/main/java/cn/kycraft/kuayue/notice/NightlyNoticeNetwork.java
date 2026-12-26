package cn.kycraft.kuayue.notice;

import net.minecraft.server.level.ServerPlayer;

import cn.kycraft.lattice.compat.network.PacketDistributor;
import cn.kycraft.lattice.compat.network.RegisterPayloadHandlersEvent;

import java.util.function.Consumer;

/** Registers and sends the nightly status payload. */
public final class NightlyNoticeNetwork {
    public static final String PROTOCOL_VERSION = "1";
    private static volatile Consumer<Boolean> clientStatusHandler = ignored -> {};

    private NightlyNoticeNetwork() {
    }

    /** Client-only hook; the payload handler never invokes it on a dedicated server. */
    public static void setClientStatusHandler(Consumer<Boolean> handler) {
        clientStatusHandler = handler == null ? ignored -> {} : handler;
    }

    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        // Optional so nightly clients can still join servers that predate this payload,
        // and older clients can still join servers that send it.
        event.registrar(PROTOCOL_VERSION)
                .optional()
                .playToClient(
                        NightlyStatusPayload.TYPE,
                        NightlyStatusPayload.STREAM_CODEC,
                        (payload, context) -> clientStatusHandler.accept(payload.serverNightly())
                );
    }

    public static void sendStatus(ServerPlayer player, boolean serverIsNightly) {
        if (!cn.kycraft.lattice.compat.network.NetworkRegistry.hasChannel(player.connection, NightlyStatusPayload.TYPE.id())) return;
        PacketDistributor.sendToPlayer(player, new NightlyStatusPayload(serverIsNightly));
    }
}
