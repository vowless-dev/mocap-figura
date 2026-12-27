package net.vowless.mocapfigura;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;
import net.vowless.mocapfigura.network.ActorAvatarPayload;
import net.vowless.mocapfigura.network.ActorPingPayload;
import net.vowless.mocapfigura.network.PingPayload;

@Mod(MocapFigura.MOD_ID)
public class MocapFiguraForge
{
	static final SimpleChannel CHANNEL = ChannelBuilder.named(ResourceLocation.fromNamespaceAndPath(MocapFigura.MOD_ID, "forge"))
			.networkProtocolVersion(1).optional().simpleChannel(); // allows joining without this mod

	public MocapFiguraForge()
	{
		boolean hasFigura = FMLEnvironment.dist.isClient() && ModList.get().isLoaded("figura");
		CHANNEL.messageBuilder(PingPayload.class, 0)
				.encoder((payload, buf) -> PingPayload.CODEC.encode(buf, payload)).decoder(PingPayload.CODEC::decode)
				.consumerMainThread((payload, ctx) ->
				{
					if (ctx.getSender() != null) { MocapFigura.onPing(ctx.getSender(), payload); }
				}).add();
		CHANNEL.messageBuilder(ActorAvatarPayload.class, 1)
				.encoder((payload, buf) -> ActorAvatarPayload.CODEC.encode(buf, payload)).decoder(ActorAvatarPayload.CODEC::decode)
				.consumerMainThread((payload, ctx) ->
				{
					if (hasFigura) { MocapFiguraForgeClient.onAvatar(payload); }
				}).add();
		CHANNEL.messageBuilder(ActorPingPayload.class, 2)
				.encoder((payload, buf) -> ActorPingPayload.CODEC.encode(buf, payload)).decoder(ActorPingPayload.CODEC::decode)
				.consumerMainThread((payload, ctx) ->
				{
					if (hasFigura) { MocapFiguraForgeClient.onPing(payload); }
				}).add();

		MinecraftForge.EVENT_BUS.addListener((PlayerEvent.StartTracking event) ->
		{
			if (event.getEntity() instanceof ServerPlayer player) { MocapFigura.onStartTracking(player, event.getTarget()); }
		});
		if (hasFigura) { MocapFiguraForgeClient.init(); }
		MocapFigura.init((player, payload) ->
		{
			if (CHANNEL.isRemotePresent(player.connection.getConnection())) { CHANNEL.send(payload, PacketDistributor.PLAYER.with(player)); }
		});
	}
}
