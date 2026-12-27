package net.vowless.mocapfigura;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.EntityTrackingEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.S2CPlayChannelEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.vowless.mocapfigura.network.ActorAvatarPayload;
import net.vowless.mocapfigura.network.ActorPingPayload;
import net.vowless.mocapfigura.network.PingPayload;

public class MocapFiguraFabric implements ModInitializer
{
	@Override public void onInitialize()
	{
		PayloadTypeRegistry.playS2C().register(ActorAvatarPayload.TYPE, ActorAvatarPayload.CODEC);
		PayloadTypeRegistry.playS2C().register(ActorPingPayload.TYPE, ActorPingPayload.CODEC);
		PayloadTypeRegistry.playC2S().register(PingPayload.TYPE, PingPayload.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(PingPayload.TYPE, (payload, ctx) -> MocapFigura.onPing(ctx.player(), payload));
		EntityTrackingEvents.START_TRACKING.register((entity, player) -> MocapFigura.onStartTracking(player, entity));
		S2CPlayChannelEvents.REGISTER.register((handler, sender, server, channels) ->
		{
			if (channels.contains(ActorAvatarPayload.TYPE.id())) { server.execute(() -> MocapFigura.onClientReady(handler.player)); }
		});
		MocapFigura.init((player, payload) ->
		{
			if (ServerPlayNetworking.canSend(player, payload.type())) { ServerPlayNetworking.send(player, payload); }
		});
	}
}
