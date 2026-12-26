package net.vowless.mocapfigura.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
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
	public static final Type<ActorAvatarPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(MocapFigura.MOD_ID, "actor_avatar"));
	public static final StreamCodec<ByteBuf, ActorAvatarPayload> CODEC = StreamCodec.composite(
			UUIDUtil.STREAM_CODEC, ActorAvatarPayload::actor,
			ByteBufCodecs.optional(UUIDUtil.STREAM_CODEC), ActorAvatarPayload::player,
			ByteBufCodecs.BOOL, ActorAvatarPayload::reset,
			ActorAvatarPayload::new);

	@Override public Type<ActorAvatarPayload> type() { return TYPE; }
}
