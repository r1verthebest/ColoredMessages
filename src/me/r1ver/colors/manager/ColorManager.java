package me.r1ver.colors.manager;

import org.bukkit.ChatColor;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class ColorManager {

    private final Map<UUID, ChatColor> playerColors = new HashMap<>();
    private final Map<UUID, Long> cooldowns = new HashMap<>();

    private static final long COOLDOWN_MS = TimeUnit.SECONDS.toMillis(10);

    public void setColor(UUID uuid, ChatColor color) {
        playerColors.put(uuid, color);
    }

    public void removeColor(UUID uuid) {
        playerColors.remove(uuid);
        cooldowns.remove(uuid); 
    }

    public ChatColor getColor(UUID uuid) {
        return playerColors.getOrDefault(uuid, ChatColor.WHITE);
    }

    public void clearCache() {
        playerColors.clear();
        cooldowns.clear();
    }

    public int getRemainingCooldown(UUID uuid) {
        Long lastTime = cooldowns.get(uuid);
        if (lastTime == null) return 0;

        long elapsed = System.currentTimeMillis() - lastTime;
        long remaining = COOLDOWN_MS - elapsed;

        if (remaining <= 0) {
            cooldowns.remove(uuid);
            return 0;
        }

        return (int) TimeUnit.MILLISECONDS.toSeconds(remaining) + 1;
    }

    public void setCooldown(UUID uuid) {
        cooldowns.put(uuid, System.currentTimeMillis());
    }

    public boolean hasCooldown(UUID uuid) {
        return getRemainingCooldown(uuid) > 0;
    }
}