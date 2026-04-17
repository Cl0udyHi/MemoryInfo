package cloudy.hi.memoryInfo.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import static cloudy.hi.memoryInfo.MemoryInfo.memoryInfo;

public class MemInfoCmd {
    public static LiteralCommandNode<CommandSourceStack> build() {
        final String permission = "meminfo.toggle";

        return Commands.literal("meminfo")
                .requires(sender -> sender.getSender().hasPermission(permission))
                .executes(ctx -> {
                    CommandSender sender = ctx.getSource().getSender();
                    Entity executor = ctx.getSource().getExecutor();

                    if (!(executor instanceof Player player)) {
                        sender.sendPlainMessage("This command can only be ran by a player");
                        return Command.SINGLE_SUCCESS;
                    }

                    if (memoryInfo.players.contains(player.getUniqueId())) {
                        memoryInfo.removePlayer(player);
                        player.sendMessage(MiniMessage.miniMessage().deserialize("<yellow>memory usage: <red><b>OFF</b>"));
                    } else {
                        memoryInfo.addPlayer(player);
                        player.sendMessage(MiniMessage.miniMessage().deserialize("<yellow>memory usage: <green><b>ON</b>"));
                    }

                    return Command.SINGLE_SUCCESS;
                })
                .build();

    }
}
