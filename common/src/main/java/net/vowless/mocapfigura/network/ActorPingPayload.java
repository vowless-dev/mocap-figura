package net.vowless.mocapfigura.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.vowless.mocapfigura.MocapFigura;

import java.util.UUID;

/** Server to client: recorded ping for the avatar of an actor. */
public record ActorPingPayload(UUID actor, int pingId, byte[] data) implements CustomPacketPayload
{
	public static final ResourceLocation ID = new ResourceLocation(MocapFigura.MOD_ID, "actor_ping");

	public ActorPingPayload(FriendlyByteBuf buf)
	{
		this(buf.readUUID(), buf.readInt(), buf.readByteArray(PingPayload.MAX_LENGTH));
	}

	@Override public void write(FriendlyByteBuf buf)
	{
		buf.writeUUID(actor);
		buf.writeInt(pingId);
		buf.writeByteArray(data);
	}

	@Override public ResourceLocation id() { return ID; }
}
