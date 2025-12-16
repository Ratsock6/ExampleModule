package fr.example.listener;

import fr.example.ExampleModule;
import fr.example.gui.ExampleConfigGui;
import fr.ratsock.uhc.event.ChangeModeEvent;
import fr.ratsock.uhc.event.MDJGui;
import fr.ratsock.uhc.event.StartEvent;
import fr.ratsock.uhc.manager.uhcManager.ModeUHC;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class MustListener implements Listener {


	@EventHandler
	public void onChangeMode(ChangeModeEvent event){
		ExampleModule.getInstance().setExampleMode(event.getModeUHC().equals(ModeUHC.getModeByName("ExampleMode")));
	}

	@EventHandler
	public void onAccessGUI(MDJGui event) {
		if (ExampleModule.getInstance().isExampleMode())
			ExampleConfigGui.INVENTORY.open(event.getPlayer());
	}

	@EventHandler
	public void onStart(StartEvent event) {
		if (ExampleModule.getInstance().isExampleMode())
			Bukkit.getPluginManager().registerEvents(new ExampleListener(), ExampleModule.getInstance());
	}

}
