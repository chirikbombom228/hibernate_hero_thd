package com.hero.project.repository;

import com.hero.project.entity.Hero;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.List;
import java.util.Optional;

public class HeroRepo extends GenericRepo<Hero, Integer> {

    public HeroRepo(EntityManager em) {
        super(em, Hero.class);
    }

    //Поиск героя по кодовому имени и вывод всей информации о герое
    public Optional<Hero> findByNameWithAllDetails(String name) {
        try {
            return Optional.of(em.createQuery(
                    "select distinct h from Hero h " +
                            "left join fetch h.fights " +
                            "left join fetch h.superPowers " +
                            "left join fetch h.headquarters " +
                            "left join fetch h.team " +
                            "where h.name = :name"
                            ,Hero.class)
                    .setParameter("name", name)
                    .getSingleResult());
        }catch (NoResultException e) {
            return Optional.empty();
        }
    }

    //Поиск по роли (Герой/Злодей)
    public List<Hero> findByRole(String heroRole) {
        return em.createQuery("select h from Hero h where h.roleHero = :heroRole", Hero.class)
                .setParameter("heroRole", heroRole)
                .getResultList();
    }

    //Поиск героя по айди команды
    public List<Hero> findByTeamId(Integer teamId){
        return em.createQuery("select h from Hero h where h.team.id = :teamId", Hero.class)
                .setParameter("teamId", teamId)
                .getResultList();
    }

    //Поиск супер-героя по айди силы
    public List<Hero> findHeroesWithSuperPower(Integer powerId) {
        return em.createQuery("SELECT DISTINCT h FROM Hero h JOIN h.superPowers sp WHERE sp.id = :powerId", Hero.class)
                .setParameter("powerId", powerId)
                .getResultList();
    }
}
