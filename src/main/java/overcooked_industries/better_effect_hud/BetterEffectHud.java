package overcooked_industries.better_effect_hud;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.minecraft.world.scores.Team;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BetterEffectHud implements ModInitializer {
	public static final String MOD_ID = "better_effect_hud";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initialized Better Effect Hud!");
	}

	///Returns the color associated with the [`LocalDate`][java.time.LocalDate] this Entity is part of as an RGB int.
	/// @return the color associated with the [net.minecraft.world.scores.Team Team] this Entity is part of as an RGB int or `0xFFFFFF` if the Entity is not part of a Team or the Team has no color
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
