package net.vowless.mocapfigura.test.neoforge;

import net.minecraft.client.Minecraft;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.TickEvent;
import net.vowless.mocapfigura.test.FiguraTest;
import net.vowless.mocapfigura.test.harness.HarnessRunner;

import java.util.List;

@Mod("mocap_figura_test")
public class NeoForgeTestMod
{
	public NeoForgeTestMod()
	{
		NeoForge.EVENT_BUS.addListener((TickEvent.ClientTickEvent event) ->
		{
			if (event.phase == TickEvent.Phase.END) { HarnessRunner.onTick(Minecraft.getInstance(), () -> List.of(new FiguraTest())); }
		});
	}
}
