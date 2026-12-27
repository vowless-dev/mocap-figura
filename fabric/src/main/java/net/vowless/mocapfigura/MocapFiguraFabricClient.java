package net.vowless.mocapfigura;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.FriendlyByteBuf;
import net.vowless.mocapfigura.client.ActorAvatars;
import net.vowless.mocapfigura.network.ActorAvatarPayload;
import net.vowless.mocapfigura.network.ActorPingPayload;
import net.vowless.mocapfigura.network.PingPayload;

public class MocapFiguraFabricClient implements ClientModInitializer
{
	@Override public void onInitializeClient()
	{
		if (!FabricLoader.getInstance().isModLoaded("figura")) { return; }

		ClientPlayNetworking.registerGlobalReceiver(ActorAvatarPayload.ID, (minecraft, handler, buf, sender) ->
		{
			ActorAvatarPayload payload = new ActorAvatarPayload(buf);
			minecraft.execute(() -> ActorAvatars.onAvatar(payload));
		});
		ClientPlayNetworking.registerGlobalReceiver(ActorPingPayload.ID, (minecraft, handler, buf, sender) ->
		{
			ActorPingPayload payload = new ActorPingPayload(buf);
			minecraft.execute(() -> ActorAvatars.onPing(payload));
		});
		ClientTickEvents.END_CLIENT_TICK.register(ActorAvatars::tick);
		ActorAvatars.init((payload) ->
		{
			if (!ClientPlayNetworking.canSend(PingPayload.ID)) { return; }
			FriendlyByteBuf buf = PacketByteBufs.create();
			payload.write(buf);
			ClientPlayNetworking.send(PingPayload.ID, buf);
		});
	}
}
