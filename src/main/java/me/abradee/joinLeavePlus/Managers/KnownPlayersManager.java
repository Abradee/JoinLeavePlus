package me.abradee.joinLeavePlus.Managers;

import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;

public class KnownPlayersManager {

    private static final String PATH = "players";

    private final JavaPlugin plugin;
    private final File file;
    private final Set<UUID> knownPlayers = new HashSet<>();
    private boolean loaded;

    public KnownPlayersManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "known-players.yml");
        load();
    }
    public void load() {
        knownPlayers.clear();
        loaded = false;

        if (file.exists()) {
            YamlConfiguration config = new YamlConfiguration();
            try {
                config.load(file);
            } catch (IOException | InvalidConfigurationException e) {
                plugin.getLogger().log(Level.SEVERE, "Could not load known-players.yml", e);
                return;
            }

            for (String raw : config.getStringList(PATH)) {
                try {
                    knownPlayers.add(UUID.fromString(raw));
                } catch (IllegalArgumentException e) {
                    plugin.getLogger().warning("Skipping invalid UUID: " + raw);
                }
            }
            loaded = true;
        } else {
            for (OfflinePlayer player : plugin.getServer().getOfflinePlayers()) {
                knownPlayers.add(player.getUniqueId());
            }
            loaded = true;
            save();
        }
    }

    public void save() {
        if (!loaded) return;

        YamlConfiguration config = new YamlConfiguration();
        config.set(PATH, new ArrayList<>(knownPlayers.stream().map(UUID::toString).toList()));
        try {
            config.save(file);
        } catch (IOException e) {
            plugin.getLogger().log(Level.SEVERE, "Could not save known-players.yml", e);
        }
    }

    public boolean isKnown(UUID uuid) {
        return knownPlayers.contains(uuid);
    }

    public boolean add(UUID uuid) {
        boolean added = knownPlayers.add(uuid);
        if (added) save();
        return added;
    }

    public boolean remove(UUID uuid) {
        boolean removed = knownPlayers.remove(uuid);
        if (removed) save();
        return removed;
    }
}