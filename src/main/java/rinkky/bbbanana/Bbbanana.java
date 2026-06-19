package rinkky.bbbanana;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Bbbanana implements ModInitializer {
	public static final String MOD_ID = "bbbanana";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	@Override
	public void onInitialize() {
		BananaItem.initialize();
		CompostingChanceRegistry.INSTANCE.add(BananaItem.BANANA, 1f);

		LOGGER.info("Banana items initialized");
	}
}