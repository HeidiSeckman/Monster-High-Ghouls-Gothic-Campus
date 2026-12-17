# Monster High: Ghouls' Gothic Campus 🦇🎀💀

A programmatic Minecraft Fabric mod for **1.21.1** that generates a massive gothic-glam campus inspired by Monster High—complete with a multi-wing castle, stained-glass domes, an underground Creepateria & catacombs, a graveyard, and surrounding haunted pastel forests.

---

## ✨ Features

### 🏰 Ghouls' Gothic Campus Architecture
* **Central Castle & Wings:** Three-story deepslate brick, chiseled deepslate, and oxidized copper campus featuring a main hall, left and right wings, bell tower, clock tower, Juliet balconies, covered walkways, and stained-glass rose windows in magenta, purple, cyan, and pink.
* **Grand Split Staircase:** Multi-level entrance staircase with dark oak and iron-bar banisters, lantern newel posts, and half-slab transitions for smooth walking without jumping.
* **Four Colored Glass Dome Buildings & Conservatory:** Interconnected stained-glass dome pavilions, a gothic gazebo, and an outdoor glass dome lounge with dark oak seating and hanging vines.
* **Underground Creepateria & Catacombs:** Hidden arched stairwell descending beneath the main hall into a vaulted subterranean dining hall featuring banquet tables, purple candles, amethyst pillars, brewing stands, and cakes.

### 🌲 Campus Grounds & Spooky-Chic Biomes
* **Gated Entrance & Marquee:** Wrought-iron perimeter fencing, twin gatehouse towers, a central amethyst and crying obsidian fountain, and a glowing campus marquee (*"✦ MONSTER HIGH ✦ GHOULS RULE"* / *"★ FREAKY JUST GOT FABULOUS ★"*).
* **Graveyard & Watchtower:** Walled cemetery with podzol graves, a mausoleum, and a multi-story Gothic Watchtower with ladder access and corbeled balconies.
* **Haunted Pastel Forest:** Surrounding terrain sculpted with dark-bark trees topped with cherry leaves (hot pink), warped wart blocks (teal), and spruce leaves, paired with rose and wither-rose flowerbeds and soul lantern walkways.

### ⚙️ Gameplay & World Management
* **Automatic World Generation:** Automatically generates the full campus upon first joining a world (tracked via `mh_complete_campus_v13.txt` in the save directory) and sets the world spawn directly at the main entrance.
* **Atmosphere Control:** Locks the world time to midnight (`18000L`), disables natural mob spawning and daylight cycling, and keeps campus grounds clear of wandering hostile mobs and animals (while preserving villagers).
* **Teleport Command:** Use `/castle` at any time to teleport straight back to the main campus entrance.

---

## 📋 Requirements & Dependencies

| Component | Version |
| :--- | :--- |
| **Minecraft** | `1.21.1` |
| **Java** | `21` or higher |
| **Fabric Loader** | `>= 0.20.1` |
| **Fabric API** | `0.116.19+1.21.1` (or compatible 1.21.1 release) |

---

## 🚀 Installation

1. Install **Fabric Loader** for **Minecraft 1.21.1**.
2. Download **Fabric API** for `1.21.1` and place it in your `.minecraft/mods` folder.
3. Place `monster-high-ghouls-gothic-campus-1.0.0.jar` into your `.minecraft/mods` folder.
4. Launch the game and create a new **Default** world (shaders optional, recommended for nighttime soul-lantern and stained-glass lighting).

---

## 🛠️ Building from Source

```bash
git clone https://github.com
cd Monster-High-Ghouls-Gothic-Campus
./gradlew build
```
The compiled mod JAR will be output to `build/libs/`.

---

## 📄 License & Disclaimer

* **License:** CC0-1.0 (see `LICENSE` for details).
* **Disclaimer:** This is an unofficial, fan-made Minecraft mod inspired by Monster High. It is not affiliated with, endorsed, sponsored, or approved by Mattel, Inc. All trademarks and copyrights belong to their respective owners.
