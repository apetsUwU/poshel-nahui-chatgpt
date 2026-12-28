package com.legendsreborn.core;

import java.util.List;

/** Client display data for the 12-node, three-branch class trees. */
final class SkillTreeData {
    static List<Node> nodes(String id) {
        return switch (id) {
            case "warrior" -> List.of(
                    new Node("warrior_iron_skin", "Каменная кожа", "Сопротивление I", 1),
                    new Node("warrior_fortress", "Крепость", "Сопротивление II", 5),
                    new Node("warrior_fire_ward", "Закалённый в огне", "Огнестойкость", 10),
                    new Node("warrior_last_stand", "Последний рубеж", "Регенерация I", 15),
                    new Node("warrior_heavy_blow", "Тяжёлый удар", "Сила I", 1),
                    new Node("warrior_berserker", "Ярость берсерка", "Сила II", 5),
                    new Node("warrior_warlord", "Полководец", "Сила III", 10),
                    new Node("warrior_colossus", "Гигант", "Доп. здоровье I", 15),
                    new Node("warrior_battle_focus", "Боевой азарт", "Скорость I", 1),
                    new Node("warrior_charge", "Стремительный натиск", "Скорость II", 5),
                    new Node("warrior_spring", "Стальная поступь", "Прыгучесть II", 10),
                    new Node("warrior_storm", "Буря клинков", "Скорость III", 15)
            );,
            case "archer" -> List.of(
                    new Node("archer_quick_step", "Лёгкий шаг", "Скорость I", 1),
                    new Node("archer_falcon_stride", "Шаг сокола", "Скорость II", 5),
                    new Node("archer_windrunner", "Ветророждённый", "Скорость III", 10),
                    new Node("archer_soft_landing", "Перо ветра", "Замедленное падение", 15),
                    new Node("archer_eagle_vitality", "Орлиная выносливость", "Прыгучесть I", 1),
                    new Node("archer_high_ground", "Высота — преимущество", "Прыгучесть II", 5),
                    new Node("archer_skybound", "Покоритель высот", "Прыгучесть III", 10),
                    new Node("archer_fieldcraft", "Полевое чутьё", "Ночное зрение", 15),
                    new Node("archer_true_sight", "Зоркий глаз", "Удача I", 1),
                    new Node("archer_hunters_instinct", "Инстинкт охотника", "Удача II", 5),
                    new Node("archer_pathfinder", "Следопыт", "Ночное зрение", 10),
                    new Node("archer_stillwater", "Тихая вода", "Подводное дыхание", 15)
            );,
            case "mage" -> List.of(
                    new Node("mage_arcane_guard", "Чародейская защита", "Сопротивление I", 1),
                    new Node("mage_prismatic_ward", "Призматический щит", "Сопротивление II", 5),
                    new Node("mage_mana_barrier", "Барьер маны", "Поглощение I", 10),
                    new Node("mage_spell_shield", "Щит заклинателя", "Сопротивление II", 15),
                    new Node("mage_scorch_mastery", "Повелитель жара", "Огнестойкость", 1),
                    new Node("mage_phoenix_heart", "Сердце феникса", "Регенерация I", 5),
                    new Node("mage_mana_flow", "Поток маны", "Регенерация I", 10),
                    new Node("mage_arcane_haste", "Чародейская быстрота", "Спешка I", 15),
                    new Node("mage_spellweaver", "Ткач заклинаний", "Удача II", 1),
                    new Node("mage_astral_focus", "Астральный фокус", "Ночное зрение", 5),
                    new Node("mage_gravity_bend", "Искажение гравитации", "Замедленное падение", 10),
                    new Node("mage_overcharge", "Перегрузка", "Доп. здоровье II", 15)
            );,
            case "assassin" -> List.of(
                    new Node("assassin_swift_reflex", "Быстрые рефлексы", "Скорость II", 1),
                    new Node("assassin_shadowstep", "Шаг из тени", "Скорость III", 5),
                    new Node("assassin_phantom", "Фантом", "Невидимость", 10),
                    new Node("assassin_shadow_sense", "Чувство тени", "Ночное зрение", 15),
                    new Node("assassin_deadly_aim", "Смертельная точность", "Сила I", 1),
                    new Node("assassin_executioner", "Палач", "Сила II", 5),
                    new Node("assassin_second_breath", "Второе дыхание", "Регенерация I", 10),
                    new Node("assassin_smoke_body", "Дымчатая поступь", "Замедленное падение", 15),
                    new Node("assassin_lucky_strike", "Удачный удар", "Удача I", 1),
                    new Node("assassin_dark_hunger", "Тёмная жажда", "Регенерация II", 5),
                    new Node("assassin_veil", "Покров ночи", "Невидимость", 10),
                    new Node("assassin_blitz", "Молниеносный выпад", "Скорость III", 15)
            );,
            case "paladin" -> List.of(
                    new Node("paladin_aegis", "Эгида", "Сопротивление I", 1),
                    new Node("paladin_bulwark", "Оплот", "Сопротивление II", 5),
                    new Node("paladin_sanctuary", "Святилище", "Регенерация I", 10),
                    new Node("paladin_divine_guard", "Божественная защита", "Поглощение I", 15),
                    new Node("paladin_vanguard", "Авангард", "Сила I", 1),
                    new Node("paladin_crusader", "Крестоносец", "Сила II", 5),
                    new Node("paladin_sunfire", "Солнечный свет", "Огнестойкость", 10),
                    new Node("paladin_radiance", "Сияние", "Регенерация II", 15),
                    new Node("paladin_unbroken_oath", "Нерушимая клятва", "Доп. здоровье I", 1),
                    new Node("paladin_judgement", "Правосудие", "Сила II", 5),
                    new Node("paladin_hallowed_ground", "Святая земля", "Сопротивление II", 10),
                    new Node("paladin_martyr", "Мученик", "Регенерация III", 15)
            );,
            case "druid" -> List.of(
                    new Node("druid_natures_boon", "Дар природы", "Регенерация I", 1),
                    new Node("druid_living_bark", "Живая кора", "Сопротивление I", 5),
                    new Node("druid_ancient_roots", "Древние корни", "Сопротивление II", 10),
                    new Node("druid_beast_stride", "Звериный шаг", "Прыгучесть I", 15),
                    new Node("druid_wild_leap", "Дикий прыжок", "Прыгучесть II", 1),
                    new Node("druid_windleaf", "Лист на ветру", "Замедленное падение", 5),
                    new Node("druid_deep_roots", "Глубокие корни", "Подводное дыхание", 10),
                    new Node("druid_river_soul", "Душа реки", "Подводная ловкость", 15),
                    new Node("druid_moon_eyes", "Лунное зрение", "Ночное зрение", 1),
                    new Node("druid_green_heart", "Зелёное сердце", "Регенерация II", 5),
                    new Node("druid_stone_blood", "Кровь камня", "Сопротивление II", 10),
                    new Node("druid_natures_wrath", "Гнев природы", "Сила I", 15)
            );
            default -> List.of();
        };
    }
    record Node(String id, String name, String effect, int requiredLevel) { }
    private SkillTreeData() { }
}
