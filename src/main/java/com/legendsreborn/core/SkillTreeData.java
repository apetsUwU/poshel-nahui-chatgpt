package com.legendsreborn.core;

import java.util.List;

/** Display metadata for all 72 unique talent nodes. */
final class SkillTreeData {
    static List<Node> nodes(String id) {
        return switch (id) {
            case "warrior" -> List.of(
                    new Node("warrior_iron_skin", "Каменная кожа", "Сопротивление I", 1, "Снижает получаемый урон благодаря закалённой коже.", "warrior_iron_skin"),
                    new Node("warrior_fortress", "Крепость", "Сопротивление II", 5, "Эффективность всех надетых частей брони повышается на 20%.", "warrior_fortress"),
                    new Node("warrior_fire_ward", "Закалённый в огне", "Огнестойкость", 10, "Даёт постоянную защиту от огня и лавы.", "warrior_fire_ward"),
                    new Node("warrior_last_stand", "Последний рубеж", "Регенерация I", 15, "Сопротивление отбрасыванию увеличивается на 35% — тяжёлые удары меньше сдвигают тебя.", "warrior_last_stand"),
                    new Node("warrior_heavy_blow", "Закалённый дух", "Регенерация I", 1, "Постепенно восстанавливает здоровье даже после долгого путешествия.", "warrior_heavy_blow"),
                    new Node("warrior_berserker", "Ярость берсерка", "Скорость II", 5, "Даёт Скорость II и помогает быстрее менять позицию.", "warrior_berserker"),
                    new Node("warrior_warlord", "Полководец", "Сопротивление II", 10, "Даёт Сопротивление II и уменьшает получаемый урон.", "warrior_warlord"),
                    new Node("warrior_colossus", "Гигант", "Доп. здоровье I", 15, "Увеличивает максимальное здоровье на 4 единицы.", "warrior_colossus"),
                    new Node("warrior_battle_focus", "Боевой азарт", "Скорость I", 1, "Повышает скорость передвижения.", "warrior_battle_focus"),
                    new Node("warrior_charge", "Стремительный натиск", "Скорость II", 5, "Дополнительно усиливает скорость передвижения.", "warrior_charge"),
                    new Node("warrior_spring", "Стальная поступь", "Прыгучесть II", 10, "Увеличивает высоту прыжка.", "warrior_spring"),
                    new Node("warrior_storm", "Буря клинков", "Скорость III", 15, "Повышает скорость атаки и помогает чаще наносить удары.", "warrior_storm")
            );,
            case "archer" -> List.of(
                    new Node("archer_quick_step", "Лёгкий шаг", "Скорость I", 1, "Повышает скорость передвижения.", "archer_quick_step"),
                    new Node("archer_falcon_stride", "Шаг сокола", "Скорость II", 5, "Ещё сильнее ускоряет передвижение.", "archer_falcon_stride"),
                    new Node("archer_windrunner", "Ветророждённый", "Скорость III", 10, "Значительно повышает скорость передвижения.", "archer_windrunner"),
                    new Node("archer_soft_landing", "Перо ветра", "Замедленное падение", 15, "Снижает скорость падения и защищает от падения с высоты.", "archer_soft_landing"),
                    new Node("archer_eagle_vitality", "Орлиная выносливость", "Прыгучесть I", 1, "Увеличивает высоту прыжка.", "archer_eagle_vitality"),
                    new Node("archer_high_ground", "Высота — преимущество", "Прыгучесть II", 5, "Усиливает прыжок.", "archer_high_ground"),
                    new Node("archer_skybound", "Покоритель высот", "Прыгучесть III", 10, "Позволяет прыгать значительно выше.", "archer_skybound"),
                    new Node("archer_fieldcraft", "Полевое чутьё", "Ночное зрение", 15, "Даёт ночное зрение.", "archer_fieldcraft"),
                    new Node("archer_true_sight", "Зоркий глаз", "Удача I", 1, "Повышает удачу при исследовании мира.", "archer_true_sight"),
                    new Node("archer_hunters_instinct", "Инстинкт охотника", "Удача II", 5, "Сильнее повышает удачу.", "archer_hunters_instinct"),
                    new Node("archer_pathfinder", "Следопыт", "Ночное зрение", 10, "Даёт ночное зрение для исследования тёмных мест.", "archer_pathfinder"),
                    new Node("archer_stillwater", "Тихая вода", "Подводное дыхание", 15, "Позволяет дольше находиться под водой.", "archer_stillwater")
            );,
            case "mage" -> List.of(
                    new Node("mage_arcane_guard", "Чародейская защита", "Сопротивление I", 1, "Снижает входящий урон.", "mage_arcane_guard"),
                    new Node("mage_prismatic_ward", "Призматический щит", "Сопротивление II", 5, "Усиливает магическую защиту и снижает входящий урон.", "mage_prismatic_ward"),
                    new Node("mage_mana_barrier", "Барьер маны", "Поглощение I", 10, "Периодически даёт дополнительный слой поглощающих сердец.", "mage_mana_barrier"),
                    new Node("mage_spell_shield", "Щит заклинателя", "Сопротивление II", 15, "Увеличивает стойкость брони на 2.", "mage_spell_shield"),
                    new Node("mage_scorch_mastery", "Повелитель жара", "Огнестойкость", 1, "Даёт защиту от огня и лавы.", "mage_scorch_mastery"),
                    new Node("mage_phoenix_heart", "Сердце феникса", "Регенерация I", 5, "Постепенно восстанавливает здоровье.", "mage_phoenix_heart"),
                    new Node("mage_mana_flow", "Поток маны", "Регенерация I", 10, "Усиливает восстановление здоровья.", "mage_mana_flow"),
                    new Node("mage_arcane_haste", "Чародейская быстрота", "Спешка I", 15, "Повышает скорость добычи блоков.", "mage_arcane_haste"),
                    new Node("mage_spellweaver", "Ткач заклинаний", "Удача II", 1, "Повышает удачу.", "mage_spellweaver"),
                    new Node("mage_astral_focus", "Астральный фокус", "Ночное зрение", 5, "Даёт ночное зрение.", "mage_astral_focus"),
                    new Node("mage_gravity_bend", "Искажение гравитации", "Замедленное падение", 10, "Замедляет падение.", "mage_gravity_bend"),
                    new Node("mage_overcharge", "Перегрузка", "Доп. здоровье II", 15, "Увеличивает максимальное здоровье на 8 единиц.", "mage_overcharge")
            );,
            case "assassin" -> List.of(
                    new Node("assassin_swift_reflex", "Быстрые рефлексы", "Скорость II", 1, "Повышает скорость передвижения и помогает быстро менять позицию.", "assassin_swift_reflex"),
                    new Node("assassin_shadowstep", "Шаг из тени", "Скорость III", 5, "Ещё сильнее ускоряет передвижение.", "assassin_shadowstep"),
                    new Node("assassin_phantom", "Фантом", "Невидимость", 10, "Даёт невидимость. Полная экипировка при этом всё ещё может выдать твоё присутствие.", "assassin_phantom"),
                    new Node("assassin_shadow_sense", "Чувство тени", "Ночное зрение", 15, "Позволяет лучше видеть в темноте.", "assassin_shadow_sense"),
                    new Node("assassin_deadly_aim", "Теневой шаг", "Скорость I", 1, "Даёт Скорость I и позволяет быстрее перемещаться по опасным местам.", "assassin_deadly_aim"),
                    new Node("assassin_executioner", "Палач", "Скорость II", 5, "Даёт Скорость II и помогает быстрее менять позицию.", "assassin_executioner"),
                    new Node("assassin_second_breath", "Второе дыхание", "Регенерация I", 10, "Постепенно восстанавливает здоровье.", "assassin_second_breath"),
                    new Node("assassin_smoke_body", "Дымчатая поступь", "Замедленное падение", 15, "Замедляет падение и помогает безопасно уходить с высоты.", "assassin_smoke_body"),
                    new Node("assassin_lucky_strike", "Удачный удар", "Удача I", 1, "Повышает удачу при поиске добычи.", "assassin_lucky_strike"),
                    new Node("assassin_dark_hunger", "Тёмная жажда", "Регенерация II", 5, "Усиливает восстановление здоровья.", "assassin_dark_hunger"),
                    new Node("assassin_veil", "Покров ночи", "Невидимость", 10, "Даёт невидимость и ночное зрение.", "assassin_veil"),
                    new Node("assassin_blitz", "Молниеносный выпад", "Скорость III", 15, "Сильно повышает скорость передвижения.", "assassin_blitz")
            );,
            case "paladin" -> List.of(
                    new Node("paladin_aegis", "Эгида", "Сопротивление I", 1, "Снижает входящий урон.", "paladin_aegis"),
                    new Node("paladin_bulwark", "Оплот", "Сопротивление II", 5, "Повышает эффективность брони на 20%.", "paladin_bulwark"),
                    new Node("paladin_sanctuary", "Святилище", "Регенерация I", 10, "Постепенно восстанавливает здоровье.", "paladin_sanctuary"),
                    new Node("paladin_divine_guard", "Божественная защита", "Поглощение I", 15, "Увеличивает прочность защиты: +3 к стойкости брони.", "paladin_divine_guard"),
                    new Node("paladin_vanguard", "Светлая клятва", "Регенерация I", 1, "Постепенно восстанавливает здоровье и помогает держаться в долгом бою.", "paladin_vanguard"),
                    new Node("paladin_crusader", "Крестоносец", "Регенерация I", 5, "Постепенно восстанавливает здоровье.", "paladin_crusader"),
                    new Node("paladin_sunfire", "Солнечный свет", "Огнестойкость", 10, "Даёт защиту от огня и лавы.", "paladin_sunfire"),
                    new Node("paladin_radiance", "Сияние", "Регенерация II", 15, "Значительно усиливает восстановление здоровья.", "paladin_radiance"),
                    new Node("paladin_unbroken_oath", "Нерушимая клятва", "Доп. здоровье I", 1, "Сопротивление отбрасыванию увеличивается на 35%.", "paladin_unbroken_oath"),
                    new Node("paladin_judgement", "Правосудие", "Сопротивление II", 5, "Значительно усиливает сопротивление входящему урону.", "paladin_judgement"),
                    new Node("paladin_hallowed_ground", "Святая земля", "Сопротивление II", 10, "Дополнительно повышает эффективность брони.", "paladin_hallowed_ground"),
                    new Node("paladin_martyr", "Мученик", "Регенерация III", 15, "Сильно ускоряет восстановление здоровья.", "paladin_martyr")
            );,
            case "druid" -> List.of(
                    new Node("druid_natures_boon", "Дар природы", "Регенерация I", 1, "Постепенно восстанавливает здоровье.", "druid_natures_boon"),
                    new Node("druid_living_bark", "Живая кора", "Сопротивление I", 5, "Кожа становится крепче и снижает входящий урон.", "druid_living_bark"),
                    new Node("druid_ancient_roots", "Древние корни", "Сопротивление II", 10, "Усиливает природную защиту.", "druid_ancient_roots"),
                    new Node("druid_beast_stride", "Звериный шаг", "Прыгучесть I", 15, "Увеличивает высоту прыжка.", "druid_beast_stride"),
                    new Node("druid_wild_leap", "Дикий прыжок", "Прыгучесть II", 1, "Позволяет прыгать значительно выше.", "druid_wild_leap"),
                    new Node("druid_windleaf", "Лист на ветру", "Замедленное падение", 5, "Замедляет падение.", "druid_windleaf"),
                    new Node("druid_deep_roots", "Глубокие корни", "Подводное дыхание", 10, "Позволяет дольше находиться под водой.", "druid_deep_roots"),
                    new Node("druid_river_soul", "Душа реки", "Подводная ловкость", 15, "Ускоряет плавание.", "druid_river_soul"),
                    new Node("druid_moon_eyes", "Лунное зрение", "Ночное зрение", 1, "Даёт ночное зрение.", "druid_moon_eyes"),
                    new Node("druid_green_heart", "Зелёное сердце", "Регенерация II", 5, "Сильно усиливает восстановление здоровья.", "druid_green_heart"),
                    new Node("druid_stone_blood", "Кровь камня", "Сопротивление II", 10, "Усиливает сопротивление входящему урону.", "druid_stone_blood"),
                    new Node("druid_natures_wrath", "Гнев природы", "Регенерация I", 15, "Усиливает естественное восстановление здоровья.", "druid_natures_wrath")
            );
            default -> List.of();
        };
    }

    record Node(String id, String name, String effect, int requiredLevel, String description, String icon) { }
    private SkillTreeData() { }
}
