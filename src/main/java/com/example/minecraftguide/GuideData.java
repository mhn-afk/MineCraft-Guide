package com.example.minecraftguide;

import java.util.List;

public class GuideData {
    public record BrewingEntry(String name, String base, String ingredient, String result) {}
    public record FarmEntry(String name, String output, String materials, String steps) {}

    public static final List<BrewingEntry> BREWING_RECIPES = List.of(
            new BrewingEntry("Awkward Potion", "Water Bottle", "Nether Wart", "Base for most potions"),
            new BrewingEntry("Night Vision", "Awkward Potion", "Golden Carrot", "3:00 (Redstone -> 8:00)"),
            new BrewingEntry("Invisibility", "Night Vision", "Fermented Spider Eye", "3:00 (Redstone -> 8:00)"),
            new BrewingEntry("Leaping", "Awkward Potion", "Rabbit's Foot", "3:00 (Glowstone -> II 1:30)"),
            new BrewingEntry("Fire Resistance", "Awkward Potion", "Magma Cream", "3:00 (Redstone -> 8:00)"),
            new BrewingEntry("Swiftness", "Awkward Potion", "Sugar", "3:00 (Glowstone -> II 1:30)"),
            new BrewingEntry("Slowness", "Swiftness / Leaping", "Fermented Spider Eye", "1:30 (Redstone -> 4:00)"),
            new BrewingEntry("Water Breathing", "Awkward Potion", "Pufferfish", "3:00 (Redstone -> 8:00)"),
            new BrewingEntry("Healing", "Awkward Potion", "Glistering Melon Slice", "Instant Health I (Glowstone -> II)"),
            new BrewingEntry("Harming", "Healing / Poison", "Fermented Spider Eye", "Instant Damage I (Glowstone -> II)"),
            new BrewingEntry("Poison", "Awkward Potion", "Spider Eye", "0:45 (Glowstone -> II 0:21)"),
            new BrewingEntry("Regeneration", "Awkward Potion", "Ghast Tear", "0:45 (Glowstone -> II 0:22)"),
            new BrewingEntry("Strength", "Awkward Potion", "Blaze Powder", "3:00 (Glowstone -> II 1:30)"),
            new BrewingEntry("Weakness", "Water Bottle", "Fermented Spider Eye", "1:30 (Redstone -> 4:00)"),
            new BrewingEntry("Slow Falling", "Awkward Potion", "Phantom Membrane", "1:30 (Redstone -> 4:00)"),
            new BrewingEntry("Turtle Master", "Awkward Potion", "Turtle Shell", "0:20 Slow IV / Res III"),
            new BrewingEntry("Splash Potion", "Any Potion", "Gunpowder", "Turns potion throwable"),
            new BrewingEntry("Lingering Potion", "Splash Potion", "Dragon's Breath", "Creates effect cloud")
    );

    public static final List<FarmEntry> FARMS = List.of(
            new FarmEntry(
                    "Iron Farm (Basic 3-Villager)",
                    "~200-300 Iron Ingots/hr",
                    "3 Villagers, 3 Beds, 1 Zombie (named), 1 Boat, Lava, Hoppers, Chest, Signs, Glass/Stone",
                    "1. Build a 7x7 platform 8 blocks up. 2. Place 3 beds + 3 villagers inside a glass pod. 3. Trap 1 zombie in a boat so villagers see it and panic. 4. Build a water stream pushing iron golems into a lava blade over hoppers."
            ),
            new FarmEntry(
                    "Classic Mob Grinder",
                    "Bones, Arrows, String, Gunpowder, XP",
                    "~10 stacks Cobblestone, 8 Trapdoors, 4 Water Buckets, 4 Hoppers, 2 Chests, Slabs",
                    "1. Build a 22-block drop chute over hoppers/chests. 2. At top, build 4 spawning pads (8x8) separated by 2-wide water canals. 3. Put open trapdoors along canal edges. 4. Seal roof dark and light up caves below."
            ),
            new FarmEntry(
                    "Auto Sugarcane Farm",
                    "Continuous Sugarcane",
                    "Dirt/Sand, Water, Pistons, Observers, Building Blocks, Hopper, Chest, Glass",
                    "1. Place row of dirt next to water and plant sugarcane. 2. Behind it, put pistons facing sugarcane (height 2). 3. Place observers on top facing sugarcane. 4. Connect observer backs to pistons with redstone dust. 5. Collect with hopper minecart or water."
            ),
            new FarmEntry(
                    "Villager Breeder",
                    "Unlimited Villagers",
                    "2 Villagers, 4+ Beds, 1 Composter, Carrots/Potatoes, Trapdoors, Fence/Glass",
                    "1. Make a 9x9 farm with water in center and composter on top. 2. Put 2 villagers inside and give them carrots/potatoes. 3. Place 4 beds outside separated by a 2-high gap with open trapdoors so babies fall into a holding pit."
            ),
            new FarmEntry(
                    "Creeper Farm (Gunpowder)",
                    "Gunpowder for Fireworks/TNT",
                    "Building blocks, Lots of Trapdoors, Carpets, 1-2 Cats, Water, Campfires/Magma, Hoppers",
                    "1. Build dark platforms with trapdoors on the ceiling (blocks tall mobs, allows creepers). 2. Place carpets every 2 blocks (prevents spiders). 3. Put a cat in the center to scare creepers into a drop/lava/campfire kill zone."
            ),
            new FarmEntry(
                    "Enderman XP Farm",
                    "0 -> 30 Levels in ~30 seconds",
                    "1 Endermite (spawned from pearls + named), Minecart, Carpets, Leaves, Hoppers",
                    "1. Bridge 128+ blocks from the main End island using leaves. 2. Build a spawning platform with a 3x3 hole in the center. 3. Trap a named Endermite in a minecart above the hole. 4. Endermen run at it, fall 43 blocks, and become 1-hit kills."
            )
    );
}
