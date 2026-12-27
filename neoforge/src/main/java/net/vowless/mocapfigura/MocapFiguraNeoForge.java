package net.vowless.mocapfigura;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.vowless.mocapfigura.network.ActorAvatarPayload;
import net.vowless.mocapfigura.network.ActorPingPayload;
import net.vowless.mocapfigura.network.PingPayload;

@Mod(MocapFigura.MOD_ID)
public class MocapFiguraNeoForge
{
	public MocapFiguraNeoForge(IEventBus modBus)
	{
		modBus.addListener(MocapFiguraNeoForge::registerPayloads);
		NeoForge.EVENT_BUS.addListener((PlayerEvent.StartTracking event) ->
		{
			if (event.getEntity() instanceof ServerPlayer player) { MocapFigura.onStartTracking(player, event.getTarget()); }
		});
		if (FMLEnvironment.dist.isClient() && ModList.get().isLoaded("figura")) { MocapFiguraNeoForgeClient.init(); }
		MocapFigura.init((player, payload) ->
		{
			if (player.connection.hasChannel(payload.type())) { PacketDistributor.sendToPlayer(player, payload); }
		});
	}

	private static void registerPayloads(RegisterPayloadHandlersEvent event)
	{
		PayloadRegistrar registrar = event.registrar("1").optional(); // allows joining without this mod
		registrar.playToServer(PingPayload.TYPE, PingPayload.CODEC, (payload, ctx) -> MocapFigura.onPing((ServerPlayer)ctx.player(), payload));

		// clients without Figura don't receive anything
		if (FMLEnvironment.dist.isClient() && !ModList.get().isLoaded("figura")) { return; }
		registrar.playToClient(ActorAvatarPayload.TYPE, ActorAvatarPayload.CODEC, (payload, ctx) -> MocapFiguraNeoForgeClient.onAvatar(payload));
		registrar.playToClient(ActorPingPayload.TYPE, ActorPingPayload.CODEC, (payload, ctx) -> MocapFiguraNeoForgeClient.onPing(payload));
	}
}
