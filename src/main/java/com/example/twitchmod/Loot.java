package com.example.twitchmod;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Награды за уровни и товары магазина предметов. */
public final class Loot {
    public static final int MAX_LEVEL = 200;
    private static final int HAMMER_LEVEL = 100;
    private static final String[] REWARDS = {"Кепка стажёра", "Палка порядка", "Перекус модератора",
            "Щит от спама", "Сапоги быстрого реагирования", "Кирка чистки чата", "Лук тайм-аута",
            "Жилет модератора", "Последнее предупреждение", "Молоток помощника",
            "Удочка для кликбейта",
            "Шлем глубокой проверки",
            "Ножницы цензуры",
            "Арбалет массового бана",
            "Поножи тихого модера",
            "Лопата для флуда",
            "Ботинки ночной смены",
            "Опыт ветерана чата",
            "Трезубец справедливости",
            "Личное хранилище репортов",
            "Меч главного модератора",
            "Кирка удачного стрима",
            "Корона чата",
            "Броня неприкасаемого",
            "Крылья стримера",
            "Булава вечного бана",
            "Золотые яблоки партнёрки",
            "Голова главного тролля",
            "Звезда платформы",
            "Маяк легенды Twitch"};
    private static final int[] PRICES = {6, 4, 8, 5, 3, 10, 6, 4, 3, 5, 12, 8, 10, 4, 10, 15, 24, 40, 4, 4, 3, 5, 10, 9, 7, 8, 4, 7, 5, 6, 12, 18, 25, 35, 20, 48};

    public static String rewardName(int level) {
        if (level == HAMMER_LEVEL) return "Банхаммер";
        if (level <= REWARDS.length) return REWARDS[level - 1];
        int n = level - REWARDS.length - 1;
        return GEAR_NAMES[n % GEAR.length] + " «" + TIERS[n / GEAR.length] + "»";
    }

    private static final String[] TIERS = {"Бронза", "Серебро", "Золото", "Платина", "Легенда",
            "Изумруд", "Рубин", "Сапфир", "Обсидиан", "Незер", "Край", "Космос", "Бесконечность"};
    private static final String[] GEAR_NAMES = {"Меч смотрителя", "Кирка смотрителя", "Топор смотрителя",
            "Лопата смотрителя", "Мотыга смотрителя", "Лук смотрителя", "Арбалет смотрителя",
            "Трезубец смотрителя", "Булава смотрителя", "Шлем смотрителя", "Нагрудник смотрителя",
            "Поножи смотрителя", "Ботинки смотрителя", "Удочка смотрителя"};
    private static final Item[] GEAR = {Items.NETHERITE_SWORD, Items.NETHERITE_PICKAXE, Items.NETHERITE_AXE,
            Items.NETHERITE_SHOVEL, Items.NETHERITE_HOE, Items.BOW, Items.CROSSBOW, Items.TRIDENT, Items.MACE,
            Items.NETHERITE_HELMET, Items.NETHERITE_CHESTPLATE, Items.NETHERITE_LEGGINGS,
            Items.NETHERITE_BOOTS, Items.FISHING_ROD};

