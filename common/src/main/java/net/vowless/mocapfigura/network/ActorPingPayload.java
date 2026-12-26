package net.vowless.mocapfigura.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.vowless.mocapfigura.MocapFigura;

import java.util.UUID;

/** Server to client: recorded ping for the avatar of an actor. */
public record ActorPingPayload(UUID actor, int id, byte[] data) implements CustomPacketPayload
{
	public static final Type<ActorPingPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(MocapFigura.MOD_ID, "actor_ping"));
	public static final StreamCodec<ByteBuf, ActorPingPayload> CODEC = StreamCodec.composite(
			UUIDUtil.STREAM_CODEC, ActorPingPayload::actor,
			ByteBufCodecs.INT, ActorPingPayload::id,
			ByteBufCodecs.byteArray(PingPayload.MAX_LENGTH), ActorPingPayload::data,
			ActorPingPayload::new);

	@Override public Type<ActorPingPayload> type() { return TYPE; }
}
