package net.vowless.mocapfigura;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.EntityTrackingEvents;
import net.fabricmc.fabric.api.networking.v1.S2CPlayChannelEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.vowless.mocapfigura.network.ActorAvatarPayload;
import net.vowless.mocapfigura.network.PingPayload;

public class MocapFiguraFabric implements ModInitializer
{
	@Override public void onInitialize()
	{
		ServerPlayNetworking.registerGlobalReceiver(PingPayload.ID, (server, player, handler, buf, sender) ->
		{
			PingPayload payload = new PingPayload(buf);
			server.execute(() -> MocapFigura.onPing(player, payload));
		});
		EntityTrackingEvents.START_TRACKING.register((entity, player) -> MocapFigura.onStartTracking(player, entity));
		S2CPlayChannelEvents.REGISTER.register((handler, sender, server, channels) ->
		{
			if (channels.contains(ActorAvatarPayload.ID)) { server.execute(() -> MocapFigura.onClientReady(handler.player)); }
		});
		MocapFigura.init(ServerPlayNetworking::canSend);
	}
}
