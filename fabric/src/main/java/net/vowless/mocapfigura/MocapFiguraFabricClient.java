package net.vowless.mocapfigura;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.vowless.mocapfigura.client.ActorAvatars;
import net.vowless.mocapfigura.network.ActorAvatarPayload;
import net.vowless.mocapfigura.network.ActorPingPayload;
import net.vowless.mocapfigura.network.PingPayload;

public class MocapFiguraFabricClient implements ClientModInitializer
{
	@Override public void onInitializeClient()
	{
		if (!FabricLoader.getInstance().isModLoaded("figura")) { return; }

		ClientPlayNetworking.registerGlobalReceiver(ActorAvatarPayload.TYPE, (payload, ctx) -> ActorAvatars.onAvatar(payload));
		ClientPlayNetworking.registerGlobalReceiver(ActorPingPayload.TYPE, (payload, ctx) -> ActorAvatars.onPing(payload));
		ClientTickEvents.END_CLIENT_TICK.register(ActorAvatars::tick);
		ActorAvatars.init((payload) ->
		{
			if (ClientPlayNetworking.canSend(PingPayload.TYPE)) { ClientPlayNetworking.send(payload); }
		});
	}
}
