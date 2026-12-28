[![Patreon](https://img.shields.io/badge/Support%20On%20Patreon-8A2BE2)](https://patreon.com/abradee)

JoinLeavePlus is a simple and lightweight plugin for Minecraft Paper server owners that expands events that occur when a player joins, leaves, or joins for the first time. It includes PlaceholderAPI support, MiniMessage, rulebooks, and lots more!

## Features
- Customizable Join Messages
- Customizable First-Join Messages
- Customizable Leave Messages
- First-join rulebooks
- Join titles
- Join Sounds
- PAPI Support
- Either legacy color coding or MiniMessage
- *And many more to come!*
## Simple guides on the features

<details>
<summary>How to configure messages</summary>

In JoinLeavePlus, it is very simple to change the join, leave, and first-time join messages. You can **either** use MiniMessage **or** legacy color coding. Also, as of update 1.4, you can add multiple different messages to have them be randomized. If you don't want randomized messages, just set only one of them. This text can be configured differently depending on whether the player has joined before or not.

As of 1.7, you can now use PlaceholderAPI in your join, leave, and first-time join messages. You can do this by downloading PlaceholderAPI (optional if you don't want this feature) and applying any placeholders you want in the config file. A further detailed tutorial for this is available on [this website](https://abradee.github.io/joinleaveplus-papi/). If this isn't working, make sure that you downloaded the expansion for whatever plugin you are using (like the LuckPerms expansion for PAPI) through `/papi ecloud download LuckPerms`, or else it won't work. If it isn't working after that, create an issue on GitHub.

![First time join text](https://cdn.modrinth.com/data/cached_images/362ecae90501431517ca9bb4a7f550ec1997413f.png)
![Join text|274](https://cdn.modrinth.com/data/cached_images/918aacb4f4dc71765e7f4449f7fb418c1d90ab99.png)
![Leave text](https://cdn.modrinth.com/data/cached_images/6ff913530795e1cd8462920c8a745196e9f62402.png)

</details>

<details>
<summary>How to configure titles</summary>

You can now customize the titles that show to a player when they join! You can enter text just like you would in the config for join messages, using MiniMessage or legacy color coding. These can be configured differently depending on whether a player has joined before or not.

![Join title](https://cdn.modrinth.com/data/cached_images/7351cec00f329a7d104955e2e176dc2a7dd06bb8_0.webp)

</details>

<details>
<summary>How to configure sounds</summary>

There are sounds that you can configure in JoinLeavePlus. If you want to change one from the default, go to the config and set it to a sound ID like `minecraft:entity.experience_orb.pickup`. The config also allows setting different sounds depending on whether a player has joined before or not.

</details>

<details>
<summary>How to configure rulebooks</summary>

Rulebooks show on a player's first-time join and can be configured in the plugin config. We support **either** MiniMessage or legacy color formatting (MiniMessage is recommended). Inside the config, you have `book-title`, `book-author`, and `book-pages`. Book title and author don't really matter as the book isn't physical. For book pages, just write your text there and use `\n` for a new line (don't make a real new line in the config). Then, save and run `/jlp reload` to reload the plugin and see the rulebook.

</details>

## Config

Location:
```text
/plugins/JoinLeavePlus/config.yml
```

Default config:
```yaml
#    __     _     __                    _____ _
# __|  |___|_|___|  |   ___ ___ _ _ ___|  _  | |_ _ ___
#|  |  | . | |   |  |__| -_| .'| | | -_|   __| | | |_ -|
#|_____|___|_|_|_|_____|___|__,|\_/|___|__|  |_|___|___|
# developed by abradee
# (c) 2020-2027 abradee
# (c) 2025-2027 JoinLeavePlus under PolyForm Shield License 1.0.0

# true/false turns things on/off (must be lowercase).
# Use MiniMessage or legacy color codes, not both.

# --- Chat messages ---
# %player% = player name. PlaceholderAPI works here too:
# https://abradee.github.io/joinleaveplus-papi/
first-time-join-messages: true
first-time-join:
  - "<gold><b>[+] </b><aqua>%player% </aqua><gradient:#ffff55:#ffaa00>joined for the first time!</gradient> <white>Welcome aboard!</white>"
  - "<gold><b>[+] </b><aqua>%player% </aqua><gray>is new here!</gray> <yellow>Say hello and show them around!</yellow>"
  - "<gold><b>[+] </b><aqua>%player% </aqua><light_purple>just started their grand adventure today!</light_purple>"

join-messages: true
join:
  - "<green><b>[+] </b><green>%player% </green><gray>joined the game.</gray> <gradient:#55ff55:#ffffff>Hope they brought pizza!</gradient>"
  - "<green><b>[+] </b><green>%player% </green><gray>entered the planet.</gray> <white>Good to see you!</white>"
  - "<green><b>[+] </b><green>%player% </green><gradient:#55ff55:#ffff55>has successfully connected.</gradient> <gray>Ready for action!</gray>"

leave-messages: true
leave:
  - "<red><b>[-] </b><red>%player% </red><gray>has left the server.</gray> <gradient:#ff5555:#ffaa00>See you next time!</gradient>"
  - "<red><b>[-] </b><red>%player% </red><gray>disconnected from the planet.</gray>"
  - "<red><b>[-] </b><red>%player% </red><gradient:#ff5555:#ffffff>has vanished into thin air.</gradient>"

# --- Titles ---
first-time-join-titles: true
first-time-join-title:
  - "<green><b>Welcome to the server!</b></green>"
first-time-join-subtitle:
  - "Check out the server!"

join-titles: true
join-title:
  - "<green><b>Welcome to the server!</b></green>"
join-subtitle:
  - "Have fun!"

# --- Sounds (Minecraft sound names) ---
first-time-join-sounds: true
first-join-sound: "minecraft:ui.toast.challenge_complete"

join-sounds: true
join-sound: "minecraft:entity.experience_orb.pickup"

# --- First join book ---
# These work for rules. One entry = one page, \n = new line.
first-time-join-books: true
book-title: "Welcome To the Server"
book-author: "Server"
book-pages:
  - "If you see this, report to your server administrator to either toggle the books off or write something here."
  - "If you see this, report to your server administrator to either toggle the books off or write something here."
  - "If you see this, report to your server administrator to either toggle the books off or write something here."
```

*If you have anything to say, submit it in our github issues. This can be a feature request or a bug report. If you have anything very important, email me at `abradee@proton.me`*

*We collect annoynomous usage data with [bStats](https://bstats.org/plugin/bukkit/Join%20Leave%20Plus/36344). You can opt out in `/plugins/bStats/config.yml`.*
