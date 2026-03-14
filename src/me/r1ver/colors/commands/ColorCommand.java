package me.r1ver.colors.commands;

import me.r1ver.colors.manager.ColorManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class ColorCommand implements CommandExecutor {

	private final ColorManager colorManager;

	public ColorCommand(ColorManager colorManager) {
		this.colorManager = colorManager;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (!(sender instanceof Player)) {
			sender.sendMessage("§cApenas jogadores podem usar este comando.");
			return true;
		}

		Player p = (Player) sender;
		UUID uuid = p.getUniqueId();

		if (args.length == 0) {
			enviarAjuda(p);
			return true;
		}

		String action = args[0].toUpperCase();
		if (action.equals("REMOVER")) {
			colorManager.removeColor(uuid);
			p.sendMessage("§aSua cor de chat foi resetada para o padrão.");
			return true;
		}

		int timeLeft = colorManager.getRemainingCooldown(uuid);
		if (timeLeft > 0 && !p.hasPermission("colors.bypass")) {
			p.sendMessage("§cAguarde " + timeLeft + "s para trocar de cor novamente.");
			return true;
		}
		try {
			ChatColor selecionada = ChatColor.valueOf(action);

			if (!selecionada.isColor()) {
				p.sendMessage("§cUse apenas cores, formatações (como Negrito) não são permitidas.");
				return true;
			}

			if (!p.hasPermission("colors." + selecionada.name().toLowerCase())) {
				p.sendMessage("§cVocê não tem permissão para a cor §f" + selecionada.name() + "§c.");
				return true;
			}

			colorManager.setColor(uuid, selecionada);
			colorManager.setCooldown(uuid); // IMPORTANTE: Ativa o cooldown aqui!

			p.sendMessage("§aSucesso! Agora você está falando em " + selecionada + selecionada.name() + "§a.");

		} catch (IllegalArgumentException e) {
			p.sendMessage("§cA cor §f" + args[0] + "§c não existe.");
			enviarAjuda(p);
		}

		return true;
	}

	private void enviarAjuda(Player p) {
		p.sendMessage("");
		p.sendMessage(" §b§lSISTEMA DE CORES");
		p.sendMessage(" §f/cor <nome> §7- Escolher uma cor.");
		p.sendMessage(" §f/cor remover §7- Resetar sua cor.");
		p.sendMessage(" §7Opções: §cRED§7, §aGREEN§7, §9BLUE§7, §eYELLOW§7, §6GOLD§7...");
		p.sendMessage("");
	}
}