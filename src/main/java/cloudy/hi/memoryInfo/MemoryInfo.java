package cloudy.hi.memoryInfo;

import cloudy.hi.memoryInfo.command.MemInfoCmd;
import cloudy.hi.memoryInfo.utils.MemInfoManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public final class MemoryInfo extends JavaPlugin {
    public static MemInfoManager memoryInfo;

    @Override
    public void onEnable() {
        memoryInfo = new MemInfoManager();

        new BukkitRunnable() {
            @Override
            public void run() {
                memoryInfo.updateMemoryUsage();
            }
        }.runTaskTimer(this, 0L, 20L * 5);


        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, commands -> {
            commands.registrar().register(MemInfoCmd.build());
        });
    }

    @Override
    public void onDisable() {
        memoryInfo = null;
    }
}
