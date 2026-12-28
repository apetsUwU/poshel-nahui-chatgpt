package com.legendsreborn.core;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class LegendsRebornMod implements ModInitializer {
    public static final String MOD_ID = "legends_reborn_core";
    public static final Identifier CAST_PACKET = new Identifier(MOD_ID, "cast");
    private static long serverTicks;

    private static final Set<String> CLASSES = Set.of(
            "warrior", "archer", "mage", "assassin", "paladin", "druid"
    );

    private static final List<Skill> SKILLS = List.of(
            new Skill("warrior_iron_skin", "warrior", "Iron Skin", StatusEffects.RESISTANCE, 0),
            new Skill("warrior_heavy_blow", "warrior", "Heavy Focus", StatusEffects.STRENGTH, 0),
            new Skill("warrior_battle_focus", "warrior", "Battle Focus", StatusEffects.SPEED, 0),
            new Skill("archer_quick_step", "archer", "Quick Step", StatusEffects.SPEED, 0),
            new Skill("archer_eagle_vitality", "archer", "Eagle Vitality", StatusEffects.JUMP_BOOST, 0),
            new Skill("archer_fieldcraft", "archer", "Fieldcraft", StatusEffects.NIGHT_VISION, 0),
            new Skill("mage_arcane_guard", "mage", "Arcane Guard", StatusEffects.RESISTANCE, 0),
            new Skill("mage_ember_ward", "mage", "Ember Ward", StatusEffects.FIRE_RESISTANCE, 0),
            new Skill("mage_mana_flow", "mage", "Mana Flow", StatusEffects.REGENERATION, 0),
            new Skill("assassin_swift_reflex", "assassin", "Swift Reflex", StatusEffects.SPEED, 1),
            new Skill("assassin_shadow_sense", "assassin", "Shadow Sense", StatusEffects.NIGHT_VISION, 0),
            new Skill("assassin_second_breath", "assassin", "Second Breath", StatusEffects.REGENERATION, 0),
            new Skill("paladin_aegis", "paladin", "Aegis", StatusEffects.RESISTANCE, 0),
            new Skill("paladin_sanctuary", "paladin", "Sanctuary", StatusEffects.REGENERATION, 0),
            new Skill("paladin_vanguard", "paladin", "Vanguard", StatusEffects.STRENGTH, 0),
            new Skill("druid_natures_boon", "druid", "Nature's Boon", StatusEffects.REGENERATION, 0),
            new Skill("druid_deep_roots", "druid", "Deep Roots", StatusEffects.RESISTANCE, 0),
            new Skill("druid_beast_stride", "druid", "Beast Stride", StatusEffects.JUMP_BOOST, 0)
    );

    private static final SuggestionProvider<ServerCommandSource> CLASS_SUGGESTIONS =
            (context, builder) -> CommandSource.suggestMatching(CLASSES, builder);
    private static final SuggestionProvider<ServerCommandSource> SKILL_SUGGESTIONS =
            (context, builder) -> CommandSource.suggestMatching(
                    SKILLS.stream().map(Skill::id).toList(), builder);

    @Override
    public void onInitialize() {
        LegendsItems.register();
        LegendsEntities.registerAttributes();

        ServerPlayNetworking.registerGlobalReceiver(CAST_PACKET,
                (server, player, handler, buf, responseSender) ->
                        server.execute(() -> {
                            try {
                                castAbility(player.getCommandSource());
                            } catch (com.mojang.brigadier.exceptions.CommandSyntaxException e) {
                                player.sendMessage(Text.literal("Не удалось применить способность."), true);
                            }
                        }));
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(CommandManager.literal("legends")
                        .then(CommandManager.literal("help").executes(context -> showHelp(context.getSource())))
                        .then(CommandManager.literal("choose")
                                .then(CommandManager.argument("class", StringArgumentType.word())
                                        .suggests(CLASS_SUGGESTIONS)
                                        .executes(context -> chooseClass(
                                                context.getSource(), StringArgumentType.getString(context, "class")))))
                        .then(CommandManager.literal("respec")
                                .then(CommandManager.argument("class", StringArgumentType.word())
                                        .suggests(CLASS_SUGGESTIONS)
                                        .executes(context -> changeClassOnce(
                                                context.getSource(), StringArgumentType.getString(context, "class")))))
                        .then(CommandManager.literal("ability").executes(context -> showAbility(context.getSource())))
                        .then(CommandManager.literal("cast").executes(context -> castAbility(context.getSource())))
                        .then(CommandManager.literal("level").executes(context -> showLevel(context.getSource())))
                        .then(CommandManager.literal("grantxp")
                                .requires(source -> source.hasPermissionLevel(2))
                                .then(CommandManager.argument("player", net.minecraft.command.argument.EntityArgumentType.player())
                                        .then(CommandManager.argument("amount", com.mojang.brigadier.arguments.IntegerArgumentType.integer(1, 10000))
                                                .executes(context -> grantXp(context.getSource(),
                                                        net.minecraft.command.argument.EntityArgumentType.getPlayer(context, "player"),
                                                        com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(context, "amount"))))))
                        .then(CommandManager.literal("skills").executes(context -> showSkills(context.getSource())))
                        .then(CommandManager.literal("points").executes(context -> showPoints(context.getSource())))
                        .then(CommandManager.literal("invest")
                                .then(CommandManager.argument("skill", StringArgumentType.word())
                                        .suggests(SKILL_SUGGESTIONS)
                                        .executes(context -> investSkill(
                                                context.getSource(), StringArgumentType.getString(context, "skill")))))
                        .then(CommandManager.literal("grantpoints")
                                .requires(source -> source.hasPermissionLevel(2))
                                .then(CommandManager.argument("player", net.minecraft.command.argument.EntityArgumentType.player())
                                        .then(CommandManager.argument("amount", com.mojang.brigadier.arguments.IntegerArgumentType.integer(1, 100))
                                                .executes(context -> grantPoints(
                                                        context.getSource(),
                                                        net.minecraft.command.argument.EntityArgumentType.getPlayer(context, "player"),
                                                        com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(context, "amount"))))))));

        ServerTickEvents.END_SERVER_TICK.register(this::onServerTick);
    }

    private void onServerTick(MinecraftServer server) {
        serverTicks++;
        if (serverTicks % 20 != 0) return;
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            for (Skill skill : SKILLS) {
                if (hasTag(player, skillTag(skill.id()))) {
                    player.addStatusEffect(new StatusEffectInstance(
                            skill.effect(), 40, skill.amplifier(), true, false, true));
                }
            }
        }
    }

    private static final int ABILITY_COOLDOWN = 60 * 20;

    private static Ability abilityFor(String classId) {
        if (classId == null) return null;
        return switch (classId) {
            case "warrior" -> new Ability("Боевой натиск", StatusEffects.STRENGTH, 8, 0);
            case "archer" -> new Ability("Орлиная реакция", StatusEffects.SPEED, 10, 1);
            case "mage" -> new Ability("Чародейский барьер", StatusEffects.RESISTANCE, 8, 1);
            case "assassin" -> new Ability("Теневой рывок", StatusEffects.SPEED, 6, 2);
            case "paladin" -> new Ability("Священный оплот", StatusEffects.RESISTANCE, 10, 0);
            case "druid" -> new Ability("Дар природы", StatusEffects.REGENERATION, 10, 0);
            default -> null;
        };
    }

    private static long gameTime(ServerCommandSource source) {
        return source.getServer().getOverworld().getTime();
    }

    private static long cooldownUntil(ServerPlayerEntity player) {
        for (String tag : player.getCommandTags()) {
            if (tag.startsWith("legends_ability_until_")) {
                try { return Long.parseLong(tag.substring("legends_ability_until_".length())); }
                catch (NumberFormatException ignored) { return 0; }
            }
        }
        return 0;
    }

    private static void setCooldown(ServerPlayerEntity player, long until) {
        for (String tag : new ArrayList<>(player.getCommandTags())) {
            if (tag.startsWith("legends_ability_until_")) removeTag(player, tag);
        }
        addTag(player, "legends_ability_until_" + until);
    }

    private static int showAbility(ServerCommandSource source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayerOrThrow();
        Ability ability = abilityFor(getClass(player));
        if (ability == null) {
            source.sendError(Text.literal("Сначала выбери класс: /legends choose <class>."));
            return 0;
        }
        long ticks = Math.max(0, cooldownUntil(player) - gameTime(source));
        player.sendMessage(Text.literal(ability.name() + " | " + ability.seconds() + " сек. | Перезарядка: "
                + ((ticks + 19) / 20) + " сек. | R (по умолчанию)"), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int castAbility(ServerCommandSource source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayerOrThrow();
        Ability ability = abilityFor(getClass(player));
        if (ability == null) {
            source.sendError(Text.literal("Сначала выбери класс: /legends choose <class>."));
            return 0;
        }
        long now = gameTime(source);
        long remaining = cooldownUntil(player) - now;
        if (remaining > 0) {
            source.sendError(Text.literal("Перезарядка: " + ((remaining + 19) / 20) + " сек."));
            return 0;
        }
        player.addStatusEffect(new StatusEffectInstance(ability.effect(), ability.seconds() * 20,
                ability.amplifier(), false, true, true));
        if ("paladin".equals(getClass(player))) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 5 * 20, 0));
        }
        setCooldown(player, now + ABILITY_COOLDOWN);
        player.sendMessage(Text.literal("Способность: " + ability.name()), false);
        return Command.SINGLE_SUCCESS;
    }

    private record Ability(String name, StatusEffect effect, int seconds, int amplifier) { }

    private static int chooseClass(ServerCommandSource source, String classId) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayerOrThrow();
        if (!CLASSES.contains(classId)) {
            source.sendError(Text.literal("Неизвестный класс. Используй /legends help."));
            return 0;
        }
        if (getClass(player) != null) {
            source.sendError(Text.literal("Класс уже выбран. Единственная смена доступна через /legends respec <class>."));
            return 0;
        }
        setClass(player, classId);
        setPoints(player, 3);
        player.sendMessage(Text.literal("Класс выбран: " + classId + ". Ты получил 3 очка навыков."), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int changeClassOnce(ServerCommandSource source, String classId) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayerOrThrow();
        if (!CLASSES.contains(classId)) {
            source.sendError(Text.literal("Неизвестный класс."));
            return 0;
        }
        if (getClass(player) == null) {
            source.sendError(Text.literal("Сначала выбери класс: /legends choose <class>."));
            return 0;
        }
        if (hasTag(player, "legends_respec_used")) {
            source.sendError(Text.literal("Единственная смена класса в этом мире уже использована."));
            return 0;
        }
        int refunded = 0;
        for (Skill skill : SKILLS) {
            if (hasTag(player, skillTag(skill.id()))) {
                removeTag(player, skillTag(skill.id()));
                refunded++;
            }
        }
        int points = getPoints(player) + refunded;
        setPoints(player, points);
        setClass(player, classId);
        addTag(player, "legends_respec_used");
        player.sendMessage(Text.literal("Класс изменён на " + classId + ". Возвращено очков навыков: " + refunded + ". Доступно очков: " + points + "."), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int investSkill(ServerCommandSource source, String skillId) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayerOrThrow();
        Skill skill = SKILLS.stream().filter(s -> s.id().equals(skillId)).findFirst().orElse(null);
        if (skill == null) {
            source.sendError(Text.literal("Такого навыка нет. Используй /legends skills."));
            return 0;
        }
        if (!skill.ownerClass().equals(getClass(player))) {
            source.sendError(Text.literal("Этот навык недоступен твоему классу."));
            return 0;
        }
        if (hasTag(player, skillTag(skillId))) {
            source.sendError(Text.literal("Этот навык уже изучен."));
            return 0;
        }
        int points = getPoints(player);
        if (points < 1) {
            source.sendError(Text.literal("Недостаточно очков навыков."));
            return 0;
        }
        setPoints(player, points - 1);
        addTag(player, skillTag(skillId));
        player.sendMessage(Text.literal("Навык изучен: " + skill.displayName() + ". Осталось очков: " + (points - 1) + "."), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int showSkills(ServerCommandSource source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayerOrThrow();
        String classId = getClass(player);
        if (classId == null) {
            player.sendMessage(Text.literal("Сначала выбери класс: /legends choose <class>."), false);
            return 0;
        }
        player.sendMessage(Text.literal("Навыки класса " + classId + ":"), false);
        for (Skill skill : SKILLS) {
            if (skill.ownerClass().equals(classId)) {
                String status = hasTag(player, skillTag(skill.id())) ? "изучен" : "доступен: /legends invest " + skill.id();
                player.sendMessage(Text.literal("• " + skill.displayName() + " — " + status), false);
            }
        }
        return Command.SINGLE_SUCCESS;
    }

    private static int showPoints(ServerCommandSource source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayerOrThrow();
        player.sendMessage(Text.literal("Очки навыков: " + getPoints(player)), false);
        return Command.SINGLE_SUCCESS;
    }

    private static final int MAX_LEVEL = 20;

    private static int readNumberTag(ServerPlayerEntity player, String prefix, int fallback) {
        for (String tag : player.getCommandTags()) {
            if (tag.startsWith(prefix)) {
                try { return Integer.parseInt(tag.substring(prefix.length())); }
                catch (NumberFormatException ignored) { return fallback; }
            }
        }
        return fallback;
    }

    private static void writeNumberTag(ServerPlayerEntity player, String prefix, int value) {
        for (String tag : new ArrayList<>(player.getCommandTags())) {
            if (tag.startsWith(prefix)) removeTag(player, tag);
        }
        addTag(player, prefix + value);
    }

    private static int xpRequired(int level) { return 100 + (level - 1) * 50; }

    private static int showLevel(ServerCommandSource source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayerOrThrow();
        int level = readNumberTag(player, "legends_level_", 1);
        int xp = readNumberTag(player, "legends_xp_", 0);
        player.sendMessage(Text.literal("Уровень RPG: " + level + "/" + MAX_LEVEL
                + (level < MAX_LEVEL ? " | Опыт RPG: " + xp + "/" + xpRequired(level) : " | Максимальный уровень")), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int grantXp(ServerCommandSource source, ServerPlayerEntity player, int amount) {
        if (getClass(player) == null) {
            source.sendError(Text.literal("Игрок должен сначала выбрать класс."));
            return 0;
        }
        int level = readNumberTag(player, "legends_level_", 1);
        if (level >= MAX_LEVEL) {
            source.sendError(Text.literal("Достигнут максимальный уровень."));
            return 0;
        }
        int xp = readNumberTag(player, "legends_xp_", 0) + amount;
        int gained = 0;
        while (level < MAX_LEVEL && xp >= xpRequired(level)) {
            xp -= xpRequired(level);
            level++;
            gained++;
        }
        if (level == MAX_LEVEL) xp = 0;
        writeNumberTag(player, "legends_level_", level);
        writeNumberTag(player, "legends_xp_", xp);
        if (gained > 0) setPoints(player, getPoints(player) + gained);
        player.sendMessage(Text.literal("Получено опыта RPG: " + amount + ". Уровень: " + level
                + (gained > 0 ? ". Очков навыков получено: " + gained : "")), false);
        source.sendFeedback(() -> Text.literal("Опыт RPG выдан игроку " + player.getName().getString()), true);
        return Command.SINGLE_SUCCESS;
    }

    private static int grantPoints(ServerCommandSource source, ServerPlayerEntity target, int amount) {
        setPoints(target, getPoints(target) + amount);
        target.sendMessage(Text.literal("Администратор выдал тебе " + amount + " очк. навыков."), false);
        source.sendFeedback(() -> Text.literal("Выдано очков: " + amount + " игроку " + target.getName().getString()), true);
        return Command.SINGLE_SUCCESS;
    }

    private static int showHelp(ServerCommandSource source) {
        source.sendFeedback(() -> Text.literal(
                "LEGENDS: /legends choose <warrior|archer|mage|assassin|paladin|druid>; " +
                "/legends skills; /legends points; /legends level; /legends ability; /legends cast; /legends invest <skill>; " +
                "/legends respec <class> (один раз); /legends grantpoints <player> <amount>; /legends grantxp <player> <amount> (админ). " +
                "Forest Wisp: /summon legends_reborn_core:forest_wisp"), false);
        return Command.SINGLE_SUCCESS;
    }

    private static String getClass(ServerPlayerEntity player) {
        for (String tag : player.getCommandTags()) {
            if (tag.startsWith("legends_class_")) return tag.substring("legends_class_".length());
        }
        return null;
    }

    private static void setClass(ServerPlayerEntity player, String classId) {
        for (String tag : new ArrayList<>(player.getCommandTags())) {
            if (tag.startsWith("legends_class_")) removeTag(player, tag);
        }
        addTag(player, "legends_class_" + classId);
    }

    private static int getPoints(ServerPlayerEntity player) {
        for (String tag : player.getCommandTags()) {
            if (tag.startsWith("legends_points_")) {
                try { return Integer.parseInt(tag.substring("legends_points_".length())); }
                catch (NumberFormatException ignored) { return 0; }
            }
        }
        return 0;
    }

    private static void setPoints(ServerPlayerEntity player, int points) {
        for (String tag : new ArrayList<>(player.getCommandTags())) {
            if (tag.startsWith("legends_points_")) removeTag(player, tag);
        }
        addTag(player, "legends_points_" + Math.max(0, points));
    }

    private static String skillTag(String skillId) { return "legends_skill_" + skillId; }
    private static boolean hasTag(ServerPlayerEntity player, String tag) { return player.getCommandTags().contains(tag); }
    private static void addTag(ServerPlayerEntity player, String tag) { if (!hasTag(player, tag)) player.addCommandTag(tag); }
    private static void removeTag(ServerPlayerEntity player, String tag) { player.removeScoreboardTag(tag); }

    private record Skill(String id, String ownerClass, String displayName, StatusEffect effect, int amplifier) { }
}
