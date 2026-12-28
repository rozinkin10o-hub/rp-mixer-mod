package ru.pokestancik04.rpmixer;

import java.util.List;

public enum RpCategory {
    SWORDS("Мечи", List.of(
        "models/item/wooden_sword.json", "textures/item/wooden_sword.png",
        "models/item/stone_sword.json", "textures/item/stone_sword.png",
        "models/item/iron_sword.json", "textures/item/iron_sword.png",
        "models/item/golden_sword.json", "textures/item/golden_sword.png",
        "models/item/diamond_sword.json", "textures/item/diamond_sword.png",
        "models/item/netherite_sword.json", "textures/item/netherite_sword.png"
    )),
    ARMOR("Броня (все сеты)", List.of(
        "models/item/diamond_helmet.json", "textures/item/diamond_helmet.png",
        "models/item/diamond_chestplate.json", "textures/item/diamond_chestplate.png",
        "models/item/diamond_leggings.json", "textures/item/diamond_leggings.png",
        "models/item/diamond_boots.json", "textures/item/diamond_boots.png",
        "models/item/netherite_helmet.json", "textures/item/netherite_helmet.png",
        "models/item/netherite_chestplate.json", "textures/item/netherite_chestplate.png",
        "models/item/netherite_leggings.json", "textures/item/netherite_leggings.png",
        "models/item/netherite_boots.json", "textures/item/netherite_boots.png",
        "textures/entity/equipment/humanoid/diamond.png",
        "textures/entity/equipment/humanoid_leggings/diamond.png",
        "textures/entity/equipment/humanoid/netherite.png",
        "textures/entity/equipment/humanoid_leggings/netherite.png"
    )),
    MACE("Булова", List.of(
        "models/item/mace.json", "textures/item/mace.png"
    )),
    PICKAXES("Кирки", List.of(
        "models/item/iron_pickaxe.json", "textures/item/iron_pickaxe.png",
        "models/item/diamond_pickaxe.json", "textures/item/diamond_pickaxe.png",
        "models/item/netherite_pickaxe.json", "textures/item/netherite_pickaxe.png"
    )),
    AXES("Топоры", List.of(
        "models/item/iron_axe.json", "textures/item/iron_axe.png",
        "models/item/diamond_axe.json", "textures/item/diamond_axe.png",
        "models/item/netherite_axe.json", "textures/item/netherite_axe.png"
    )),
    BOW("Лук", List.of(
        "models/item/bow.json", "textures/item/bow.png",
        "models/item/bow_pulling_0.json", "textures/item/bow_pulling_0.png",
        "models/item/bow_pulling_1.json", "textures/item/bow_pulling_1.png",
        "models/item/bow_pulling_2.json", "textures/item/bow_pulling_2.png"
    )),
    CROSSBOW("Арбалет", List.of(
        "models/item/crossbow.json", "textures/item/crossbow_standby.png",
        "textures/item/crossbow_pulling_0.png", "textures/item/crossbow_pulling_1.png",
        "textures/item/crossbow_pulling_2.png", "textures/item/crossbow_arrow.png",
        "textures/item/crossbow_firework.png"
    )),
    ENDER_PEARL("Эндер-пёрл", List.of(
        "models/item/ender_pearl.json", "textures/item/ender_pearl.png"
    )),
    GOLDEN_APPLE("Золотое яблоко", List.of(
        "models/item/golden_apple.json", "textures/item/golden_apple.png"
    )),
    ENCHANTED_APPLE("Чарка (Зачар. яблоко)", List.of(
        "models/item/enchanted_golden_apple.json"
    )),
    CHORUS("Плод хоруса", List.of(
        "models/item/chorus_fruit.json", "textures/item/chorus_fruit.png"
    )),
    XP_BOTTLE("Пузырёк опыта", List.of(
        "models/item/experience_bottle.json", "textures/item/experience_bottle.png"
    )),
    POTIONS("Все виды зелий", List.of(
        "models/item/potion.json", "textures/item/potion.png",
        "models/item/splash_potion.json", "textures/item/splash_potion.png",
        "models/item/lingering_potion.json", "textures/item/lingering_potion.png",
        "textures/item/potion_overlay.png"
    ));

    private final String displayName;
    private final List<String> resourcePaths;

    RpCategory(String displayName, List<String> resourcePaths) {
        this.displayName = displayName;
        this.resourcePaths = resourcePaths;
    }

    public String getDisplayName() {
        return displayName;
    }

    public List<String> getResourcePaths() {
        return resourcePaths;
    }
}
