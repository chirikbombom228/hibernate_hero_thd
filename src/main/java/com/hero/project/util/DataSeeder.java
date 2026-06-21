package com.hero.project.util;

import com.hero.project.entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public final class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private DataSeeder() {}

    public static void seed() {
        EntityManager em = HibernateUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Long superPowersCount = em.createQuery("SELECT COUNT(s) FROM SuperPowers s", Long.class)
                    .getSingleResult();
            if (superPowersCount > 0) {
                tx.commit();
                log.info("Начальные данные уже есть, заполнение пропущено");
                return;
            }

            // 1. SuperPowers
            List<SuperPowers> superPowers = Arrays.asList(
                    new SuperPowers("Паутина", null),
                    new SuperPowers("Техника боя", null),
                    new SuperPowers("Полет", null),
                    new SuperPowers("Невидимость", null),
                    new SuperPowers("Суперсила", null),
                    new SuperPowers("Телепортация", null),
                    new SuperPowers("Чтение мыслей", null),
                    new SuperPowers("Регенерация", null),
                    new SuperPowers("Гипноз", null),
                    new SuperPowers("Суперскорость", null),
                    new SuperPowers("Магнетизм", null),
                    new SuperPowers("Контроль огня", null),
                    new SuperPowers("Управление растениями", null),
                    new SuperPowers("Сверхзрение", null),
                    new SuperPowers("Невидимость расширенная", null)
            );
            superPowers.forEach(em::persist);

            // 2. Headquarters
            List<Headquarters> headquarters = Arrays.asList(
                    new Headquarters("Геройская штаб-квартира", "Герой", "г. Нью-Йорк, ул.Космонавтов, д.12", "Низкий"),
                    new Headquarters("Злодейская база", "Злодей", "г. Вашингтон, ул. Крутая, д.8", "Средний"),
                    new Headquarters("Готэмский штаб", "Герой", "г. Готэм, ул. Неизвестно, д.6", "Высокий"),
                    new Headquarters("Подземелье метро", "Злодей", "г. Нью-Йорк, подземелья метро", "Средний"),
                    new Headquarters("Пентагон", "Герой", "г. Вашингтон, Пентагон, секретное крыло", "Высокий"),
                    new Headquarters("Штаб Лиги", "Герой", "г. Метрополис, штаб Лиги", "Высокий"),
                    new Headquarters("Химзавод Айсберг", "Злодей", "г. Готэм, Химический завод Айсберг", "Высокий"),
                    new Headquarters("Подземный бункер", "Злодей", "г. Чикаго, подземный бункер", "Средний"),
                    new Headquarters("Пляж Санта-Моника", "Герой", "г. Лос-Анджелес, пляж Санта-Моника", "Низкий"),
                    new Headquarters("Портовые доки", "Злодей", "г. Майами, портовые доки", "Средний"),
                    new Headquarters("Водонапорная башня", "Герой", "г. Чикаго, Старая водонапорная башня", "Средний"),
                    new Headquarters("Бункер Фридрихштрассе", "Злодей", "г. Берлин, бункер Фридрихштрассе", "Высокий"),
                    new Headquarters("Генеральный штаб", "Герой", "г. Токио, Генеральный штаб", "Высокий"),
                    new Headquarters("Катакомбы Колизея", "Злодей", "г. Рим, катакомбы под Колизеем", "Высокий"),
                    new Headquarters("Запретный город", "Герой", "г. Пекин, Запретный город", "Высокий")
            );
            headquarters.forEach(em::persist);

            // 3. EpicFight
            List<EpicFight> epicFights = Arrays.asList(
                    new EpicFight("Эпическая битва 1", LocalDate.of(2022, 10, 13), "г. Нью-Йорк, Центральный парк", "Победа светлой стороны"),
                    new EpicFight("Битва при Белом Доме", LocalDate.of(2023, 8, 12), "г.Вашингтон, Белый Дом", "Победа сил зла"),
                    new EpicFight("Битва на мосту", LocalDate.of(2023, 10, 31), "г. Нью-Йорк, Бруклинский мост", "Победа светлой стороны"),
                    new EpicFight("Схватка в небесах", LocalDate.of(2025, 3, 15), "г. Вашингтон", "Победа светлой стороны"),
                    new EpicFight("Битва за Готэм", LocalDate.of(2024, 1, 22), "г. Готэм, Аркхем", "Победа сил зла"),
                    new EpicFight("Сражение в Асгарде", LocalDate.of(2024, 5, 17), "Асгард, Радужный мост", "Победа светлой стороны"),
                    new EpicFight("Противостояние на крыше", LocalDate.of(2025, 9, 1), "г. Нью-Йорк, небоскрёб", "Ничья"),
                    new EpicFight("Резня в порту", LocalDate.of(2025, 11, 13), "г. Готэм, порт", "Победа сил зла"),
                    new EpicFight("Битва на астероиде", LocalDate.of(2021, 2, 19), "Пояс астероидов", "Победа светлой стороны"),
                    new EpicFight("Дуэль в пустыне", LocalDate.of(2023, 6, 1), "Пустыня Сахара", "Ничья"),
                    new EpicFight("Схватка в джунглях", LocalDate.of(2006, 8, 9), "Амазонка", "Победа светлой стороны"),
                    new EpicFight("Ночь страха", LocalDate.of(2017, 10, 31), "г. Нью-Йорк, центр", "Победа сил зла"),
                    new EpicFight("Падение титанов", LocalDate.of(2018, 1, 12), "г. Вашингтон", "Победа светлой стороны"),
                    new EpicFight("Вторжение", LocalDate.of(2019, 4, 5), "г. Метрополис", "Победа светлой стороны"),
                    new EpicFight("Теневой альянс", LocalDate.of(2020, 7, 20), "г. Лондон", "Ничья")
            );
            epicFights.forEach(em::persist);

            // 4. Team
            Team team1 = new Team("Крутые поцыки", "Герои");
            Team team2 = new Team("Злые ребята", "Злодеи");
            Team team3 = new Team("Лига справедливости", "Герои");
            Team team4 = new Team("Злодейский синдикат", "Злодеи");
            List<Team> teams = Arrays.asList(team1, team2, team3, team4);
            teams.forEach(em::persist);

            // 5. Hero
            List<Hero> heroes = Arrays.asList(
                    new Hero("Человек паук", "Питер Паркер", "Герой", "Обычный участник", null, headquarters.get(0), team1),
                    new Hero("Гоблин", "Норман Осборн", "Злодей", "Создатель", null, headquarters.get(1), team2),
                    new Hero("Бэтмен", "Брюс Уэйн", "Герой", "Создатель", null, headquarters.get(2), team1),
                    new Hero("Женщина Кошка", "Ярослава Речкалова", "Злодей", "Обычный участник", null, null, team2),
                    new Hero("Тор", "Тор Одинсон", "Герой", "Обычный участник", null, headquarters.get(4), team1),
                    new Hero("Локи", "Локи Лафейсон", "Злодей", "Обычный участник", null, headquarters.get(3), team2),
                    new Hero("Супермен", "Кларк Кент", "Герой", "Лидер", null, headquarters.get(5), team3),
                    new Hero("Джокер", "Джек Напье", "Злодей", "Лидер", null, headquarters.get(6), team2),
                    new Hero("Харли Квинн", "Харлин Квинзель", "Злодей", "Обычный участник", null, headquarters.get(7), team2),
                    new Hero("Флэш", "Барри Аллен", "Герой", "Обычный участник", null, headquarters.get(8), team1),
                    new Hero("Зелёная стрела", "Оливер Куин", "Герой", "Стрелок", null, headquarters.get(9), team3),
                    new Hero("Чёрная вдова", "Наташа Романофф", "Герой", "Тактик", null, headquarters.get(10), team3),
                    new Hero("Красный череп", "Иоганн Шмидт", "Злодей", "Лидер", null, headquarters.get(11), team4),
                    new Hero("Шан-Чи", "Шан-Чи", "Герой", "Обычный участник", null, headquarters.get(12), team1),
                    new Hero("Доктор Дум", "Виктор фон Дум", "Злодей", "Учёный", null, headquarters.get(13), team4)
            );
            heroes.forEach(em::persist);
            em.flush();

            // Установка врагов
            Hero spiderMan = heroes.get(0);
            Hero goblin = heroes.get(1);
            Hero batman = heroes.get(2);
            Hero joker = heroes.get(7);
            Hero thor = heroes.get(4);
            Hero loki = heroes.get(5);
            Hero blackWidow = heroes.get(11);
            Hero redSkull = heroes.get(12);
            Hero shangChi = heroes.get(13);
            Hero doctorDoom = heroes.get(14);

            spiderMan.setEnemy(goblin);
            goblin.setEnemy(spiderMan);
            batman.setEnemy(joker);
            joker.setEnemy(batman);
            thor.setEnemy(loki);
            loki.setEnemy(thor);
            blackWidow.setEnemy(redSkull);
            redSkull.setEnemy(blackWidow);
            shangChi.setEnemy(doctorDoom);
            doctorDoom.setEnemy(shangChi);

            List<Hero> toUpdate = Arrays.asList(spiderMan, goblin, batman, joker, thor, loki, blackWidow, redSkull, shangChi, doctorDoom);
            toUpdate.forEach(em::merge);

            // 6. Связи Hero-SuperPowers (have_powers)
            heroes.get(0).getSuperPowers().add(superPowers.get(0)); // Паутина
            heroes.get(1).getSuperPowers().add(superPowers.get(2)); // Полет
            heroes.get(2).getSuperPowers().add(superPowers.get(1)); // Техника боя
            heroes.get(3).getSuperPowers().add(superPowers.get(1)); // Техника боя
            heroes.get(4).getSuperPowers().add(superPowers.get(4)); // Суперсила
            heroes.get(5).getSuperPowers().add(superPowers.get(3)); // Невидимость
            heroes.get(9).getSuperPowers().add(superPowers.get(9)); // Суперскорость
            heroes.get(6).getSuperPowers().add(superPowers.get(4)); // Суперсила
            heroes.get(6).getSuperPowers().add(superPowers.get(2)); // Полет
            heroes.get(7).getSuperPowers().add(superPowers.get(8)); // Гипноз
            heroes.get(7).getSuperPowers().add(superPowers.get(1)); // Техника боя
            heroes.get(8).getSuperPowers().add(superPowers.get(1)); // Техника боя
            heroes.get(10).getSuperPowers().add(superPowers.get(14)); // Невидимость расширенная
            heroes.get(11).getSuperPowers().add(superPowers.get(11)); // Контроль огня
            heroes.get(12).getSuperPowers().add(superPowers.get(13)); // Сверхзрение

            heroes.forEach(em::merge);

            // 7. Связи Hero-EpicFight (fighters)
            epicFights.get(0).addHero(heroes.get(0));
            epicFights.get(0).addHero(heroes.get(1));
            epicFights.get(1).addHero(heroes.get(2));
            epicFights.get(1).addHero(heroes.get(3));
            epicFights.get(3).addHero(heroes.get(4));
            epicFights.get(3).addHero(heroes.get(5));
            epicFights.get(4).addHero(heroes.get(2));
            epicFights.get(4).addHero(heroes.get(7));
            epicFights.get(4).addHero(heroes.get(8));
            epicFights.get(5).addHero(heroes.get(4));
            epicFights.get(5).addHero(heroes.get(5));
            epicFights.get(6).addHero(heroes.get(9));
            epicFights.get(6).addHero(heroes.get(6));
            epicFights.get(7).addHero(heroes.get(10));
            epicFights.get(8).addHero(heroes.get(11));
            epicFights.get(12).addHero(heroes.get(12));

            epicFights.forEach(em::merge);

            tx.commit();
            log.info("Начальные данные для Hibernate demo добавлены");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}
