/*
    (c) 2026 JoinLeavePlus under the GPLv3 License
    (c) 2026 Abradee
    Check LICENSE for more license information.
    Check CONTRIBUTING.md for contributing information.
    =========================================================
    includes other code from clickism's ModrinthUpdateChecker
    check LICENSE or check on GitHub
*/

package me.abradee.joinLeavePlus.Listeners.Join;

import me.abradee.joinLeavePlus.JoinLeavePlus;
import me.abradee.joinLeavePlus.Hooks.PAPIHook;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class JoinMessageListener {
    public static void handle(PlayerJoinEvent e, String name) {
        JoinLeavePlus plugin = JavaPlugin.getPlugin(JoinLeavePlus.class);

        java.util.List<String> joinMessages = plugin
                .getConfig()
                .getStringList("join");

        Player player = e.getPlayer();
        if (player.isOp() && plugin.isUpdateAvailable()) {
            player.sendMessage(MiniMessage.miniMessage().deserialize(
                    "[<green>Join</green><red>Leave</red><green>Plus</green>]<green>A new update is available!</green>\n" +
                            "<yellow><click:open_url:'https://modrinth.com/plugin/joinleaveplus'><u>https://modrinth.com/plugin/joinleaveplus</u></click></yellow>"
            ));
        }

        if (joinMessages.isEmpty()) return;

        int joinIndex = java.util.concurrent.ThreadLocalRandom.current().nextInt(joinMessages.size());
        String msg = joinMessages.get(joinIndex).replace("%player%", name);

        boolean papiEnabled = Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");

        if (msg.contains("<")) {
            if (papiEnabled) {
                msg = PAPIHook.parseToMiniMessage(player, msg);
            }
            e.joinMessage(MiniMessage.miniMessage().deserialize(msg));
        } else {
            if (papiEnabled) {
                msg = PAPIHook.apply(player, msg);
            }
            e.joinMessage(LegacyComponentSerializer.legacySection().deserialize(msg));
        }
    }
}