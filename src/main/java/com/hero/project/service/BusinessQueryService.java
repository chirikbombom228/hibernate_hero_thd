package com.hero.project.service;

import com.hero.project.entity.EpicFight;
import com.hero.project.entity.Hero;
import com.hero.project.entity.SuperPowers;
import com.hero.project.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class BusinessQueryService {

    public void top3HeroByBattles() {
        System.out.println("=== Топ-3 героя по количеству битв ===");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT h.name, COUNT(f)
                    FROM Hero h JOIN h.fights f
                    GROUP BY h.id, h.name
                    ORDER BY COUNT(f) DESC
                    """, Object[].class)
                    .setMaxResults(3)
                    .getResultList();

            System.out.printf("%-20s %-10s%n", "Имя героя", "Количество битв");
            for (Object[] row : results) {
                System.out.printf("%-20s %-10d%n", row[0], (long) row[1]);
            }
        }
        System.out.println();
    }

    //Выводит всех героев и название их команды, у которых определенный тип команды
    public void allHeroAndTeam(String typeTeam){
        System.out.println("=== Герои и их команды ===");
        try(EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    select h.name, t.nameTeam from Hero h
                    left join h.team t 
                    where t.typeTeam = :typeTeam 
                    """, Object[].class)
                    .setParameter("typeTeam", typeTeam)
                    .getResultList();
            System.out.printf("%-20s %-10s%n", "Имя героя", "Название команды");
            for (Object[] row : results) {
                System.out.printf("%-20s %-10s%n", row[0], row[1] != null ? row[1] : "—");
            }
        }
        System.out.println();
    }

    //Вся информация о герое
    public void allInformationAboutHero(int heroId){
        System.out.println("=== Вся информация о герое ===");
        try(EntityManager em = HibernateUtil.createEntityManager()) {
            Hero hero = em.createQuery("""
                    select h from Hero h 
                    left join fetch h.fights 
                    left join fetch h.superPowers
                    where h.id = :heroId
                    """, Hero.class)
                    .setParameter("heroId", heroId)
                    .getSingleResult();

            System.out.println("Имя: " + hero.getName());
            System.out.println("Настоящее имя: " + hero.getRealPerson());
            System.out.println("Роль: " + hero.getRoleHero());
            System.out.println("Роль в команде: " + (hero.getRoleMemberInTeam() != null ? hero.getRoleMemberInTeam() : "—"));
            System.out.println("Суперсилы: " + hero.getSuperPowers().stream().map(SuperPowers::getNamePower).collect(Collectors.joining(", ")));
            System.out.println("Битвы: " + hero.getFights().stream().map(EpicFight::getName).collect(Collectors.joining(", ")));
        }catch (NoResultException e) {
            System.out.println("Герой с id " + heroId + " не найден.");
        }
        System.out.println();
    }

    //Все команды с количеством героев
    public void allTeamWithCountHero(){
        System.out.println("=== Все команды с количеством героев ===");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                     select t.nameTeam, count(h) from Team t
                     left join t.heroes h
                     group by t.nameTeam
                     order by count(h) desc
                     """, Object[].class)
                    .getResultList();
            System.out.printf("%-30s %-10s%n", "Название команды", "Количество героев");
            for (Object[] row : results) {
                System.out.printf("%-30s %-10d%n", row[0], (long) row[1]);
            }
        }
        System.out.println();
    }

    // Популярность суперсил (сколько героев владеет каждой)
    public void superPowersPopularity() {
        System.out.println("=== Популярность суперсил ===");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                SELECT sp.namePower, COUNT(h)
                FROM SuperPowers sp
                LEFT JOIN sp.heroes h
                GROUP BY sp.id, sp.namePower
                ORDER BY COUNT(h) DESC
                """, Object[].class)
                    .getResultList();

            System.out.printf("%-30s %-10s%n", "Суперсила", "Количество героев");
            for (Object[] row : results) {
                System.out.printf("%-30s %-10d%n", row[0], (long) row[1]);
            }
        }
        System.out.println();
    }

}
