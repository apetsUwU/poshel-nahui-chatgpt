package com.legendsreborn.core;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.ActionResult;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import java.util.UUID;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.MinecraftServer;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.item.ItemStack;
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
    public static final Identifier SELECT_CLASS_PACKET = new Identifier(MOD_ID, "select_class");
    public static final Identifier CANCEL_SELECTION_PACKET = new Identifier(MOD_ID, "cancel_selection");
    public static final Identifier CLASS_SELECT_OPEN_PACKET = new Identifier(MOD_ID, "class_select_open");
    public static final Identifier CLASS_SELECTION_DONE_PACKET = new Identifier(MOD_ID, "class_selection_done");
    public static final Identifier GUIDE_DATA_PACKET = new Identifier(MOD_ID, "guide_data");
    public static final Identifier GUIDE_REQUEST_PACKET = new Identifier(MOD_ID, "guide_request");
    public static final Identifier LEDGER_REQUEST_PACKET = new Identifier(MOD_ID, "ledger_request");
    public static final Identifier LEDGER_DATA_PACKET = new Identifier(MOD_ID, "ledger_data");
    public static final Identifier SKILL_TREE_REQUEST_PACKET = new Identifier(MOD_ID, "skill_tree_request");
    public static final Identifier SKILL_TREE_DATA_PACKET = new Identifier(MOD_ID, "skill_tree_data");
    public static final Identifier INVEST_SKILL_PACKET = new Identifier(MOD_ID, "invest_skill");
    private static long serverTicks;
    private static final UUID ARMOR_MASTERY_UUID = UUID.fromString("5b9c9b4a-9c2a-4a80-8c43-010000000002");
    private static final UUID ARMOR_TOUGHNESS_UUID = UUID.fromString("5b9c9b4a-9c2a-4a80-8c43-010000000003");
    private static final UUID KNOCKBACK_WARD_UUID = UUID.fromString("5b9c9b4a-9c2a-4a80-8c43-010000000004");

    private static final Set<String> CLASSES = Set.of(
            "warrior", "archer", "mage", "assassin", "paladin", "druid"
    );

    private static final List<Skill> SKILLS = List.of(
            new Skill("warrior_iron_skin", "warrior", "Каменная кожа", "Сопротивление I постоянно.", StatusEffects.RESISTANCE, 0, 1, null),
            new Skill("warrior_fortress", "warrior", "Крепость", "Сопротивление II постоянно.", StatusEffects.RESISTANCE, 1, 5, "warrior_iron_skin"),
            new Skill("warrior_fire_ward", "warrior", "Закалённый в огне", "Иммунитет к огню.", StatusEffects.FIRE_RESISTANCE, 0, 10, "warrior_fortress"),
            new Skill("warrior_last_stand", "warrior", "Последний рубеж", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 15, "warrior_fire_ward"),
            new Skill("warrior_heavy_blow", "warrior", "Закалённый дух", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 1, null),
            new Skill("warrior_berserker", "warrior", "Ярость берсерка", "Скорость II постоянно.", StatusEffects.SPEED, 1, 5, "warrior_heavy_blow"),
            new Skill("warrior_warlord", "warrior", "Полководец", "Сопротивление II постоянно.", StatusEffects.RESISTANCE, 1, 10, "warrior_berserker"),
            new Skill("warrior_colossus", "warrior", "Гигант", "Дополнительное здоровье I.", StatusEffects.HEALTH_BOOST, 0, 15, "warrior_warlord"),
            new Skill("warrior_battle_focus", "warrior", "Боевой азарт", "Скорость I постоянно.", StatusEffects.SPEED, 0, 1, null),
            new Skill("warrior_charge", "warrior", "Стремительный натиск", "Скорость II постоянно.", StatusEffects.SPEED, 1, 5, "warrior_battle_focus"),
            new Skill("warrior_spring", "warrior", "Стальная поступь", "Прыгучесть II постоянно.", StatusEffects.JUMP_BOOST, 1, 10, "warrior_charge"),
            new Skill("warrior_storm", "warrior", "Буря клинков", "Скорость III постоянно.", StatusEffects.SPEED, 2, 15, "warrior_spring"),
            new Skill("archer_quick_step", "archer", "Лёгкий шаг", "Скорость I постоянно.", StatusEffects.SPEED, 0, 1, null),
            new Skill("archer_falcon_stride", "archer", "Шаг сокола", "Скорость II постоянно.", StatusEffects.SPEED, 1, 5, "archer_quick_step"),
            new Skill("archer_windrunner", "archer", "Ветророждённый", "Скорость III постоянно.", StatusEffects.SPEED, 2, 10, "archer_falcon_stride"),
            new Skill("archer_soft_landing", "archer", "Перо ветра", "Замедленное падение.", StatusEffects.SLOW_FALLING, 0, 15, "archer_windrunner"),
            new Skill("archer_eagle_vitality", "archer", "Орлиная выносливость", "Прыгучесть I постоянно.", StatusEffects.JUMP_BOOST, 0, 1, null),
            new Skill("archer_high_ground", "archer", "Высота — преимущество", "Прыгучесть II постоянно.", StatusEffects.JUMP_BOOST, 1, 5, "archer_eagle_vitality"),
            new Skill("archer_skybound", "archer", "Покоритель высот", "Прыгучесть III постоянно.", StatusEffects.JUMP_BOOST, 2, 10, "archer_high_ground"),
            new Skill("archer_fieldcraft", "archer", "Полевое чутьё", "Ночное зрение постоянно.", StatusEffects.NIGHT_VISION, 0, 15, "archer_skybound"),
            new Skill("archer_true_sight", "archer", "Зоркий глаз", "Удача I постоянно.", StatusEffects.LUCK, 0, 1, null),
            new Skill("archer_hunters_instinct", "archer", "Инстинкт охотника", "Удача II постоянно.", StatusEffects.LUCK, 1, 5, "archer_true_sight"),
            new Skill("archer_pathfinder", "archer", "Следопыт", "Скорость I и ночное зрение через два пассива.", StatusEffects.NIGHT_VISION, 0, 10, "archer_hunters_instinct"),
            new Skill("archer_stillwater", "archer", "Тихая вода", "Подводное дыхание.", StatusEffects.WATER_BREATHING, 0, 15, "archer_pathfinder"),
            new Skill("mage_arcane_guard", "mage", "Чародейская защита", "Сопротивление I постоянно.", StatusEffects.RESISTANCE, 0, 1, null),
            new Skill("mage_prismatic_ward", "mage", "Призматический щит", "Сопротивление II постоянно.", StatusEffects.RESISTANCE, 1, 5, "mage_arcane_guard"),
            new Skill("mage_mana_barrier", "mage", "Барьер маны", "Поглощение I постоянно.", StatusEffects.ABSORPTION, 0, 10, "mage_prismatic_ward"),
            new Skill("mage_spell_shield", "mage", "Щит заклинателя", "Сопротивление II постоянно.", StatusEffects.RESISTANCE, 1, 15, "mage_mana_barrier"),
            new Skill("mage_scorch_mastery", "mage", "Повелитель жара", "Иммунитет к огню и усиленная защита.", StatusEffects.FIRE_RESISTANCE, 0, 1, null),
            new Skill("mage_phoenix_heart", "mage", "Сердце феникса", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 5, "mage_scorch_mastery"),
            new Skill("mage_mana_flow", "mage", "Поток маны", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 10, "mage_phoenix_heart"),
            new Skill("mage_arcane_haste", "mage", "Чародейская быстрота", "Ускоренное копание I.", StatusEffects.HASTE, 0, 15, "mage_mana_flow"),
            new Skill("mage_spellweaver", "mage", "Ткач заклинаний", "Удача II постоянно.", StatusEffects.LUCK, 1, 1, null),
            new Skill("mage_astral_focus", "mage", "Астральный фокус", "Ночное зрение.", StatusEffects.NIGHT_VISION, 0, 5, "mage_spellweaver"),
            new Skill("mage_gravity_bend", "mage", "Искажение гравитации", "Замедленное падение.", StatusEffects.SLOW_FALLING, 0, 10, "mage_astral_focus"),
            new Skill("mage_overcharge", "mage", "Перегрузка", "Сила магии: дополнительное здоровье II.", StatusEffects.HEALTH_BOOST, 1, 15, "mage_gravity_bend"),
            new Skill("assassin_swift_reflex", "assassin", "Быстрые рефлексы", "Скорость II постоянно.", StatusEffects.SPEED, 1, 1, null),
            new Skill("assassin_shadowstep", "assassin", "Шаг из тени", "Скорость III постоянно.", StatusEffects.SPEED, 2, 5, "assassin_swift_reflex"),
            new Skill("assassin_phantom", "assassin", "Фантом", "Невидимость постоянно.", StatusEffects.INVISIBILITY, 0, 10, "assassin_shadowstep"),
            new Skill("assassin_shadow_sense", "assassin", "Чувство тени", "Ночное зрение постоянно.", StatusEffects.NIGHT_VISION, 0, 15, "assassin_phantom"),
            new Skill("assassin_deadly_aim", "assassin", "Смертельная точность", "Скорость I постоянно.", StatusEffects.SPEED, 0, 1, null),
            new Skill("assassin_executioner", "assassin", "Палач", "Скорость II постоянно.", StatusEffects.SPEED, 1, 5, "assassin_deadly_aim"),
            new Skill("assassin_second_breath", "assassin", "Второе дыхание", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 10, "assassin_executioner"),
            new Skill("assassin_smoke_body", "assassin", "Дымчатая поступь", "Замедленное падение.", StatusEffects.SLOW_FALLING, 0, 15, "assassin_second_breath"),
            new Skill("assassin_lucky_strike", "assassin", "Удачный удар", "Удача I постоянно.", StatusEffects.LUCK, 0, 1, null),
            new Skill("assassin_dark_hunger", "assassin", "Тёмная жажда", "Регенерация II постоянно.", StatusEffects.REGENERATION, 1, 5, "assassin_lucky_strike"),
            new Skill("assassin_veil", "assassin", "Покров ночи", "Невидимость и ночное зрение.", StatusEffects.INVISIBILITY, 0, 10, "assassin_dark_hunger"),
            new Skill("assassin_blitz", "assassin", "Молниеносный выпад", "Скорость III постоянно.", StatusEffects.SPEED, 2, 15, "assassin_veil"),
            new Skill("paladin_aegis", "paladin", "Эгида", "Сопротивление I постоянно.", StatusEffects.RESISTANCE, 0, 1, null),
            new Skill("paladin_bulwark", "paladin", "Оплот", "Сопротивление II постоянно.", StatusEffects.RESISTANCE, 1, 5, "paladin_aegis"),
            new Skill("paladin_sanctuary", "paladin", "Святилище", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 10, "paladin_bulwark"),
            new Skill("paladin_divine_guard", "paladin", "Божественная защита", "Поглощение I постоянно.", StatusEffects.ABSORPTION, 0, 15, "paladin_sanctuary"),
            new Skill("paladin_vanguard", "paladin", "Светлая клятва", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 1, null),
            new Skill("paladin_crusader", "paladin", "Крестоносец", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 5, "paladin_vanguard"),
            new Skill("paladin_sunfire", "paladin", "Солнечный свет", "Иммунитет к огню.", StatusEffects.FIRE_RESISTANCE, 0, 10, "paladin_crusader"),
            new Skill("paladin_radiance", "paladin", "Сияние", "Регенерация II постоянно.", StatusEffects.REGENERATION, 1, 15, "paladin_sunfire"),
            new Skill("paladin_unbroken_oath", "paladin", "Нерушимая клятва", "Дополнительное здоровье I.", StatusEffects.HEALTH_BOOST, 0, 1, null),
            new Skill("paladin_judgement", "paladin", "Правосудие", "Сопротивление II постоянно.", StatusEffects.RESISTANCE, 1, 5, "paladin_unbroken_oath"),
            new Skill("paladin_hallowed_ground", "paladin", "Святая земля", "Сопротивление II постоянно.", StatusEffects.RESISTANCE, 1, 10, "paladin_judgement"),
            new Skill("paladin_martyr", "paladin", "Мученик", "Регенерация III постоянно.", StatusEffects.REGENERATION, 2, 15, "paladin_hallowed_ground"),
            new Skill("druid_natures_boon", "druid", "Дар природы", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 1, null),
            new Skill("druid_living_bark", "druid", "Живая кора", "Сопротивление I постоянно.", StatusEffects.RESISTANCE, 0, 5, "druid_natures_boon"),
            new Skill("druid_ancient_roots", "druid", "Древние корни", "Сопротивление II постоянно.", StatusEffects.RESISTANCE, 1, 10, "druid_living_bark"),
            new Skill("druid_beast_stride", "druid", "Звериный шаг", "Прыгучесть I постоянно.", StatusEffects.JUMP_BOOST, 0, 15, "druid_ancient_roots"),
            new Skill("druid_wild_leap", "druid", "Дикий прыжок", "Прыгучесть II постоянно.", StatusEffects.JUMP_BOOST, 1, 1, null),
            new Skill("druid_windleaf", "druid", "Лист на ветру", "Замедленное падение.", StatusEffects.SLOW_FALLING, 0, 5, "druid_wild_leap"),
            new Skill("druid_deep_roots", "druid", "Глубокие корни", "Подводное дыхание.", StatusEffects.WATER_BREATHING, 0, 10, "druid_windleaf"),
            new Skill("druid_river_soul", "druid", "Душа реки", "Подводная ловкость.", StatusEffects.DOLPHINS_GRACE, 0, 15, "druid_deep_roots"),
            new Skill("druid_moon_eyes", "druid", "Лунное зрение", "Ночное зрение.", StatusEffects.NIGHT_VISION, 0, 1, null),
            new Skill("druid_green_heart", "druid", "Зелёное сердце", "Регенерация II постоянно.", StatusEffects.REGENERATION, 1, 5, "druid_moon_eyes"),
            new Skill("druid_stone_blood", "druid", "Кровь камня", "Сопротивление II постоянно.", StatusEffects.RESISTANCE, 1, 10, "druid_green_heart"),
            new Skill("druid_natures_wrath", "druid", "Гнев природы", "Регенерация I постоянно.", StatusEffects.REGENERATION, 0, 15, "druid_stone_blood")
    );

    private static final SuggestionProvider<ServerCommandSource> CLASS_SUGGESTIONS =
            (context, builder) -> CommandSource.suggestMatching(CLASSES, builder);
    private static final SuggestionProvider<ServerCommandSource> SKILL_SUGGESTIONS =
            (context, builder) -> CommandSource.suggestMatching(
                    SKILLS.stream().map(Skill::id).toList(), builder);

    @Override
    public void onInitialize() {
        LegendsBlocks.register();
        LegendsItems.register();
        LegendsEntities.registerAttributes();
        VillageTradeSystem.register();
        LegendsWorldgen.register();
        LegendsScreenHandlers.register();
        ItemRarityRegistry.registerDefaults();

        // Feeding a Forest Wisp its native berry grants a short blessing of the grove.
        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (entity.getType() != LegendsEntities.FOREST_WISP
                    || !player.getStackInHand(hand).isOf(LegendsItems.WISP_BERRY)) {
                return ActionResult.PASS;
            }
            if (world.isClient) return ActionResult.SUCCESS;

            if (player.getItemCooldownManager().isCoolingDown(LegendsItems.WISP_BERRY)) {
                player.sendMessage(Text.literal("§7Лесной огонёк ещё не готов принять новую ягоду."), true);
                return ActionResult.SUCCESS;
            }

            ItemStack offering = player.getStackInHand(hand);
            if (!player.getAbilities().creativeMode) offering.decrement(1);
            player.getItemCooldownManager().set(LegendsItems.WISP_BERRY, 20 * 60);
            player.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.NIGHT_VISION, 20 * 45, 0, false, false, true));
            player.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.LUCK, 20 * 30, 0, false, false, true));

            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER,
                        entity.getX(), entity.getY() + 0.45D, entity.getZ(),
                        12, 0.28D, 0.22D, 0.28D, 0.02D);
            }
            player.sendMessage(Text.literal("§aЛесной огонёк принял ягоду. Благословение чащи: Ночное зрение и Удача!"), false);
            return ActionResult.SUCCESS;
        });

        ServerPlayNetworking.registerGlobalReceiver(CAST_PACKET,
                (server, player, handler, buf, responseSender) ->
                        server.execute(() -> {
                            try {
                                castAbility(player.getCommandSource());
                            } catch (com.mojang.brigadier.exceptions.CommandSyntaxException e) {
                                player.sendMessage(Text.literal("Не удалось применить способность."), true);
                            }
                        }));

        ServerPlayNetworking.registerGlobalReceiver(SELECT_CLASS_PACKET,
                (server, player, handler, buf, responseSender) -> {
                    String classId = buf.readString(32);
                    server.execute(() -> handleClassSelection(player, classId));
                });
        ServerPlayNetworking.registerGlobalReceiver(CANCEL_SELECTION_PACKET,
                (server, player, handler, buf, responseSender) ->
                        server.execute(() -> removeTag(player, "legends_pending_respec")));
        ServerPlayNetworking.registerGlobalReceiver(SKILL_TREE_REQUEST_PACKET,
                (server, player, handler, buf, responseSender) ->
                        server.execute(() -> sendSkillTree(player)));
        ServerPlayNetworking.registerGlobalReceiver(GUIDE_REQUEST_PACKET,
                (server, player, handler, buf, responseSender) ->
                        server.execute(() -> openFieldGuide(player)));
        ServerPlayNetworking.registerGlobalReceiver(LEDGER_REQUEST_PACKET,
                (server, player, handler, buf, responseSender) ->
                        server.execute(() -> openWayfarerLedger(player)));
        ServerPlayNetworking.registerGlobalReceiver(INVEST_SKILL_PACKET,
                (server, player, handler, buf, responseSender) -> {
                    String skillId = buf.readString(64);
                    server.execute(() -> {
                        try {
                            investSkill(player.getCommandSource(), skillId);
                        } catch (com.mojang.brigadier.exceptions.CommandSyntaxException ignored) { }
                        sendSkillTree(player);
                    });
                });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
                server.execute(() -> {
                    ServerPlayerEntity player = handler.player;
                    if (hasTag(player, "legends_pending_respec")) sendClassSelect(player, true);
                    else if (getClass(player) == null) sendClassSelect(player, false);
                }));

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(CommandManager.literal("legends")
                        .then(CommandManager.literal("help").executes(context -> showHelp(context.getSource())))
                        .then(CommandManager.literal("choose")
                                .then(CommandManager.argument("class", StringArgumentType.word())
                                        .suggests(CLASS_SUGGESTIONS)
                                        .executes(context -> chooseClass(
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
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (damageSource.getAttacker() instanceof ServerPlayerEntity player) {
                rollSpecialBossDrop(player, entity);
                if (getClass(player) != null && entity.getType().getSpawnGroup() == SpawnGroup.MONSTER) {
                    boolean elite = entity.getType() == EntityType.ENDER_DRAGON
                            || entity.getType() == EntityType.WITHER
                            || entity.getType() == EntityType.WARDEN;
                    int reward = elite ? (entity.getType() == EntityType.WARDEN ? 150 : 250) : 12;
                    addRpgXp(player, reward);
                    if (elite || player.getRandom().nextFloat() < 0.22F) {
                        player.giveItemStack(new ItemStack(LegendsItems.MONSTER_ESSENCE));
                        player.sendMessage(Text.literal("§5+ Эссенция чудовища"), true);
                    }
                }
            }
        });
    }

    private void onServerTick(MinecraftServer server) {
        serverTicks++;
        if (serverTicks % 20 != 0) return;
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            if (hasItem(player, LegendsItems.RUNE_SHARD)) discover(player, 1);
            if (hasItem(player, LegendsItems.MANA_CRYSTAL)) discover(player, 2);
            if (hasItem(player, LegendsItems.WAYFINDER_CHARM)) discover(player, 4);
            if (hasItem(player, LegendsItems.WISP_BERRY)) discover(player, 8);
            if (hasItem(player, LegendsItems.WARRIOR_SIGIL) || hasItem(player, LegendsItems.ARCHER_SIGIL)
                    || hasItem(player, LegendsItems.MAGE_SIGIL) || hasItem(player, LegendsItems.ASSASSIN_SIGIL)
                    || hasItem(player, LegendsItems.PALADIN_SIGIL) || hasItem(player, LegendsItems.DRUID_SIGIL)) discover(player, 16);
            if (getClass(player) != null) discover(player, 64);
            if (hasItem(player, LegendsItems.CLASS_REFORGING_SIGIL)) discover(player, 128);
            if (hasItem(player, LegendsItems.MONSTER_ESSENCE)) discover(player, 256);
            if (hasItem(player, LegendsItems.HEALING_DRAUGHT)) discover(player, 512);
            if (hasItem(player, LegendsItems.MANA_TONIC)) discover(player, 1024);
            if (hasItem(player, LegendsItems.GUARDIAN_ELIXIR)) discover(player, 2048);
            if (hasItem(player, LegendsItems.RUNIC_PICKAXE) || hasItem(player, LegendsItems.RUNIC_SHOVEL)) discover(player, 4096);
            if (hasItem(player, LegendsItems.RUNIC_HELMET) || hasItem(player, LegendsItems.RUNIC_CHESTPLATE)
                    || hasItem(player, LegendsItems.RUNIC_LEGGINGS) || hasItem(player, LegendsItems.RUNIC_BOOTS)) discover(player, 8192);
            if (hasItem(player, LegendsItems.GROVE_SIGIL)) discover(player, 16384);
            if (hasItem(player, LegendsItems.ANCIENT_HEART_FRAGMENT) || hasItem(player, LegendsItems.ANCIENT_HEART_ORE_ITEM)) discover(player, 32768);
            if (hasItem(player, LegendsItems.MOONSTONE_FRAGMENT) || hasItem(player, LegendsItems.MOONSTONE_ORE_ITEM)) discover(player, 65536);
            if (hasItem(player, LegendsItems.GROVE_FIBER) || hasItem(player, LegendsItems.MOONLEAF)) discover(player, 131072);
            if (hasItem(player, LegendsItems.MOONLEAF_TONIC)) discover(player, 1048576);
            if (hasItem(player, LegendsItems.MOONLEAF_PLANT_ITEM)
                    || hasItem(player, LegendsItems.STARBLOOM_PLANT_ITEM)) discover(player, 2097152);
            if (hasItem(player, LegendsItems.RAW_STARSTEEL)
                    || hasItem(player, LegendsItems.VERDANT_CRYSTAL)) discover(player, 4194304);
            if (hasItem(player, LegendsItems.TRAIL_RATIONS)
                    || hasItem(player, LegendsItems.GROVE_TEA)) discover(player, 8388608);
            if (hasItem(player, LegendsItems.VILLAGE_LEDGER)) discover(player, 16777216);
            if (hasItem(player, LegendsItems.WAYFARER_BOARD_ITEM)) discover(player, 268435456);
            if (!player.getWorld().getEntitiesByType(LegendsEntities.HERBALIST,
                    player.getBoundingBox().expand(20), entity -> true).isEmpty()) {
                discover(player, 33554432);
                discoverLedgerFlag(player, 1);
            }
            if (!player.getWorld().getEntitiesByType(LegendsEntities.CARTOGRAPHER,
                    player.getBoundingBox().expand(20), entity -> true).isEmpty()) {
                discover(player, 67108864);
                discoverLedgerFlag(player, 2);
            }
            if (!player.getWorld().getEntitiesByType(LegendsEntities.ARCHIVIST,
                    player.getBoundingBox().expand(20), entity -> true).isEmpty()) {
                discover(player, 134217728);
                discoverLedgerFlag(player, 4);
            }
            if (!player.getWorld().getEntitiesByType(LegendsEntities.FOREST_WISP,
                    player.getBoundingBox().expand(20), entity -> true).isEmpty()) {
                discover(player, 32);
                discoverLedgerFlag(player, 32);
            }
            String dimensionId = player.getWorld().getRegistryKey().getValue().toString();
            if (dimensionId.equals("legends_reborn_core:ancient_grove")) discoverLedgerFlag(player, 8);
            if (dimensionId.equals("legends_reborn_core:ashen_wastes")) discoverLedgerFlag(player, 16);
            if (hasItem(player, LegendsItems.WAYFARER_CONTRACT) || !player.getWorld().getEntitiesByClass(
                    VillagerEntity.class, player.getBoundingBox().expand(24),
                    villager -> villager.getCustomName() != null
                            && villager.getCustomName().getString().contains("Лиор")).isEmpty()) discover(player, 262144);
            if (hasItem(player, LegendsItems.SMITH_CONTRACT) || !player.getWorld().getEntitiesByClass(
                    VillagerEntity.class, player.getBoundingBox().expand(24),
                    villager -> villager.getCustomName() != null
                            && villager.getCustomName().getString().contains("Бром")).isEmpty()) discover(player, 524288);
            if (!player.getWorld().getEntitiesByType(LegendsEntities.FOREST_WISP,
                    player.getBoundingBox().expand(20), entity -> true).isEmpty()) discover(player, 32);
            for (Skill skill : SKILLS) {
                if (hasTag(player, skillTag(skill.id())) && skill.effect() != null) {
                    player.addStatusEffect(new StatusEffectInstance(
                            skill.effect(), 40, skill.amplifier(), true, false, true));
                }
            }
            updateTalentAttributes(player);
        }
    }


    private static void updateTalentAttributes(ServerPlayerEntity player) {
        boolean armorMastery = hasTag(player, skillTag("warrior_fortress"))
                || hasTag(player, skillTag("paladin_bulwark"))
                || hasTag(player, skillTag("druid_ancient_roots"));
        setTalentModifier(player, EntityAttributes.GENERIC_ARMOR, ARMOR_MASTERY_UUID,
                armorMastery, 0.20, EntityAttributeModifier.Operation.MULTIPLY_TOTAL, "LEGENDS armor mastery");

        boolean armorToughness = hasTag(player, skillTag("paladin_divine_guard"))
                || hasTag(player, skillTag("mage_spell_shield"));
        double toughness = hasTag(player, skillTag("paladin_divine_guard")) ? 3.0 : 2.0;
        setTalentModifier(player, EntityAttributes.GENERIC_ARMOR_TOUGHNESS, ARMOR_TOUGHNESS_UUID,
                armorToughness, toughness, EntityAttributeModifier.Operation.ADDITION, "LEGENDS armor toughness");

        boolean knockbackWard = hasTag(player, skillTag("warrior_last_stand"))
                || hasTag(player, skillTag("paladin_unbroken_oath"));
        setTalentModifier(player, EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, KNOCKBACK_WARD_UUID,
                knockbackWard, 0.35, EntityAttributeModifier.Operation.ADDITION, "LEGENDS knockback ward");
    }

    private static void setTalentModifier(ServerPlayerEntity player, EntityAttribute attribute, UUID id,
                                          boolean enabled, double amount,
                                          EntityAttributeModifier.Operation operation, String name) {
        EntityAttributeInstance instance = player.getAttributeInstance(attribute);
        if (instance == null) return;
        EntityAttributeModifier existing = instance.getModifier(id);
        if (enabled && existing == null) {
            instance.addPersistentModifier(new EntityAttributeModifier(id, name, amount, operation));
        } else if (!enabled && existing != null) {
            instance.removeModifier(id);
        }
    }

    private static int learnedInBranch(ServerPlayerEntity player, List<Skill> tree, int branch) {
        int count = 0;
        for (int row = 0; row < 4; row++) {
            if (hasTag(player, skillTag(tree.get(branch * 4 + row).id()))) count++;
        }
        return count;
    }

    private static int primaryBranch(ServerPlayerEntity player, List<Skill> tree) {
        int stored = readNumberTag(player, PRIMARY_BRANCH_TAG, -1);
        if (stored >= 0 && stored < 3) return stored;
        for (int branch = 0; branch < 3; branch++) {
            if (hasTag(player, skillTag(tree.get(branch * 4).id()))) return branch;
        }
        return -1;
    }

    private static final int ABILITY_COOLDOWN = 60 * 20;

    private static Ability abilityFor(String classId) {
        if (classId == null) return null;
        return switch (classId) {
            case "warrior" -> new Ability("Железная стойка", StatusEffects.RESISTANCE, 8, 0);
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
            source.sendError(Text.literal("Класс уже выбран. Для смены нужна Печать перемены."));
            return 0;
        }
        setClass(player, classId);
        setPoints(player, 3);
        player.sendMessage(Text.literal("Класс выбран: " + classId + ". Ты получил 3 очка талантов."), false);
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
        writeNumberTag(player, PRIMARY_BRANCH_TAG, -1);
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
        List<Skill> tree = SKILLS.stream().filter(s -> s.ownerClass().equals(skill.ownerClass())).toList();
        int nodeIndex = tree.indexOf(skill);
        int branch = nodeIndex / 4;
        int row = nodeIndex % 4;
        int primary = primaryBranch(player, tree);
        if (primary < 0) {
            if (row != 0) {
                source.sendError(Text.literal("Сначала выбери основную специализацию, изучив первый талант одной из веток."));
                return 0;
            }
        } else if (branch != primary) {
            if (branch != (primary + 1) % 3 || learnedInBranch(player, tree, primary) < 3) {
                source.sendError(Text.literal("Эта ветка запечатана. Изучи 3 таланта основной ветки, чтобы открыть соседнюю."));
                return 0;
            }
        }
        int level = readNumberTag(player, "legends_level_", 1);
        if (level < skill.requiredLevel()) {
            source.sendError(Text.literal("Этот талант откроется на уровне " + skill.requiredLevel() + "."));
            return 0;
        }
        if (skill.prerequisite() != null && !hasTag(player, skillTag(skill.prerequisite()))) {
            source.sendError(Text.literal("Сначала изучи предыдущий талант этой ветви."));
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
        if (primary < 0) writeNumberTag(player, PRIMARY_BRANCH_TAG, branch);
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
                String status = hasTag(player, skillTag(skill.id())) ? "изучен"
                        : "ур. " + skill.requiredLevel() + " · /legends invest " + skill.id();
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

    private static String readStringTag(ServerPlayerEntity player, String prefix) {
        for (String tag : player.getCommandTags()) {
            if (tag.startsWith(prefix)) return tag.substring(prefix.length());
        }
        return "";
    }

    private static void writeStringTag(ServerPlayerEntity player, String prefix, String value) {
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

    private static int applyRpgXp(ServerPlayerEntity player, int amount) {
        if (getClass(player) == null) return -1;
        int level = readNumberTag(player, "legends_level_", 1);
        if (level >= MAX_LEVEL) return 0;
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
        return gained;
    }

    private static void addRpgXp(ServerPlayerEntity player, int amount) {
        int gained = applyRpgXp(player, amount);
        if (gained > 0) {
            int level = readNumberTag(player, "legends_level_", 1);
            player.sendMessage(Text.literal("§6Новый уровень LEGENDS: " + level
                    + " §7· получено очков талантов: " + gained), true);
        }
    }

    private static int grantXp(ServerCommandSource source, ServerPlayerEntity player, int amount) {
        int gained = applyRpgXp(player, amount);
        if (gained < 0) {
            source.sendError(Text.literal("Игрок должен сначала выбрать класс."));
            return 0;
        }
        player.sendMessage(Text.literal("Получено опыта RPG: " + amount + ". Уровень: "
                + readNumberTag(player, "legends_level_", 1)
                + (gained > 0 ? ". Очков талантов получено: " + gained : "")), false);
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
                "Для смены класса нужна Печать перемены (один раз за мир); /legends grantpoints <player> <amount>; /legends grantxp <player> <amount> (админ). " +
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
    private static final String PRIMARY_BRANCH_TAG = "legends_primary_branch_";
    private static boolean hasTag(ServerPlayerEntity player, String tag) { return player.getCommandTags().contains(tag); }
    private static void addTag(ServerPlayerEntity player, String tag) { if (!hasTag(player, tag)) player.addCommandTag(tag); }
    private static void removeTag(ServerPlayerEntity player, String tag) { player.removeScoreboardTag(tag); }


    public static void openFieldGuide(ServerPlayerEntity player) {
        PacketByteBuf data = PacketByteBufs.create();
        data.writeVarInt(readNumberTag(player, "legends_discoveries_", 0));
        ServerPlayNetworking.send(player, GUIDE_DATA_PACKET, data);
    }

    /** Opens the travel ledger and sends the current position plus saved camp marker. */
    public static void openWayfarerLedger(ServerPlayerEntity player) {
        discoverLedgerFlag(player, 4096);
        PacketByteBuf data = PacketByteBufs.create();
        data.writeVarInt(readNumberTag(player, "legends_ledger_flags_", 0));
        data.writeVarInt(readNumberTag(player, "legends_discoveries_", 0));
        data.writeString(player.getWorld().getRegistryKey().getValue().toString());
        data.writeInt(player.getBlockX());
        data.writeInt(player.getBlockY());
        data.writeInt(player.getBlockZ());
        String campDimension = readStringTag(player, "legends_ledger_camp_dimension_");
        boolean campKnown = !campDimension.isEmpty();
        data.writeBoolean(campKnown);
        if (campKnown) {
            data.writeInt(readNumberTag(player, "legends_ledger_camp_x_", 0));
            data.writeInt(readNumberTag(player, "legends_ledger_camp_y_", 0));
            data.writeInt(readNumberTag(player, "legends_ledger_camp_z_", 0));
            data.writeString(campDimension);
        }
        ServerPlayNetworking.send(player, LEDGER_DATA_PACKET, data);
    }

    /** Called when the player reads a roadside board in a generated camp. */
    public static void recordWayfarerCamp(ServerPlayerEntity player,
                                          net.minecraft.util.math.BlockPos pos,
                                          net.minecraft.world.World world) {
        discoverLedgerFlag(player, 64);
        writeNumberTag(player, "legends_ledger_camp_x_", pos.getX());
        writeNumberTag(player, "legends_ledger_camp_y_", pos.getY());
        writeNumberTag(player, "legends_ledger_camp_z_", pos.getZ());
        writeStringTag(player, "legends_ledger_camp_dimension_",
                world.getRegistryKey().getValue().toString());
    }

    /** Persistent, per-player ledger discovery bit. */
    public static void discoverLedgerFlag(ServerPlayerEntity player, int bit) {
        int flags = readNumberTag(player, "legends_ledger_flags_", 0);
        if ((flags & bit) == 0) writeNumberTag(player, "legends_ledger_flags_", flags | bit);
    }

    public static void beginRespec(ServerPlayerEntity player) {
        if (getClass(player) == null) {
            player.sendMessage(Text.literal("Сначала выбери класс."), true);
            return;
        }
        if (hasTag(player, "legends_respec_used")) {
            player.sendMessage(Text.literal("Печать перемены уже использована в этом мире."), true);
            return;
        }
        if (!hasItem(player, LegendsItems.CLASS_REFORGING_SIGIL)) {
            player.sendMessage(Text.literal("Для смены класса нужна Печать перемены в инвентаре."), true);
            return;
        }
        addTag(player, "legends_pending_respec");
        sendClassSelect(player, true);
    }

    private static void sendClassSelect(ServerPlayerEntity player, boolean respec) {
        PacketByteBuf data = PacketByteBufs.create();
        data.writeBoolean(respec);
        ServerPlayNetworking.send(player, CLASS_SELECT_OPEN_PACKET, data);
    }

    private static void handleClassSelection(ServerPlayerEntity player, String classId) {
        if (!CLASSES.contains(classId)) {
            player.sendMessage(Text.literal("Неизвестный класс."), true);
            return;
        }
        try {
            if (hasTag(player, "legends_pending_respec")) {
                if (hasTag(player, "legends_respec_used") || !hasItem(player, LegendsItems.CLASS_REFORGING_SIGIL)) {
                    removeTag(player, "legends_pending_respec");
                    player.sendMessage(Text.literal("Печать перемены недоступна или уже использована."), true);
                    return;
                }
                int result = changeClassOnce(player.getCommandSource(), classId);
                if (result == Command.SINGLE_SUCCESS) {
                    consumeItem(player, LegendsItems.CLASS_REFORGING_SIGIL);
                    removeTag(player, "legends_pending_respec");
                    ServerPlayNetworking.send(player, CLASS_SELECTION_DONE_PACKET, PacketByteBufs.create());
                }
            } else if (getClass(player) == null) {
                int result = chooseClass(player.getCommandSource(), classId);
                if (result == Command.SINGLE_SUCCESS) {
                    discover(player, 64);
                    ServerPlayNetworking.send(player, CLASS_SELECTION_DONE_PACKET, PacketByteBufs.create());
                }
            } else {
                player.sendMessage(Text.literal("Класс уже выбран."), true);
            }
        } catch (com.mojang.brigadier.exceptions.CommandSyntaxException exception) {
            player.sendMessage(Text.literal("Не удалось изменить путь персонажа."), true);
        }
    }

    private static void consumeItem(ServerPlayerEntity player, net.minecraft.item.Item item) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.isOf(item)) { stack.decrement(1); return; }
        }
    }

    private static boolean hasItem(ServerPlayerEntity player, net.minecraft.item.Item item) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            if (player.getInventory().getStack(i).isOf(item)) return true;
        }
        return false;
    }

    private static void discover(ServerPlayerEntity player, int bit) {
        int mask = readNumberTag(player, "legends_discoveries_", 0);
        if ((mask & bit) == 0) writeNumberTag(player, "legends_discoveries_", mask | bit);
    }

    public static void sendSkillTree(ServerPlayerEntity player) {
        String classId = getClass(player);
        int learned = 0;
        if (classId != null) {
            List<Skill> tree = SKILLS.stream().filter(skill -> skill.ownerClass().equals(classId)).toList();
            for (int i = 0; i < tree.size() && i < 12; i++) {
                if (hasTag(player, skillTag(tree.get(i).id()))) learned |= (1 << i);
            }
        }
        PacketByteBuf data = PacketByteBufs.create();
        data.writeString(classId == null ? "" : classId);
        data.writeVarInt(readNumberTag(player, "legends_level_", 1));
        data.writeVarInt(getPoints(player));
        data.writeVarInt(learned);
        int primary = -1;
        if (classId != null) {
            List<Skill> tree = SKILLS.stream().filter(skill -> skill.ownerClass().equals(classId)).toList();
            primary = primaryBranch(player, tree);
            if (primary >= 0) writeNumberTag(player, PRIMARY_BRANCH_TAG, primary);
        }
        data.writeVarInt(primary);
        ServerPlayNetworking.send(player, SKILL_TREE_DATA_PACKET, data);
    }

    private static void rollSpecialBossDrop(ServerPlayerEntity player, net.minecraft.entity.LivingEntity boss) {
        float baseChance;
        if (boss.getType() == EntityType.ENDER_DRAGON) baseChance = 0.010F;
        else if (boss.getType() == EntityType.WITHER) baseChance = 0.015F;
        else if (boss.getType() == EntityType.ELDER_GUARDIAN) baseChance = 0.0075F;
        else return;

        int misses = Math.min(28, readNumberTag(player, "legends_special_drop_misses_", 0));
        float chance = Math.min(0.08F, baseChance + misses * 0.0025F);
        if (player.getRandom().nextFloat() < chance) {
            player.giveItemStack(new ItemStack(LegendsItems.PRIMORDIAL_HEART));
            writeNumberTag(player, "legends_special_drop_misses_", 0);
            player.sendMessage(Text.literal("§dРедкая находка! Получено Особое: Ядро первородного."), false);
        } else {
            writeNumberTag(player, "legends_special_drop_misses_", misses + 1);
        }
    }

    private record Skill(String id, String ownerClass, String displayName, String description, StatusEffect effect, int amplifier, int requiredLevel, String prerequisite) { }
}
