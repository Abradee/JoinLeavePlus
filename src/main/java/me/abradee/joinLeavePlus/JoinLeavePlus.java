/*
    (c) 2026 JoinLeavePlus under the GPLv3 License
    (c) 2026 Abradee
    Check LICENSE for more license information.
    Check CONTRIBUTING.md for contributing information.
    =========================================================
    includes other code from clickism's ModrinthUpdateChecker
    check LICENSE or check on GitHub
*/

package me.abradee.joinLeavePlus;

// import me.abradee.joinLeavePlus.GUI.ConfigGui;
import me.abradee.joinLeavePlus.Listeners.*;
import me.abradee.joinLeavePlus.Commands.AboutCommand;
import me.abradee.joinLeavePlus.Commands.JoinLeavePlusCommand;
import me.abradee.joinLeavePlus.Managers.KnownPlayersManager;
import org.bstats.bukkit.Metrics;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import de.clickism.modrinthupdatechecker.ModrinthUpdateChecker;


public final class JoinLeavePlus extends JavaPlugin {
    // private ConfigGui configGui;
    private boolean placeholderApiPresent = false;
    private boolean updateAvailable = false;

    @Override
    public void onEnable() {
        // bstats
        int pluginId = 36344;
        Metrics metrics = new Metrics(this, pluginId);

        // main statup tasks
        saveDefaultConfig();
        getLogger().info("JoinLeavePlus is initializing...");
        knownPlayersManager = new KnownPlayersManager(this);
        getServer().getPluginManager().registerEvents(new MainListener(knownPlayersManager), this);
        getCommand("about-joinleaveplus").setExecutor(new AboutCommand());

        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            placeholderApiPresent = true;
            getLogger().info("PlaceholderAPI found! Hooked successfully.");
        } else {
            placeholderApiPresent = false;
            getLogger().warning("PlaceholderAPI not found. Disabling feature...");
        }

        /*
        if (getServer().getPluginManager().isPluginEnabled("ProtocolLib")) {
            this.configGui = new ConfigGui(this);
            getServer().getPluginManager().registerEvents(this.configGui, this);
            getLogger().info("ProtocolLib found! In-game GUI enabled.");
        } else {
            getLogger().warning("ProtocolLib was not found. The in-game configuration GUI is disabled.");
        }
        */

        // Passing null for ConfigGui while it is temporarily disabled
        JoinLeavePlusCommand rootCommand = new JoinLeavePlusCommand(this, null);

        if (getCommand("jlp") != null) {
            getCommand("jlp").setExecutor(rootCommand);
            getCommand("jlp").setTabCompleter(rootCommand);
        }

        getLogger().info("The plugin has started.");
        getLogger().info("Feel free to donate through https://patreon.com/abradee");
        String currentVersion = getDescription().getVersion();

        ModrinthUpdateChecker.paper("joinleaveplus")
                .onVersion(version -> {
                    String latestVersion = version.strippedVersionNumber();
                    int comparison = compareVersions(currentVersion, latestVersion);

                    if (comparison == 0) {
                        getLogger().info("You are running the latest version!");
                    } else if (comparison > 0) {
                        getLogger().info("You are running a newer/unreleased version (v" + currentVersion + "). Latest posted: v" + latestVersion);
                    } else {
                        getLogger().warning("A new update is available: v" + latestVersion);
                        getLogger().warning("Your current version: v" + currentVersion);
                        getLogger().warning("Download it here: https://modrinth.com/plugin/joinleaveplus");
                        this.updateAvailable = true;
                    }
                })
                .onError(error -> getLogger().warning("Failed to check for updates: " + error.getMessage()))
                .check();
    }

    public boolean isPlaceholderApiPresent() {
        return placeholderApiPresent;
    }
    private KnownPlayersManager knownPlayersManager;

    public KnownPlayersManager getKnownPlayersManager() {
        return knownPlayersManager;
    }

    public boolean isUpdateAvailable() {
        return updateAvailable;
    }

    private int compareVersions(String v1, String v2) {
        String[] parts1 = v1.replaceAll("^v", "").split("-")[0].split("\\.");
        String[] parts2 = v2.replaceAll("^v", "").split("-")[0].split("\\.");

        int length = Math.max(parts1.length, parts2.length);
        for (int i = 0; i < length; i++) {
            int num1 = i < parts1.length ? Integer.parseInt(parts1[i]) : 0;
            int num2 = i < parts2.length ? Integer.parseInt(parts2[i]) : 0;

            if (num1 < num2) return -1;
            if (num1 > num2) return 1;
        }
        return 0;
    }

    @Override
    public void onDisable() {
        /*
        if (configGui != null) {
            configGui.shutdown();
        }
        */
        getLogger().info("The plugin has stopped.");
        getLogger().info("Thanks for using JoinLeavePlus!");
    }
}