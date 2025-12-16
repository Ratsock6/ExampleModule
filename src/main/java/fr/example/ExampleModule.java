package fr.example;

import fr.example.listener.MustListener;
import fr.example.scenario.ExampleScenario;
import fr.ratsock.uhc.manager.uhcManager.ModeUHC;
import fr.ratsock.uhc.scenario.Scenario;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

public class ExampleModule extends JavaPlugin {


	private static ExampleModule instance;
	private boolean isExampleMode = false;

	@Override
	public void onEnable() {
		// Ajouter un MDJ
		new ModeUHC("ExampleMode", Color.AQUA.toString(), Material.CARROT_ITEM, 0, false, false, true);
		Bukkit.getPluginManager().registerEvents(new MustListener(), this); // Listener obligatoire pour gérer les événements avant le MDJ commence
		instance = this;



		// Il y a aussi toute une partie pour ajouter un scenario mais tout les autres class ne sont pas pas à faire
		new Scenario("ExampleScenario", new String[]{"Example description"}, Material.CARROT_ITEM, 0, new ExampleScenario(), false, false);
	}

	public static ExampleModule getInstance() {
		return instance;
	}

	public boolean isExampleMode() {
		return isExampleMode;
	}

	public void setExampleMode(boolean exampleMode) {
		isExampleMode = exampleMode;
	}
}