package com.hero.project.repository;

import com.hero.project.entity.SuperPowers;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.List;
import java.util.Optional;

public class SuperPowersRepo extends GenericRepo<SuperPowers, Integer>{
    public SuperPowersRepo(EntityManager em) {
        super(em, SuperPowers.class);
    }

    //Вывод всех супер сил и их владельцев
    public List<SuperPowers> findAllWithHero() {
        return em.createQuery(
                "SELECT sp FROM SuperPowers sp LEFT JOIN FETCH sp.heroes ORDER BY sp.id",
                SuperPowers.class)
                .getResultList();
    }

    //Поиск по названию супер-силы
    public Optional<SuperPowers> findByNamePower(String namePower) {
        try {
            return Optional.of(em.createQuery("SELECT sp FROM SuperPowers sp WHERE sp.namePower = :namePower",
                            SuperPowers.class)
                    .setParameter("namePower", namePower)
                    .getSingleResult());
        }catch (NoResultException e) {
            return Optional.empty();
        }
    }

}
