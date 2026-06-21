package com.hero.project.repository;

import com.hero.project.entity.EpicFight;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class EpicFightRepository extends GenericRepo<EpicFight, Integer> {

    public EpicFightRepository(EntityManager em) {
        super(em, EpicFight.class);
    }

    //Вывод всех битв с героями за один запрос
    public List<EpicFight> findAllWithHeroes() {
        //jpql-запрос выбирает все записи из указанной далее сущности и всё делает листом
        return em.createQuery(
                "SELECT DISTINCT ef FROM EpicFight ef LEFT JOIN FETCH ef.heroes ORDER BY ef.id",
                EpicFight.class).getResultList();
    }

    //Поиск по названию со всеми героями и количеством участников
    public Optional<EpicFight> findByNameWithHeroes(String nameFight) {
        try {
            return Optional.of(em.createQuery("SELECT ef FROM EpicFight ef LEFT JOIN FETCH ef.heroes WHERE ef.name = :name",
                            EpicFight.class)
                    .setParameter("name", nameFight)
                    .getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    //Поиск по дате
    public Optional<EpicFight> findByDate(LocalDate date) {
        try {
            return Optional.of(em.createQuery("SELECT ef FROM EpicFight ef WHERE ef.dateFight = :date",
                            EpicFight.class)
                    .setParameter("date", date)
                    .getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    //Поиск битв, в которых участвовал определенный герой
    public List<EpicFight> findFightsWithHero(Integer heroId) {
        return em.createQuery("SELECT DISTINCT ef FROM EpicFight ef JOIN ef.heroes h WHERE h.id = :heroId", EpicFight.class)
                .setParameter("heroId", heroId)
                .getResultList();
    }
}
