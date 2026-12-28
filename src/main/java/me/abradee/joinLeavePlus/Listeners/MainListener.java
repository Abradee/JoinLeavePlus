/*
    (c) 2026 JoinLeavePlus under the GPLv3 License
    (c) 2026 Abradee
    Check LICENSE for more license information.
    Check CONTRIBUTING.md for contributing information.
    =========================================================
    includes other code from clickism's ModrinthUpdateChecker
    check LICENSE or check on GitHub
*/

package me.abradee.joinLeavePlus.Listeners;

import me.abradee.joinLeavePlus.Listeners.FirstJoin.FirstJoinMessageListener;
import me.abradee.joinLeavePlus.Listeners.FirstJoin.FirstJoinSoundListener;
import me.abradee.joinLeavePlus.Listeners.FirstJoin.FirstJoinTitleListener;
import me.abradee.joinLeavePlus.Listeners.FirstJoin.FirstJoinBookListener;
import me.abradee.joinLeavePlus.Listeners.Join.JoinMessageListener;
import me.abradee.joinLeavePlus.Listeners.Join.JoinSoundListener;
import me.abradee.joinLeavePlus.Listeners.Join.JoinTitleListener;
import me.abradee.joinLeavePlus.Listeners.Leave.LeaveMessageListener;
import me.abradee.joinLeavePlus.Managers.KnownPlayersManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;



public class MainListener implements Listener {
    private final KnownPlayersManager knownPlayers;

    public MainListener(KnownPlayersManager knownPlayers) {
        this.knownPlayers = knownPlayers;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        Boolean useFirstJoinMessages = JavaPlugin.getProvidingPlugin(FirstJoinMessageListener.class).getConfig().getBoolean("first-time-join-messages");
        Boolean useFirstJoinBooks = JavaPlugin.getProvidingPlugin(FirstJoinMessageListener.class).getConfig().getBoolean("first-time-join-books");
        Boolean useFirstJoinSounds = JavaPlugin.getProvidingPlugin(FirstJoinMessageListener.class).getConfig().getBoolean("first-time-join-sounds");
        Boolean useFirstJoinTitles = JavaPlugin.getProvidingPlugin(FirstJoinMessageListener.class).getConfig().getBoolean("first-time-join-titles");
        Boolean useJoinMessages = JavaPlugin.getProvidingPlugin(FirstJoinMessageListener.class).getConfig().getBoolean("join-messages");
        Boolean useJoinTitles = JavaPlugin.getProvidingPlugin(FirstJoinMessageListener.class).getConfig().getBoolean("join-titles");
        Boolean useJoinSounds = JavaPlugin.getProvidingPlugin(FirstJoinMessageListener.class).getConfig().getBoolean("join-sounds");

        Player player = e.getPlayer();
        String name = player.getName();

        if (knownPlayers.add(player.getUniqueId())) {
            if (useFirstJoinMessages) {
                FirstJoinMessageListener.handle(e, name);
            } else {
                e.setJoinMessage(null);
            }

            if (useFirstJoinSounds) {
                FirstJoinSoundListener.handle(player);
            }
            if (useFirstJoinTitles) {
                FirstJoinTitleListener.handle(player, name);
            }
            if (useFirstJoinBooks) {
                FirstJoinBookListener.handle(e, name);
            }
        } else {
            if (useJoinMessages) {
                JoinMessageListener.handle(e, name);
            } else {
                e.setJoinMessage(null);
            }

            if (useJoinSounds) {
                JoinSoundListener.handle(player);
            }
            if (useJoinTitles) {
                JoinTitleListener.handle(player, name);
            }
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent e) {
        Boolean useLeaveMessages = JavaPlugin.getProvidingPlugin(FirstJoinMessageListener.class).getConfig().getBoolean("leave-messages");
        Player player = e.getPlayer();
        String name = player.getName();

        if (useLeaveMessages) {
            LeaveMessageListener.handle(e, name);
        } else {
            e.setQuitMessage(null);
        }
    }
}