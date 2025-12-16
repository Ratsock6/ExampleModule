package fr.example.scenario;

import fr.ratsock.uhc.UHC;
import fr.ratsock.uhc.scenario.ScenarioManager;

public class ExampleScenario extends ScenarioManager {

	public static String name = "Example Scenario";

	@Override
	public void configure() {
		// Configuration du scénario
		scenario = UHC.getInstance().getUhcManager().getScenarioByName(name);
	}

	@Override
	public void onStart() {
		// Actions à effectuer au début du scénario
	}

	@Override
	public void onEnable() {
		// Actions à effectuer lors de l'activation du scénario
	}

	@Override
	public void onDisable() {
		// Actions à effectuer lors de la désactivation du scénario
	}
}
