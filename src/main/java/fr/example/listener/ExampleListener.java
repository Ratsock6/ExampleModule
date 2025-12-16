package fr.example.listener;

import fr.ratsock.uhc.event.TimerEvent;
import fr.ratsock.uhc.event.UHCDeathEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class ExampleListener implements Listener {


	@EventHandler
	public void onTimer(TimerEvent event ) {
		// Event toute les secondes pendant la partie
	}

	@EventHandler
	public void onDeath(UHCDeathEvent event) {
		// Event quand le joueur meurt si la variable disableDeath dans UHCManager est false
	}


}
