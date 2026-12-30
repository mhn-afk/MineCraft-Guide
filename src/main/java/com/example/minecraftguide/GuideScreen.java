package com.example.minecraftguide;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GuideScreen extends Screen {
    private enum Tab { OBTAIN, CRAFTING, BREWING, FARMS }

    private Tab currentTab = Tab.OBTAIN;
    private EditBox searchBox;
    private int scrollOffset = 0;
    private final List<String> displayLines = new ArrayList<>();

    public GuideScreen() {
        super(Component.translatable("screen.minecraftguide.title"));
    }

    @Override
    protected void init() {
        super.init();

        int centerX = this.width / 2;
        int topY = 28;

        // Tab buttons
        this.addRenderableWidget(Button.builder(Component.literal("Obtain"), b -> switchTab(Tab.OBTAIN))
                .bounds(centerX - 165, topY, 78, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Recipes"), b -> switchTab(Tab.CRAFTING))
                .bounds(centerX - 82, topY, 78, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Brewing"), b -> switchTab(Tab.BREWING))
                .bounds(centerX + 1, topY, 78, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Farms"), b -> switchTab(Tab.FARMS))
                .bounds(centerX + 84, topY, 78, 20).build());

        // Search box
        this.searchBox = new EditBox(this.font, centerX - 165, topY + 26, 327, 18, Component.literal("Search..."));
        this.searchBox.setHint(Component.literal("Search item, recipe, potion, or farm..."));
        this.searchBox.setResponder(text -> {
            this.scrollOffset = 0;
            refreshLines();
        });
        this.addRenderableWidget(this.searchBox);

        // Close button
        this.addRenderableWidget(Button.builder(Component.literal("Done"), b -> this.onClose())
                .bounds(centerX - 50, this.height - 28, 100, 20).build());

        refreshLines();
    }

    private void switchTab(Tab tab) {
        this.currentTab = tab;
        this.scrollOffset = 0;
        refreshLines();
    }

    private void refreshLines() {
        displayLines.clear();
        String query = searchBox == null ? "" : searchBox.getValue().trim().toLowerCase(Locale.ROOT);

        switch (currentTab) {
            case OBTAIN -> buildObtainLines(query);
            case CRAFTING -> buildRecipeLines(query);
            case BREWING -> buildBrewingLines(query);
            case FARMS -> buildFarmLines(query);
        }
    }

    private void buildObtainLines(String query) {
        int count = 0;
        for (Item item : BuiltInRegistries.ITEM) {
            ItemStack stack = new ItemStack(item);
            String name = stack.getHoverName().getString();
            String id = BuiltInRegistries.ITEM.getKey(item).toString();

            if (!query.isEmpty() && !name.toLowerCase(Locale.ROOT).contains(query) && !id.toLowerCase(Locale.ROOT).contains(query)) {
                continue;
            }

            displayLines.add("§e" + name + " §7(" + id + ")");
            displayLines.add("  §fHow to get: §a" + getObtainHint(id, name));
            displayLines.add("");

            count++;
            if (count >= 60) {
                displayLines.add("§7...showing first 60 matches. Type to narrow down!");
                break;
            }
        }
        if (count == 0) {
            displayLines.add("§cNo matching items found.");
        }
    }

    private String getObtainHint(String id, String name) {
        if (id.contains("diamond")) return "Mine Diamond Ore (Y=-59 best) with Iron+ Pickaxe, or loot chests.";
        if (id.contains("netherite")) return "Mine Ancient Debris (Y=15 in Nether) -> Scrap + Gold -> Ingot.";
        if (id.contains("emerald")) return "Trade with Villagers or mine Emerald Ore in Mountain biomes.";
        if (id.contains("iron")) return "Smelt Raw Iron (Y=16 or mountains), Iron Farm, or loot chests.";
        if (id.contains("gold")) return "Smelt Raw Gold (below Y=32 or Badlands) / Nether Gold Ore.";
        if (id.contains("blaze")) return "Defeat Blazes in Nether Fortresses.";
        if (id.contains("ender_pearl")) return "Defeat Endermen or barter with Piglins.";
        if (id.contains("shulker")) return "Defeat Shulkers in End Cities.";
        if (id.contains("elytra")) return "Find in Item Frame inside an End Ship.";
        if (id.contains("obsidian")) return "Water on Lava Source; mine with Diamond/Netherite Pickaxe.";
        if (id.contains("potion")) return "Craft in a Brewing Stand (check Brewing tab!).";
        if (id.contains("plank") || id.contains("log")) return "Chop trees; craft Logs -> Planks.";
        if (id.contains("ore")) return "Find underground and mine with the proper pickaxe tier.";
        return "Check Recipes tab, mine/harvest in the world, trade with villagers, or loot structures.";
    }

    private void buildRecipeLines(String query) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            displayLines.add("§cJoin a world to load live crafting & smelting recipes!");
            return;
        }

        int count = 0;
        for (RecipeHolder<?> holder : mc.level.recipeAccess().getRecipes()) {
            String recipeId = holder.id().location().toString();
            String typeName = getReadableRecipeType(holder.value().getType());

            if (!query.isEmpty() && !recipeId.toLowerCase(Locale.ROOT).contains(query) && !typeName.toLowerCase(Locale.ROOT).contains(query)) {
                continue;
            }

            displayLines.add("§b[" + typeName + "] §f" + holder.id().location().getPath());
            displayLines.add("  §7ID: " + recipeId);
            count++;

            if (count >= 80) {
                displayLines.add("§7...showing first 80 recipes. Search to filter!");
                break;
            }
        }
        if (count == 0) {
            displayLines.add("§cNo matching recipes found.");
        }
    }

    private String getReadableRecipeType(RecipeType<?> type) {
        if (type == RecipeType.CRAFTING) return "Crafting";
        if (type == RecipeType.SMELTING) return "Smelting";
        if (type == RecipeType.BLASTING) return "Blasting";
        if (type == RecipeType.SMOKING) return "Smoking";
        if (type == RecipeType.CAMPFIRE_COOKING) return "Campfire";
        if (type == RecipeType.STONECUTTING) return "Stonecutter";
        if (type == RecipeType.SMITHING) return "Smithing";
        return "Recipe";
    }

    private void buildBrewingLines(String query) {
        for (GuideData.BrewingEntry entry : GuideData.BREWING_RECIPES) {
            String combined = (entry.name() + " " + entry.base() + " " + entry.ingredient() + " " + entry.result()).toLowerCase(Locale.ROOT);
            if (!query.isEmpty() && !combined.contains(query)) continue;

            displayLines.add("§d" + entry.name());
            displayLines.add("  §f" + entry.base() + " + §e" + entry.ingredient() + " §7-> " + entry.result());
            displayLines.add("");
        }
    }

    private void buildFarmLines(String query) {
        for (GuideData.FarmEntry farm : GuideData.FARMS) {
            String combined = (farm.name() + " " + farm.output() + " " + farm.materials() + " " + farm.steps()).toLowerCase(Locale.ROOT);
            if (!query.isEmpty() && !combined.contains(query)) continue;

            displayLines.add("§6" + farm.name() + " §a(" + farm.output() + ")");
            displayLines.add("  §fMaterials: §7" + farm.materials());
            displayLines.add("  §fBuild: §7" + farm.steps());
            displayLines.add("");
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int maxScroll = Math.max(0, displayLines.size() - getVisibleLineCount());
        scrollOffset = Math.clamp(scrollOffset - (int) Math.signum(scrollY) * 2, 0, maxScroll);
        return true;
    }

    private int getVisibleLineCount() {
        return Math.max(5, (this.height - 118) / 11);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);

        int centerX = this.width / 2;
        graphics.drawCenteredString(this.font, this.title, centerX, 12, 0xFFFFFF);

        int listX = centerX - 165;
        int listY = 82;
        int listWidth = 327;
        int listHeight = this.height - 116;

        // Dark background box for the guide text
        graphics.fill(listX - 4, listY - 4, listX + listWidth + 4, listY + listHeight, 0xAA000000);

        int visibleLines = getVisibleLineCount();
        for (int i = 0; i < visibleLines; i++) {
            int idx = i + scrollOffset;
            if (idx >= displayLines.size()) break;
            graphics.drawString(this.font, displayLines.get(idx), listX, listY + (i * 11), 0xFFFFFF, false);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
