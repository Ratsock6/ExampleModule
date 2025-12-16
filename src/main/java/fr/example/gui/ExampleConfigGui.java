package fr.example.gui;

import fr.minuskube.inv.ClickableItem;
import fr.minuskube.inv.SmartInventory;
import fr.minuskube.inv.content.*;
import fr.ratsock.uhc.UHC;
import fr.ratsock.uhc.gui.config.MainConfigGUI;
import fr.ratsock.uhc.utils.format.CommonString;
import fr.ratsock.uhc.utils.item.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class ExampleConfigGui implements InventoryProvider {

	public static final SmartInventory INVENTORY = SmartInventory.builder()
			.id("ExampleGui")
			.manager(UHC.getInstance().getInvManager())
			.provider(new ExampleConfigGui())
			.size(4, 9)
			.title("§8Example Name")
			.build();

	@Override
	public void init(Player player, InventoryContents contents) {
		List<SlotPos> glass = Arrays.asList(SlotPos.of(0,0), SlotPos.of(0,1), SlotPos.of(0, 7),
				SlotPos.of(0, 8), SlotPos.of(1, 0), SlotPos.of(1, 8),
				SlotPos.of(2, 0), SlotPos.of(2, 8), SlotPos.of(3, 0),
				SlotPos.of(3, 1), SlotPos.of(3, 7), SlotPos.of(3, 8));

		for(SlotPos slotPos : glass)
			contents.set(slotPos, ClickableItem.empty(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, (short) 1)
					.setName("§cExample GUI")
					.toItemStack()));

		contents.set(3, 4, ClickableItem.of(new ItemBuilder(Material.BARRIER).setName("§c§lRetour").toItemStack(),
				e -> MainConfigGUI.INVENTORY.open(player)));

		Pagination pagination = contents.pagination();
		ClickableItem[] items = new ClickableItem[7];

		int i = 0;

		items[i++] = ClickableItem.of(new ItemBuilder(Material.SKULL_ITEM)
						.setName("§f§l│ §bExample Item")
						.addLore("")
						.addLore("  §e§lInformations")
						.addLore("")
						.addLore("    §8§l» §fExample Item")
						.addLore("")
						.addLore(CommonString.CLICK_HERE_TO_ACCESS.getMessage())
						.toItemStack(),
				e -> {
					// Code ici
					INVENTORY.open(player);
				});




		items[i++] = ClickableItem.of(new ItemBuilder(Material.CLAY).setName("§f§l│ §bExample Item")
						.addLore("")
						.addLore("§e§lInformation")
						.addLore("")
						.addLore("    §8§l» §fExample Item")
						.addLore("")
						.addLore(CommonString.CLICK_HERE_TO_ACCESS.getMessage())
						.toItemStack(),
				e -> {
					//Code ici
				});


		pagination.setItems(items);
		pagination.setItemsPerPage(7);

		pagination.addToIterator(contents.newIterator(SlotIterator.Type.HORIZONTAL, 1, 1));

		if(pagination.getPage() - 1 >= 0)
			contents.set(2, 2, ClickableItem.of(new ItemBuilder(Material.ARROW).setName("§a§lPage " + (pagination.getPage() - 1)).toItemStack(),
					e -> INVENTORY.open(player, pagination.previous().getPage())));
		contents.set(2, 6, ClickableItem.of(new ItemBuilder(Material.ARROW).setName("§a§lPage " + (pagination.getPage() + 1)).toItemStack(),
				e -> INVENTORY.open(player, pagination.next().getPage())));


	}

	@Override
	public void update(Player player, InventoryContents inventoryContents) {

	}
}
