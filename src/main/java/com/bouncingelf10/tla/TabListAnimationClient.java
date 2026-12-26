package com.bouncingelf10.tla;

import com.bouncingelf10.tla.config.TlaConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TabListAnimationClient implements ClientModInitializer {
	public static final String MOD_ID = "tab-list-animation";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		TlaConfig.load();
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> TabAnimator.HUD.reset());
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
