package net.vowless.mocapfigura.test.neoforge;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.vowless.mocapfigura.test.FiguraTest;
import net.vowless.mocapfigura.test.harness.HarnessRunner;

import java.util.List;

@Mod(value = "mocap_figura_test", dist = Dist.CLIENT)
public class NeoForgeTestMod
{
	public NeoForgeTestMod()
	{
		NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> HarnessRunner.onTick(Minecraft.getInstance(), () -> List.of(new FiguraTest())));
	}
}