    /** Уровни 31-100. Даже «Бронза» сильнее любой награды 1-30, дальше каждый ранг лучше. */
    private static ItemStack gear(ServerPlayerEntity p, int level) {
        int n = level - REWARDS.length - 1;
        int i = n % GEAR.length;
        int t = n / GEAR.length;
        ItemStack s = make(GEAR[i], 1);
        switch (i) {
            case 0 -> {
                enchant(p, s, Enchantments.SHARPNESS, 11 + t);
                enchant(p, s, Enchantments.LOOTING, 3 + t);
                enchant(p, s, Enchantments.FIRE_ASPECT, 2);
            }
            case 1, 3, 4 -> {
                enchant(p, s, Enchantments.EFFICIENCY, 7 + t);
                enchant(p, s, Enchantments.FORTUNE, 4 + t);
            }
            case 2 -> {
                enchant(p, s, Enchantments.SHARPNESS, 11 + t);
                enchant(p, s, Enchantments.EFFICIENCY, 7 + t);
            }
            case 5 -> {
                enchant(p, s, Enchantments.POWER, 6 + t);
                enchant(p, s, Enchantments.PUNCH, 2);
                enchant(p, s, Enchantments.FLAME, 1);
                enchant(p, s, Enchantments.INFINITY, 1);
            }
            case 6 -> {
                enchant(p, s, Enchantments.QUICK_CHARGE, 3);
                enchant(p, s, Enchantments.MULTISHOT, 1);
                enchant(p, s, Enchantments.PIERCING, 4 + t);
            }
            case 7 -> {
                enchant(p, s, Enchantments.IMPALING, 6 + t);
                enchant(p, s, Enchantments.LOYALTY, 3);
                enchant(p, s, Enchantments.CHANNELING, 1);
            }
            case 8 -> {
                enchant(p, s, Enchantments.DENSITY, 6 + t);
                enchant(p, s, Enchantments.BREACH, 4);
            }
            case 13 -> {
                enchant(p, s, Enchantments.LUCK_OF_THE_SEA, 4 + t);
                enchant(p, s, Enchantments.LURE, 3);
            }
            default -> {
                enchant(p, s, Enchantments.PROTECTION, 6 + t);
                if (i == 9) {
                    enchant(p, s, Enchantments.RESPIRATION, 3);
                    enchant(p, s, Enchantments.AQUA_AFFINITY, 1);
                }
                if (i == 10) enchant(p, s, Enchantments.THORNS, 3);
                if (i == 11) enchant(p, s, Enchantments.SWIFT_SNEAK, 3);
                if (i == 12) {
                    enchant(p, s, Enchantments.FEATHER_FALLING, 4 + t);
                    enchant(p, s, Enchantments.DEPTH_STRIDER, 3);
                }
            }
        }
        enchant(p, s, Enchantments.UNBREAKING, 3 + t);
        return enchant(p, s, Enchantments.MENDING, 1);
    }

