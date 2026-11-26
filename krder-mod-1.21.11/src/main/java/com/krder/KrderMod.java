package com.krder;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KrderMod implements ModInitializer {
	public static final String MOD_ID = "krder";

	// Logger dùng để ghi ra console/log của Minecraft.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// Chạy khi Minecraft bắt đầu nạp mod (cả client lẫn server, nếu có).
		LOGGER.info("[krder] Mod krder da khoi dong.");
	}
}
