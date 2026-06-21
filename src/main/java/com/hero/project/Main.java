package com.hero.project;

import com.hero.project.entity.*;
import com.hero.project.service.BusinessQueryService;
import com.hero.project.service.CRUD.*;
import com.hero.project.util.DataSeeder;
import com.hero.project.util.HibernateUtil;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final HeroCRUDService heroService = new HeroCRUDService();
    private static final EpicFightCRUDService fightService = new EpicFightCRUDService();
    private static final SuperPowersCRUDService powerService = new SuperPowersCRUDService();
    private static final HeadquartersCRUDService headquartersService = new HeadquartersCRUDService();
    private static final TeamCRUDService teamService = new TeamCRUDService();

    // Бизнес-запросы
    private static final BusinessQueryService businessService = new BusinessQueryService();

    public static void main(String[] args) {
        // Проверка подключения
        testConnection();

        DataSeeder.seed();

        boolean exit = false;
        while (!exit) {
            printMainMenu();
            int choice = readInt("Выберите пункт: ");
            switch (choice) {
                case 1 -> heroMenu();
                case 2 -> fightMenu();
                case 3 -> powerMenu();
                case 4 -> headquartersMenu();
                case 5 -> teamMenu();
                case 6 -> businessMenu();
                case 0 -> {
                    exit = true;
                    System.out.println("Завершение работы...");
                }
                default -> System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }

        // Закрыла ресурсы
        heroService.close();
        fightService.close();
        powerService.close();
        headquartersService.close();
        teamService.close();
        HibernateUtil.close();
        scanner.close();
    }

    private static void testConnection() {
        System.out.println("Проверка подключения к базе данных...");
        try (var em = HibernateUtil.createEntityManager()) {
            Integer result = (Integer) em.createNativeQuery("SELECT 1").getSingleResult();
            System.out.println("✅ Подключение успешно! Результат: " + result);
        } catch (Exception e) {
            System.err.println("❌ Ошибка подключения:");
            e.printStackTrace();
        }
        System.out.println();
    }

    private static void printMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         ГЛАВНОЕ МЕНЮ         ");
        System.out.println("=".repeat(50));
        System.out.println("1. Работа с Героями");
        System.out.println("2. Работа с Эпическими битвами");
        System.out.println("3. Работа с Суперсилами");
        System.out.println("4. Работа с Штаб-квартирами");
        System.out.println("5. Работа с Командами");
        System.out.println("6. Бизнес-запросы");
        System.out.println("0. Выход");
        System.out.println("=".repeat(50));
    }

    // меню героев
    private static void heroMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Герои ---");
            System.out.println("1. Показать всех героев");
            System.out.println("2. Найти героя по ID");
            System.out.println("3. Найти героя по имени (все детали)");
            System.out.println("4. Найти героев по роли (Герой/Злодей)");
            System.out.println("5. Найти героев по команде (ID команды)");
            System.out.println("6. Найти героев по суперсиле (ID силы)");
            System.out.println("7. Создать нового героя");
            System.out.println("8. Обновить героя");
            System.out.println("9. Удалить героя по ID");
            System.out.println("10. Количество героев");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> printHeroes(heroService.getAllHeroes());
                case 2 -> {
                    int id = readInt("Введите ID героя: ");
                    heroService.findById(id).ifPresentOrElse(
                            System.out::println,
                            () -> System.out.println("Герой с ID " + id + " не найден.")
                    );
                }
                case 3 -> {
                    String name = readString("Введите имя героя: ");
                    heroService.findByNameWithAllDetails(name).ifPresentOrElse(
                            h -> {
                                System.out.println("Имя: " + h.getName());
                                System.out.println("Настоящее имя: " + h.getRealPerson());
                                System.out.println("Роль: " + h.getRoleHero());
                                System.out.println("Роль в команде: " + (h.getRoleMemberInTeam() != null ? h.getRoleMemberInTeam() : "—"));
                                System.out.println("Враг: " + (h.getEnemy() != null ? h.getEnemy().getName() : "—"));
                                System.out.println("Штаб-квартира: " + (h.getHeadquarters() != null ? h.getHeadquarters().getNameHeadquarters() : "—"));
                                System.out.println("Команда: " + (h.getTeam() != null ? h.getTeam().getNameTeam() : "—"));
                                System.out.println("Суперсилы: " + h.getSuperPowers().stream().map(SuperPowers::getNamePower).reduce((a,b) -> a + ", " + b).orElse("—"));
                                System.out.println("Битвы: " + h.getFights().stream().map(EpicFight::getName).reduce((a,b) -> a + ", " + b).orElse("—"));
                            },
                            () -> System.out.println("Герой с именем '" + name + "' не найден.")
                    );
                }
                case 4 -> {
                    String role = readString("Введите роль (Герой/Злодей): ");
                    printHeroes(heroService.findByRole(role));
                }
                case 5 -> {
                    int teamId = readInt("Введите ID команды: ");
                    printHeroes(heroService.findByTeamId(teamId));
                }
                case 6 -> {
                    int powerId = readInt("Введите ID суперсилы: ");
                    printHeroes(heroService.findHeroesWithSuperPower(powerId));
                }
                case 7 -> createHero();
                case 8 -> updateHero();
                case 9 -> {
                    int id = readInt("Введите ID героя для удаления: ");
                    boolean deleted = heroService.deleteById(id);
                    System.out.println(deleted ? "✅ Герой удалён" : "Герой не найден");
                }
                case 10 -> System.out.println("Всего героев: " + heroService.count());
                case 0 -> back = true;
                default -> System.out.println("Неверный ввод.");
            }
        }
    }

    private static void createHero() {
        System.out.println("Введите данные героя:");
        String name = readString("Имя: ");
        String realPerson = readString("Настоящее имя: ");
        String roleHero = readString("Роль (Герой/Злодей): ");
        String roleMember = readString("Роль в команде (лидер/участник и т.п., необязательно): ");
        Integer enemyId = readInt("ID врага (0 – нет): ");
        Integer hqId = readInt("ID штаб-квартиры (0 – нет): ");
        Integer teamId = readInt("ID команды (0 – нет): ");

        Hero hero = new Hero();
        hero.setName(name);
        hero.setRealPerson(realPerson);
        hero.setRoleHero(roleHero);
        hero.setRoleMemberInTeam(roleMember.isEmpty() ? null : roleMember);

        if (enemyId != null && enemyId > 0) {
            hero.setEnemy(heroService.findById(enemyId).orElse(null));
        }
        if (hqId != null && hqId > 0) {
            hero.setHeadquarters(headquartersService.findById(hqId).orElse(null));
        }
        if (teamId != null && teamId > 0) {
            hero.setTeam(teamService.findById(teamId).orElse(null));
        }

        try {
            Hero saved = heroService.save(hero);
            System.out.println("✅ Герой создан: " + saved);
        } catch (Exception e) {
            System.err.println("❌ Ошибка: " + e.getMessage());
        }
    }

    private static void updateHero() {
        int id = readInt("Введите ID героя для обновления: ");
        Optional<Hero> opt = heroService.findById(id);
        if (opt.isEmpty()) {
            System.out.println("Герой не найден");
            return;
        }
        Hero hero = opt.get();
        System.out.println("Текущие данные: " + hero);
        String newName = readString("Новое имя (оставьте пустым для пропуска): ");
        if (!newName.isEmpty()) hero.setName(newName);
        String newRealPerson = readString("Новое настоящее имя (оставьте пустым): ");
        if (!newRealPerson.isEmpty()) hero.setRealPerson(newRealPerson);
        String newRole = readString("Новая роль (Герой/Злодей, оставьте пустым): ");
        if (!newRole.isEmpty()) hero.setRoleHero(newRole);
        String newRoleMember = readString("Новая роль в команде (оставьте пустым): ");
        if (!newRoleMember.isEmpty()) hero.setRoleMemberInTeam(newRoleMember);
        int enemyId = readInt("Введите ID врага (0 – нет): ");
        if (enemyId > 0) hero.setEnemy(heroService.findById(enemyId).orElse(null));
        else hero.setEnemy(null);
        int hqId = readInt("Введите ID штаб-квартиры (0 – нет): ");
        if (hqId > 0) hero.setHeadquarters(headquartersService.findById(hqId).orElse(null));
        else hero.setHeadquarters(null);
        int teamId = readInt("Введите ID команды (0 – нет): ");
        if (teamId > 0) hero.setTeam(teamService.findById(teamId).orElse(null));
        else hero.setTeam(null);

        try {
            Hero updated = heroService.update(hero);
            System.out.println("✅ Герой обновлён: " + updated);
        } catch (Exception e) {
            System.err.println("❌ Ошибка: " + e.getMessage());
        }
    }

    private static void printHeroes(List<Hero> heroes) {
        if (heroes.isEmpty()) {
            System.out.println("Список героев пуст.");
            return;
        }
        System.out.printf("%-5s %-20s %-20s %-15s%n", "ID", "Имя", "Настоящее имя", "Роль");
        for (Hero h : heroes) {
            System.out.printf("%-5d %-20s %-20s %-15s%n",
                    h.getId(), h.getName(), h.getRealPerson(), h.getRoleHero());
        }
    }

    //меню битв
    private static void fightMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Эпические битвы ---");
            System.out.println("1. Показать все битвы");
            System.out.println("2. Найти битву по ID");
            System.out.println("3. Найти битву по названию (с героями)");
            System.out.println("4. Найти битву по дате");
            System.out.println("5. Найти битвы с участием героя (ID героя)");
            System.out.println("6. Показать все битвы с героями (JOIN FETCH)");
            System.out.println("7. Создать битву");
            System.out.println("8. Обновить битву");
            System.out.println("9. Удалить битву по ID");
            System.out.println("10. Количество битв");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> printFights(fightService.getAllFights());
                case 2 -> {
                    int id = readInt("Введите ID битвы: ");
                    fightService.findById(id).ifPresentOrElse(
                            System.out::println,
                            () -> System.out.println("Битва с ID " + id + " не найдена.")
                    );
                }
                case 3 -> {
                    String name = readString("Введите название битвы: ");
                    fightService.findByNameWithHeroes(name).ifPresentOrElse(
                            f -> {
                                System.out.println(f);
                                System.out.println("Участники: " + f.getHeroes().stream().map(Hero::getName).reduce((a,b)->a+", "+b).orElse("—"));
                            },
                            () -> System.out.println("Битва с названием '" + name + "' не найдена.")
                    );
                }
                case 4 -> {
                    LocalDate date = readDate("Введите дату (ГГГГ-ММ-ДД): ");
                    fightService.findByDate(date).ifPresentOrElse(
                            System.out::println,
                            () -> System.out.println("Битва с датой " + date + " не найдена.")
                    );
                }
                case 5 -> {
                    int heroId = readInt("Введите ID героя: ");
                    printFights(fightService.findFightsWithHero(heroId));
                }
                case 6 -> printFights(fightService.findAllWithHeroes());
                case 7 -> createFight();
                case 8 -> updateFight();
                case 9 -> {
                    int id = readInt("Введите ID битвы для удаления: ");
                    boolean deleted = fightService.deleteById(id);
                    System.out.println(deleted ? "✅ Битва удалена" : "Битва не найдена");
                }
                case 10 -> System.out.println("Всего битв: " + fightService.count());
                case 0 -> back = true;
                default -> System.out.println("Неверный ввод.");
            }
        }
    }

    private static void createFight() {
        System.out.println("Введите данные битвы:");
        String name = readString("Название: ");
        LocalDate date = readDate("Дата (ГГГГ-ММ-ДД): ");
        String place = readString("Место: ");
        String result = readString("Результат (Победа светлой стороны/Победа сил зла/Ничья): ");
        EpicFight fight = new EpicFight(name, date, place, result);
        try {
            EpicFight saved = fightService.save(fight);
            System.out.println("✅ Битва создана: " + saved);
        } catch (Exception e) {
            System.err.println("❌ Ошибка: " + e.getMessage());
        }
    }

    private static void updateFight() {
        int id = readInt("Введите ID битвы: ");
        Optional<EpicFight> opt = fightService.findById(id);
        if (opt.isEmpty()) {
            System.out.println("Битва не найдена");
            return;
        }
        EpicFight fight = opt.get();
        System.out.println("Текущие данные: " + fight);
        String newName = readString("Новое название (оставьте пустым): ");
        if (!newName.isEmpty()) fight.setName(newName);
        LocalDate newDate = readDateOptional("Новая дата (оставьте пустым): ");
        if (newDate != null) fight.setDateFight(newDate);
        String newPlace = readString("Новое место (оставьте пустым): ");
        if (!newPlace.isEmpty()) fight.setPlace(newPlace);
        String newResult = readString("Новый результат (оставьте пустым): ");
        if (!newResult.isEmpty()) fight.setResultFight(newResult);
        try {
            EpicFight updated = fightService.update(fight);
            System.out.println("✅ Битва обновлена: " + updated);
        } catch (Exception e) {
            System.err.println("❌ Ошибка: " + e.getMessage());
        }
    }

    private static void printFights(List<EpicFight> fights) {
        if (fights.isEmpty()) {
            System.out.println("Список битв пуст.");
            return;
        }
        System.out.printf("%-5s %-25s %-12s %-20s %-20s%n", "ID", "Название", "Дата", "Место", "Результат");
        for (EpicFight f : fights) {
            System.out.printf("%-5d %-25s %-12s %-20s %-20s%n",
                    f.getId(), f.getName(), f.getDateFight(), f.getPlace(), f.getResultFight());
        }
    }

    // меню супер сил
    private static void powerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Суперсилы ---");
            System.out.println("1. Показать все суперсилы");
            System.out.println("2. Найти суперсилу по ID");
            System.out.println("3. Найти суперсилу по названию");
            System.out.println("4. Показать все суперсилы с владельцами (JOIN FETCH)");
            System.out.println("5. Создать суперсилу");
            System.out.println("6. Обновить суперсилу");
            System.out.println("7. Удалить суперсилу по ID");
            System.out.println("8. Количество суперсил");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> printPowers(powerService.getAllPowers());
                case 2 -> {
                    int id = readInt("Введите ID суперсилы: ");
                    powerService.findById(id).ifPresentOrElse(
                            System.out::println,
                            () -> System.out.println("Суперсила с ID " + id + " не найдена.")
                    );
                }
                case 3 -> {
                    String name = readString("Введите название суперсилы: ");
                    powerService.findByNamePower(name).ifPresentOrElse(
                            p -> {
                                System.out.println(p);
                                System.out.println("Владельцы: " + p.getHeroes().stream().map(Hero::getName).reduce((a,b)->a+", "+b).orElse("—"));
                            },
                            () -> System.out.println("Суперсила с названием '" + name + "' не найдена.")
                    );
                }
                case 4 -> printPowers(powerService.findAllWithHero());
                case 5 -> {
                    String name = readString("Название силы: ");
                    String description = readString("Описание (необязательно): ");
                    SuperPowers power = new SuperPowers(name, description.isEmpty() ? null : description);
                    try {
                        SuperPowers saved = powerService.save(power);
                        System.out.println("✅ Суперсила создана: " + saved);
                    } catch (Exception e) {
                        System.err.println("❌ Ошибка: " + e.getMessage());
                    }
                }
                case 6 -> {
                    int id = readInt("Введите ID суперсилы: ");
                    Optional<SuperPowers> opt = powerService.findById(id);
                    if (opt.isEmpty()) {
                        System.out.println("Суперсила не найдена");
                        return;
                    }
                    SuperPowers power = opt.get();
                    System.out.println("Текущие данные: " + power);
                    String newName = readString("Новое название (оставьте пустым): ");
                    if (!newName.isEmpty()) power.setNamePower(newName);
                    String newDesc = readString("Новое описание (оставьте пустым): ");
                    if (!newDesc.isEmpty()) power.setDescription(newDesc);
                    try {
                        SuperPowers updated = powerService.update(power);
                        System.out.println("✅ Суперсила обновлена: " + updated);
                    } catch (Exception e) {
                        System.err.println("❌ Ошибка: " + e.getMessage());
                    }
                }
                case 7 -> {
                    int id = readInt("Введите ID суперсилы для удаления: ");
                    boolean deleted = powerService.deleteById(id);
                    System.out.println(deleted ? "✅ Суперсила удалена" : "Суперсила не найдена");
                }
                case 8 -> System.out.println("Всего суперсил: " + powerService.count());
                case 0 -> back = true;
                default -> System.out.println("Неверный ввод.");
            }
        }
    }

    private static void printPowers(List<SuperPowers> powers) {
        if (powers.isEmpty()) {
            System.out.println("Список суперсил пуст.");
            return;
        }
        System.out.printf("%-5s %-25s%n", "ID", "Название");
        for (SuperPowers p : powers) {
            System.out.printf("%-5d %-25s%n", p.getId(), p.getNamePower());
        }
    }

    // меню квартир
    private static void headquartersMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Штаб-квартиры ---");
            System.out.println("1. Показать все штаб-квартиры");
            System.out.println("2. Найти по ID");
            System.out.println("3. Найти по названию (с героем)");
            System.out.println("4. Найти по типу (Герой/Злодей)");
            System.out.println("5. Найти по уровню безопасности");
            System.out.println("6. Создать штаб-квартиру");
            System.out.println("7. Обновить штаб-квартиру");
            System.out.println("8. Удалить штаб-квартиру по ID");
            System.out.println("9. Количество штаб-квартир");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> printHeadquarters(headquartersService.getAllHeadquarters());
                case 2 -> {
                    int id = readInt("Введите ID штаб-квартиры: ");
                    headquartersService.findById(id).ifPresentOrElse(
                            System.out::println,
                            () -> System.out.println("Штаб-квартира с ID " + id + " не найдена.")
                    );
                }
                case 3 -> {
                    String name = readString("Введите название штаб-квартиры: ");
                    headquartersService.findByNameWithHero(name).ifPresentOrElse(
                            hq -> {
                                System.out.println(hq);
                                System.out.println("Владелец: " + (hq.getHero() != null ? hq.getHero().getName() : "—"));
                            },
                            () -> System.out.println("Штаб-квартира с названием '" + name + "' не найдена.")
                    );
                }
                case 4 -> {
                    String type = readString("Введите тип (Герой/Злодей): ");
                    printHeadquarters(headquartersService.findByType(type));
                }
                case 5 -> {
                    String level = readString("Введите уровень безопасности (Низкий/Средний/Высокий): ");
                    printHeadquarters(headquartersService.findBySecurityLevel(level));
                }
                case 6 -> {
                    String nameHQ = readString("Название штаб-квартиры: ");
                    String type = readString("Тип (Герой/Злодей): ");
                    String address = readString("Адрес: ");
                    String secLevel = readString("Уровень безопасности (Низкий/Средний/Высокий): ");
                    Headquarters hq = new Headquarters(nameHQ, type, address, secLevel);
                    try {
                        Headquarters saved = headquartersService.save(hq);
                        System.out.println("✅ Штаб-квартира создана: " + saved);
                    } catch (Exception e) {
                        System.err.println("❌ Ошибка: " + e.getMessage());
                    }
                }
                case 7 -> {
                    int id = readInt("Введите ID штаб-квартиры: ");
                    Optional<Headquarters> opt = headquartersService.findById(id);
                    if (opt.isEmpty()) {
                        System.out.println("Штаб-квартира не найдена");
                        return;
                    }
                    Headquarters hq = opt.get();
                    System.out.println("Текущие данные: " + hq);
                    String newName = readString("Новое название (оставьте пустым): ");
                    if (!newName.isEmpty()) hq.setNameHeadquarters(newName);
                    String newType = readString("Новый тип (оставьте пустым): ");
                    if (!newType.isEmpty()) hq.setTypeHq(newType);
                    String newAddress = readString("Новый адрес (оставьте пустым): ");
                    if (!newAddress.isEmpty()) hq.setAddress(newAddress);
                    String newSecLevel = readString("Новый уровень безопасности (оставьте пустым): ");
                    if (!newSecLevel.isEmpty()) hq.setSecurityLevel(newSecLevel);
                    try {
                        Headquarters updated = headquartersService.update(hq);
                        System.out.println("✅ Штаб-квартира обновлена: " + updated);
                    } catch (Exception e) {
                        System.err.println("❌ Ошибка: " + e.getMessage());
                    }
                }
                case 8 -> {
                    int id = readInt("Введите ID штаб-квартиры для удаления: ");
                    boolean deleted = headquartersService.deleteById(id);
                    System.out.println(deleted ? "✅ Штаб-квартира удалена" : "Штаб-квартира не найдена");
                }
                case 9 -> System.out.println("Всего штаб-квартир: " + headquartersService.count());
                case 0 -> back = true;
                default -> System.out.println("Неверный ввод.");
            }
        }
    }

    private static void printHeadquarters(List<Headquarters> list) {
        if (list.isEmpty()) {
            System.out.println("Список штаб-квартир пуст.");
            return;
        }
        System.out.printf("%-5s %-25s %-15s %-25s %-15s%n", "ID", "Название", "Тип", "Адрес", "Уровень");
        for (Headquarters hq : list) {
            System.out.printf("%-5d %-25s %-15s %-25s %-15s%n",
                    hq.getId(), hq.getNameHeadquarters(), hq.getTypeHq(), hq.getAddress(), hq.getSecurityLevel());
        }
    }

    // меню команд
    private static void teamMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Команды ---");
            System.out.println("1. Показать все команды");
            System.out.println("2. Найти по ID");
            System.out.println("3. Найти по названию (с героями)");
            System.out.println("4. Показать все команды с героями (JOIN FETCH)");
            System.out.println("5. Создать команду");
            System.out.println("6. Обновить команду");
            System.out.println("7. Удалить команду по ID");
            System.out.println("8. Количество команд");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> printTeams(teamService.getAllTeams());
                case 2 -> {
                    int id = readInt("Введите ID команды: ");
                    teamService.findById(id).ifPresentOrElse(
                            System.out::println,
                            () -> System.out.println("Команда с ID " + id + " не найдена.")
                    );
                }
                case 3 -> {
                    String name = readString("Введите название команды: ");
                    teamService.findByName(name).ifPresentOrElse(
                            t -> {
                                System.out.println(t);
                                System.out.println("Участники: " + t.getHeroes().stream().map(Hero::getName).reduce((a,b)->a+", "+b).orElse("—"));
                            },
                            () -> System.out.println("Команда с названием '" + name + "' не найдена.")
                    );
                }
                case 4 -> printTeams(teamService.findAllWithMember());
                case 5 -> {
                    String name = readString("Название команды: ");
                    String type = readString("Тип (Герои/Злодеи/Нейтралы): ");
                    Team team = new Team(name, type);
                    try {
                        Team saved = teamService.save(team);
                        System.out.println("✅ Команда создана: " + saved);
                    } catch (Exception e) {
                        System.err.println("❌ Ошибка: " + e.getMessage());
                    }
                }
                case 6 -> {
                    int id = readInt("Введите ID команды: ");
                    Optional<Team> opt = teamService.findById(id);
                    if (opt.isEmpty()) {
                        System.out.println("Команда не найдена");
                        return;
                    }
                    Team team = opt.get();
                    System.out.println("Текущие данные: " + team);
                    String newName = readString("Новое название (оставьте пустым): ");
                    if (!newName.isEmpty()) team.setNameTeam(newName);
                    String newType = readString("Новый тип (оставьте пустым): ");
                    if (!newType.isEmpty()) team.setTypeTeam(newType);
                    try {
                        Team updated = teamService.update(team);
                        System.out.println("✅ Команда обновлена: " + updated);
                    } catch (Exception e) {
                        System.err.println("❌ Ошибка: " + e.getMessage());
                    }
                }
                case 7 -> {
                    int id = readInt("Введите ID команды для удаления: ");
                    boolean deleted = teamService.deleteById(id);
                    System.out.println(deleted ? "✅ Команда удалена" : "Команда не найдена");
                }
                case 8 -> System.out.println("Всего команд: " + teamService.count());
                case 0 -> back = true;
                default -> System.out.println("Неверный ввод.");
            }
        }
    }

    private static void printTeams(List<Team> teams) {
        if (teams.isEmpty()) {
            System.out.println("Список команд пуст.");
            return;
        }
        System.out.printf("%-5s %-25s %-15s%n", "ID", "Название", "Тип");
        for (Team t : teams) {
            System.out.printf("%-5d %-25s %-15s%n", t.getId(), t.getNameTeam(), t.getTypeTeam());
        }
    }

    //бизнес-запросы
    private static void businessMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Бизнес-запросы ---");
            System.out.println("1. Топ-3 героя по количеству битв");
            System.out.println("2. Герои и их команды (по типу команды)");
            System.out.println("3. Вся информация о герое (по ID)");
            System.out.println("4. Команды с количеством героев");
            System.out.println("5. Популярность суперсил (количество владельцев)");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> businessService.top3HeroByBattles();
                case 2 -> {
                    String type = readString("Введите тип команды (Герои/Злодеи/Нейтралы): ");
                    businessService.allHeroAndTeam(type);
                }
                case 3 -> {
                    int id = readInt("Введите ID героя: ");
                    businessService.allInformationAboutHero(id);
                }
                case 4 -> businessService.allTeamWithCountHero();
                case 5 -> businessService.superPowersPopularity();
                case 0 -> back = true;
                default -> System.out.println("Неверный ввод.");
            }
        }
    }

    //
    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Ошибка: введите число: ");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return val;
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            String input = readString(prompt);
            try {
                return LocalDate.parse(input);
            } catch (Exception e) {
                System.out.print("Неверный формат даты. Введите в формате ГГГГ-ММ-ДД: ");
            }
        }
    }

    // Вспомогательный метод для необязательной даты (пустая строка -> null)
    private static LocalDate readDateOptional(String prompt) {
        String input = readString(prompt);
        if (input.isEmpty()) return null;
        try {
            return LocalDate.parse(input);
        } catch (Exception e) {
            System.out.println("Неверный формат, пропускаем.");
            return null;
        }
    }
}