    public static ItemStack reward(ServerPlayerEntity p, int level) {
        if (level == HAMMER_LEVEL) return named(make(TwitchMod.BAN_HAMMER, 1), "§5Банхаммер");
        ItemStack s = switch (level) {
            case 1 -> enchant(p, make(Items.LEATHER_HELMET, 1), Enchantments.UNBREAKING, 3);
            case 2 -> enchant(p, make(Items.STICK, 1), Enchantments.KNOCKBACK, 2);
            case 3 -> make(Items.GOLDEN_CARROT, 16);
            case 4 -> enchant(p, make(Items.SHIELD, 1), Enchantments.UNBREAKING, 3);
            case 5 -> enchant(p, make(Items.IRON_BOOTS, 1), Enchantments.FEATHER_FALLING, 4);
            case 6 -> enchant(p, make(Items.DIAMOND_PICKAXE, 1), Enchantments.EFFICIENCY, 5);
            case 7 -> enchant(p, enchant(p, make(Items.BOW, 1), Enchantments.POWER, 5), Enchantments.PUNCH, 2);
            case 8 -> enchant(p, make(Items.DIAMOND_CHESTPLATE, 1), Enchantments.PROTECTION, 4);
            case 9 -> make(Items.TOTEM_OF_UNDYING, 1);
            case 10 -> enchant(p, make(Items.NETHERITE_AXE, 1), Enchantments.SHARPNESS, 5);
            case 11 -> enchant(p, enchant(p, make(Items.FISHING_ROD, 1), Enchantments.LURE, 3), Enchantments.LUCK_OF_THE_SEA, 3);
            case 12 -> enchant(p, enchant(p, make(Items.DIAMOND_HELMET, 1), Enchantments.RESPIRATION, 3), Enchantments.AQUA_AFFINITY, 1);
            case 13 -> enchant(p, enchant(p, make(Items.SHEARS, 1), Enchantments.EFFICIENCY, 5), Enchantments.UNBREAKING, 3);
            case 14 -> enchant(p, enchant(p, make(Items.CROSSBOW, 1), Enchantments.MULTISHOT, 1), Enchantments.QUICK_CHARGE, 3);
            case 15 -> enchant(p, enchant(p, make(Items.DIAMOND_LEGGINGS, 1), Enchantments.SWIFT_SNEAK, 3), Enchantments.PROTECTION, 4);
            case 16 -> enchant(p, enchant(p, make(Items.DIAMOND_SHOVEL, 1), Enchantments.EFFICIENCY, 5), Enchantments.SILK_TOUCH, 1);
            case 17 -> enchant(p, enchant(p, make(Items.DIAMOND_BOOTS, 1), Enchantments.DEPTH_STRIDER, 3), Enchantments.FEATHER_FALLING, 4);
            case 18 -> make(Items.EXPERIENCE_BOTTLE, 64);
            case 19 -> enchant(p, enchant(p, make(Items.TRIDENT, 1), Enchantments.LOYALTY, 3), Enchantments.CHANNELING, 1);
            case 20 -> make(Items.SHULKER_BOX, 1);
            case 21 -> enchant(p, enchant(p, enchant(p, make(Items.NETHERITE_SWORD, 1), Enchantments.SHARPNESS, 7), Enchantments.LOOTING, 3), Enchantments.FIRE_ASPECT, 2);
            case 22 -> enchant(p, enchant(p, enchant(p, make(Items.NETHERITE_PICKAXE, 1), Enchantments.EFFICIENCY, 6), Enchantments.FORTUNE, 3), Enchantments.MENDING, 1);
            case 23 -> enchant(p, enchant(p, make(Items.NETHERITE_HELMET, 1), Enchantments.PROTECTION, 5), Enchantments.MENDING, 1);
            case 24 -> enchant(p, enchant(p, enchant(p, make(Items.NETHERITE_CHESTPLATE, 1), Enchantments.PROTECTION, 5), Enchantments.THORNS, 3), Enchantments.MENDING, 1);
            case 25 -> enchant(p, enchant(p, make(Items.ELYTRA, 1), Enchantments.UNBREAKING, 3), Enchantments.MENDING, 1);
            case 26 -> enchant(p, enchant(p, make(Items.MACE, 1), Enchantments.DENSITY, 5), Enchantments.UNBREAKING, 3);
            case 27 -> make(Items.ENCHANTED_GOLDEN_APPLE, 4);
            case 28 -> make(Items.DRAGON_HEAD, 1);
            case 29 -> make(Items.NETHER_STAR, 1);
            case 30 -> make(Items.BEACON, 1);
            default -> gear(p, level);
        };
        return named(s, "§d" + rewardName(level));
    }

    public static int price(int item) {
        return PRICES[item];
    }

    private static final String[] TIER_ALIASES = {"bronze", "silver", "gold", "platinum", "legend", "emerald",
            "ruby", "sapphire", "obsidian", "nether", "end", "cosmos", "infinity"};

    /** Названия наборов для команды /twitchmod pack. */
    public static List<String> packNames() {
        List<String> names = new ArrayList<>();
        for (String t : TIERS) names.add(t.toLowerCase(Locale.ROOT));
        names.add("старт");
        names.add("банхаммер");
        return names;
    }

    /** Набор по названию (рус. или англ.) либо null, если такого нет. */
    public static List<ItemStack> pack(ServerPlayerEntity p, String name) {
        String key = name.trim().toLowerCase(Locale.ROOT);
        List<ItemStack> items = new ArrayList<>();
        if (key.equals("старт") || key.equals("start")) {
            for (int l = 1; l <= 10; l++) items.add(reward(p, l));
            return items;
        }
        if (key.equals("банхаммер") || key.equals("hammer") || key.equals("banhammer")) {
            items.add(named(make(TwitchMod.BAN_HAMMER, 1), "§5Банхаммер"));
            return items;
        }
        for (int t = 0; t < TIERS.length; t++) {
            if (!key.equals(TIERS[t].toLowerCase(Locale.ROOT)) && !key.equals(TIER_ALIASES[t])) continue;
            for (int i = 0; i < GEAR.length; i++) {
                int level = REWARDS.length + 1 + t * GEAR.length + i;
                items.add(named(gear(p, level), "§d" + GEAR_NAMES[i] + " «" + TIERS[t] + "»"));
            }
            return items;
        }
        return null;
    }

