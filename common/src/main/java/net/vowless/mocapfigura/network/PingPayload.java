package net.vowless.mocapfigura.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.vowless.mocapfigura.MocapFigura;

/** Client to server: the avatar of the player sent a ping. */
public record PingPayload(int id, byte[] data) implements CustomPacketPayload
{
	public static final int MAX_LENGTH = 16384; // a lot more than the backend of Figura allows, but packets have a limit
	public static final Type<PingPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(MocapFigura.MOD_ID, "ping"));
	public static final StreamCodec<ByteBuf, PingPayload> CODEC = StreamCodec.composite(
			ByteBufCodecs.INT, PingPayload::id,
			ByteBufCodecs.byteArray(MAX_LENGTH), PingPayload::data,
			PingPayload::new);

	@Override public Type<PingPayload> type() { return TYPE; }
}
