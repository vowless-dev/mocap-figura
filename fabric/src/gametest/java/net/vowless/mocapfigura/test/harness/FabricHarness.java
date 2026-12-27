package net.vowless.mocapfigura.test.harness;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;

/** Has its own entrypoint, because the test is shared with other loaders and doesn't use the official test API. */
public class FabricHarness implements ClientModInitializer
{
	@Override public void onInitializeClient()
	{
		if (System.getenv("MOCAP_TEST") == null) { return; }
		ClientTickEvents.END_CLIENT_TICK.register((minecraft) -> HarnessRunner.onTick(minecraft,
				() -> FabricLoader.getInstance().getEntrypoints("mocap-figura-test", FabricClientGameTest.class)));
	}
}