    public static ItemStack goods(int item) {
        return switch (item) {
            case 0 -> named(make(Items.GOLDEN_APPLE, 1), "§eЭнергетик стримера");
            case 1 -> named(make(Items.FIREWORK_ROCKET, 16), "§eХайп-ракеты x16");
            case 2 -> named(make(Items.ENDER_PEARL, 4), "§eЖемчуг Края x4");
            case 3 -> named(make(Items.NAME_TAG, 1), "§eБейдж (бирка)");
            case 4 -> named(make(Items.CAKE, 1), "§eТорт на донаты");
            case 5 -> named(make(Items.SPYGLASS, 1), "§eГлаз за чатом");
            case 6 -> named(make(Items.GOLDEN_CARROT, 16), "§eПерекус x16");
            case 7 -> named(make(Items.COOKED_BEEF, 16), "§eСтейки x16");
            case 8 -> named(make(Items.TORCH, 64), "§eФакелы x64");
            case 9 -> named(make(Items.ARROW, 64), "§eСтрелы x64");
            case 10 -> named(make(Items.EXPERIENCE_BOTTLE, 16), "§eПузырьки опыта x16");
            case 11 -> named(make(Items.OBSIDIAN, 16), "§eОбсидиан x16");
            case 12 -> named(make(Items.SADDLE, 1), "§eСедло");
            case 13 -> named(make(Items.LEAD, 3), "§eПоводки x3");
            case 14 -> named(make(Items.TNT, 8), "§eДинамит x8");
            case 15 -> named(make(Items.ENDER_CHEST, 1), "§eЭндер-сундук");
            case 16 -> named(make(Items.DIAMOND, 4), "§eАлмазы x4");
            case 17 -> named(make(Items.TOTEM_OF_UNDYING, 1), "§eТотем бессмертия");
            case 18 -> named(make(Items.BREAD, 32), "§eХлеб x32");
            case 19 -> named(make(Items.COOKED_CHICKEN, 16), "§eЖареная курица x16");
            case 20 -> named(make(Items.MILK_BUCKET, 1), "§eВедро молока");
            case 21 -> named(make(Items.OAK_LOG, 64), "§eДуб x64");
            case 22 -> named(make(Items.IRON_INGOT, 16), "§eЖелезо x16");
            case 23 -> named(make(Items.GOLD_INGOT, 8), "§eЗолото x8");
            case 24 -> named(make(Items.REDSTONE, 32), "§eРедстоун x32");
            case 25 -> named(make(Items.LAPIS_LAZULI, 32), "§eЛазурит x32");
            case 26 -> named(make(Items.BONE_MEAL, 32), "§eКостная мука x32");
            case 27 -> named(make(Items.SLIME_BALL, 8), "§eСлизь x8");
            case 28 -> named(make(Items.COMPASS, 1), "§eКомпас");
            case 29 -> named(make(Items.CLOCK, 1), "§eЧасы");
            case 30 -> named(make(Items.BREWING_STAND, 1), "§eВарочная стойка");
            case 31 -> named(make(Items.ANVIL, 1), "§eНаковальня");
            case 32 -> named(make(Items.ENCHANTING_TABLE, 1), "§eСтол зачарований");
            case 33 -> named(make(Items.SHULKER_BOX, 1), "§eШалкеровый ящик");
            case 34 -> named(make(Items.ENDER_EYE, 4), "§eОко Края x4");
            default -> named(make(Items.NETHERITE_INGOT, 1), "§eНезеритовый слиток");
        };
    }

    private static ItemStack make(Item item, int count) {
        return new ItemStack(item, count);
    }

    private static ItemStack named(ItemStack stack, String name) {
        stack.set(DataComponentTypes.CUSTOM_NAME, Text.literal(name));
        return stack;
    }

    private static ItemStack enchant(ServerPlayerEntity p, ItemStack stack, RegistryKey<Enchantment> key, int level) {
        stack.addEnchantment(p.getRegistryManager().get(RegistryKeys.ENCHANTMENT).entryOf(key), level);
        return stack;
    }
}
