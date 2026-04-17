package cloudy.hi.memoryInfo.utils;

import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class MemInfoManager {
    public final List<UUID> players = new ArrayList<>();

    private final BossBar bossBar = BossBar.bossBar(
            Component.text("Memory"),
            0f,
            BossBar.Color.BLUE,
            BossBar.Overlay.PROGRESS
    );

    public void addPlayer(Player player) {
        player.showBossBar(bossBar);
        players.add(player.getUniqueId());
    }

    public void removePlayer(Player player) {
        player.hideBossBar(bossBar);
        players.remove(player.getUniqueId());
    }

    public void updateMemoryUsage() {
        Runtime rt = Runtime.getRuntime();

        long used = rt.totalMemory() - rt.freeMemory();
        long max = rt.maxMemory();

        float percent = (used * 100f) / max;
        float progress = Math.clamp(percent / 100f, 0f, 1f);

        bossBar.name(Component.text(
                String.format("Memory: %.2fMB / %.2fMB",
                        used / 1024.0 / 1024.0,
                        max / 1024.0 / 1024.0)
        ));

        bossBar.progress(progress);

        for (UUID uuid : players) {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                player.showBossBar(bossBar);
            }
        }
    }
}