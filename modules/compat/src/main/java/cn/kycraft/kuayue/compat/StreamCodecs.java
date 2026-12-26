package cn.kycraft.kuayue.compat;

import cn.kycraft.lattice.compat.network.StreamCodec;
import com.simibubi.create.content.trains.track.BezierTrackPointLocation;
import net.minecraft.network.FriendlyByteBuf;

/** Shared stream codecs for 1.21-only constants that Create 6.0.8 for 1.20.1 does not expose. */
public final class StreamCodecs {
    private StreamCodecs() {}

    public static final StreamCodec<FriendlyByteBuf, BezierTrackPointLocation> BEZIER_TRACK_POINT =
            StreamCodec.of(
                    (buf, location) -> {
                        buf.writeBlockPos(location.curveTarget());
                        buf.writeVarInt(location.segment());
                    },
                    buf -> new BezierTrackPointLocation(buf.readBlockPos(), buf.readVarInt()));
}
