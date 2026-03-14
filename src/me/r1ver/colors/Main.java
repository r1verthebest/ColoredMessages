package me.r1ver.colors;

import org.bukkit.plugin.java.JavaPlugin;

import me.r1ver.colors.commands.ColorCommand;
import me.r1ver.colors.listeners.ChatListener;
import me.r1ver.colors.manager.ColorManager;

public class Main extends JavaPlugin {

	private ColorManager colorManager;

	@Override
	public void onEnable() {
		this.colorManager = new ColorManager();

		getCommand("cor").setExecutor(new ColorCommand(colorManager));
		getServer().getPluginManager().registerEvents(new ChatListener(colorManager), this);

		getLogger().info("Sistema de Cores Ativado!");
	}

	@Override
	public void onDisable() {
		colorManager.clearCache();
	}

}
