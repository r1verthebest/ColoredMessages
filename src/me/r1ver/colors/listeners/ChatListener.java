package me.r1ver.colors.listeners;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import me.r1ver.colors.manager.ColorManager;

public class ChatListener implements Listener {

	private final ColorManager colorManager;

	public ChatListener(ColorManager colorManager) {
		this.colorManager = colorManager;
	}

	@EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
	public void onChat(AsyncPlayerChatEvent event) {
		Player p = event.getPlayer();
		ChatColor color = colorManager.getColor(p.getUniqueId());

		if (color == ChatColor.WHITE)
			return;
		event.setMessage(color + event.getMessage());
	}

}
