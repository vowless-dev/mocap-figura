package net.vowless.mocapfigura.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.vowless.mocapfigura.MocapFigura;

import java.util.Optional;
import java.util.UUID;

/**
 * Server to client: whose avatar an actor wears, empty if it shouldn't have one.
 * @param reset loads the avatar again if the actor already has it
 */
public record ActorAvatarPayload(UUID actor, Optional<UUID> player, boolean reset) implements CustomPacketPayload
{
	public static final ResourceLocation ID = new ResourceLocation(MocapFigura.MOD_ID, "actor_avatar");

	public ActorAvatarPayload(FriendlyByteBuf buf)
	{
		this(buf.readUUID(), buf.readOptional(FriendlyByteBuf::readUUID), buf.readBoolean());
	}

	@Override public void write(FriendlyByteBuf buf)
	{
		buf.writeUUID(actor);
		buf.writeOptional(player, FriendlyByteBuf::writeUUID);
		buf.writeBoolean(reset);
	}

	@Override public ResourceLocation id() { return ID; }
}
