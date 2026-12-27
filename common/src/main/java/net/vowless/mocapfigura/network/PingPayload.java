package net.vowless.mocapfigura.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.vowless.mocapfigura.MocapFigura;

/** Client to server: the avatar of the player sent a ping. */
public record PingPayload(int pingId, byte[] data) implements CustomPacketPayload
{
	public static final int MAX_LENGTH = 16384; // a lot more than the backend of Figura allows, but packets have a limit
	public static final ResourceLocation ID = new ResourceLocation(MocapFigura.MOD_ID, "ping");

	public PingPayload(FriendlyByteBuf buf)
	{
		this(buf.readInt(), buf.readByteArray(MAX_LENGTH));
	}

	@Override public void write(FriendlyByteBuf buf)
	{
		buf.writeInt(pingId);
		buf.writeByteArray(data);
	}

	@Override public ResourceLocation id() { return ID; }
}
