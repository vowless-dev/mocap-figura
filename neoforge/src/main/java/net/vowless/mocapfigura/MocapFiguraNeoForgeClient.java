package net.vowless.mocapfigura;

import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.TickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.vowless.mocapfigura.client.ActorAvatars;
import net.vowless.mocapfigura.network.ActorAvatarPayload;
import net.vowless.mocapfigura.network.ActorPingPayload;
import net.vowless.mocapfigura.network.PingPayload;

/** Separate class, because servers can't load classes of the client. */
class MocapFiguraNeoForgeClient
{
	static void init()
	{
		NeoForge.EVENT_BUS.addListener((TickEvent.ClientTickEvent event) ->
		{
			if (event.phase == TickEvent.Phase.END) { ActorAvatars.tick(Minecraft.getInstance()); }
		});
		ActorAvatars.init((payload) ->
		{
			if (Minecraft.getInstance().getConnection().isConnected(PingPayload.ID)) { PacketDistributor.SERVER.noArg().send(payload); }
		});
	}

	static void onAvatar(ActorAvatarPayload payload)
	{
		ActorAvatars.onAvatar(payload);
	}

	static void onPing(ActorPingPayload payload)
	{
		ActorAvatars.onPing(payload);
	}
}
