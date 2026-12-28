package me.abradee.joinLeavePlus.Commands.SubCommands;

import me.abradee.joinLeavePlus.Commands.SubCommand;
import me.abradee.joinLeavePlus.JoinLeavePlus;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

public class ResetKnownPlayerCommand implements SubCommand {

    private static final String PERMISSION = "joinleaveplus.resetknownplayer";
    private final JoinLeavePlus plugin;

    public ResetKnownPlayerCommand(JoinLeavePlus plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "resetknownplayer";
    }

    @Override
    public String getDescription() {
        return "Makes a player count as new on their next join.";
    }

    @Override
    public String getSyntax() {
        return "/jlp resetknownplayer <player>";
    }

    @Override
    public String getPermission() {
        return PERMISSION;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if (!sender.hasPermission(getPermission())) {
            sender.sendMessage(Component.text("You do not have permission to reset a player's known status.", NamedTextColor.RED));
            return;
        }

        if (args.length == 0 || args[args.length - 1].equalsIgnoreCase(getName())) {
            sender.sendMessage(Component.text("Usage: " + getSyntax(), NamedTextColor.RED));
            return;
        }

        String name = args[args.length - 1];
        OfflinePlayer target = Bukkit.getOfflinePlayerIfCached(name);

        if (target == null) {
            sender.sendMessage(Component.text("No player found named " + name + ".", NamedTextColor.RED));
            return;
        }

        if (plugin.getKnownPlayersManager().remove(target.getUniqueId())) {
            sender.sendMessage(Component.text(name + " will count as new on their next join.", NamedTextColor.GREEN));
        } else {
            sender.sendMessage(Component.text(name + " is already counted as new.", NamedTextColor.YELLOW));
        }
    }
}