/*
    (c) 2026 JoinLeavePlus under the GPLv3 License
    (c) 2026 Abradee
    Check LICENSE for more license information.
    Check CONTRIBUTING.md for contributing information.
    =========================================================
    includes other code from clickism's ModrinthUpdateChecker
    check LICENSE or check on GitHub
*/

package me.abradee.joinLeavePlus.Listeners.FirstJoin;

import net.kyori.adventure.inventory.Book;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public class FirstJoinBookListener {
    public static void handle(PlayerJoinEvent e, String name) {
        JavaPlugin plugin = JavaPlugin.getProvidingPlugin(FirstJoinBookListener.class);
        String firstJoinBookTitle = plugin.getConfig().getString("book-title", "Welcome!");
        String firstJoinBookAuthor = plugin.getConfig().getString("book-author", "Staff");
        List<String> firstJoinBookPages = plugin.getConfig().getStringList("book-pages");

        List<Component> pages = new ArrayList<>();
        for (String pageText : firstJoinBookPages) {
            pages.add(parseText(pageText));
        }

        Book firstJoinBook = Book.book(
                parseText(firstJoinBookTitle),
                parseText(firstJoinBookAuthor),
                pages
        );

        e.getPlayer().openBook(firstJoinBook);
    }

    private static Component parseText(String msg) {
        if (msg == null) return Component.empty();

        return msg.contains("<")
                ? MiniMessage.miniMessage().deserialize(msg)
                : LegacyComponentSerializer.legacyAmpersand().deserialize(msg);
    }
}