package net.vowless.mocapfigura;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlerEvent;
import net.neoforged.neoforge.network.registration.IPayloadRegistrar;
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
			if (player.connection.isConnected(payload.id())) { PacketDistributor.PLAYER.with(player).send(payload); }
		});
	}

	private static void registerPayloads(RegisterPayloadHandlerEvent event)
	{
		IPayloadRegistrar registrar = event.registrar(MocapFigura.MOD_ID).versioned("1").optional(); // allows joining without this mod
		registrar.play(PingPayload.ID, PingPayload::new, (handler) -> handler.server((payload, ctx) ->
				ctx.workHandler().execute(() -> ctx.player().ifPresent((player) -> MocapFigura.onPing((ServerPlayer)player, payload)))));

		// clients without Figura don't receive anything
		if (FMLEnvironment.dist.isClient() && !ModList.get().isLoaded("figura")) { return; }
		registrar.play(ActorAvatarPayload.ID, ActorAvatarPayload::new, (handler) -> handler.client((payload, ctx) ->
				ctx.workHandler().execute(() -> MocapFiguraNeoForgeClient.onAvatar(payload))));
		registrar.play(ActorPingPayload.ID, ActorPingPayload::new, (handler) -> handler.client((payload, ctx) ->
				ctx.workHandler().execute(() -> MocapFiguraNeoForgeClient.onPing(payload))));
	}
}
