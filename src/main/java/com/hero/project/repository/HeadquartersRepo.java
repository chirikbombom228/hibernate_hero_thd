package com.hero.project.repository;

import com.hero.project.entity.Headquarters;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.List;
import java.util.Optional;

public class HeadquartersRepo extends GenericRepo<Headquarters, Integer>{

    public HeadquartersRepo(EntityManager em) {
        super(em, Headquarters.class);
    }

    // Поиск штаб-квартиры по названию с загрузкой героя-владельца
    public Optional<Headquarters> findByNameWithHero(String name) {
        try {
            return Optional.of(em.createQuery(
                            "SELECT h FROM Headquarters h LEFT JOIN FETCH h.hero WHERE h.nameHeadquarters = :name",
                            Headquarters.class)
                    .setParameter("name", name)
                    .getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    //Поиск по типу штабквартиры(герои/злодеи)
    public List<Headquarters> findByType(String type) {
        return em.createQuery("select h from Headquarters h where h.typeHq = :type",
                Headquarters.class)
                .setParameter("type", type)
                .getResultList();
    }

    //Поиск по заданному уровню безопасности
    public List<Headquarters> findBySecurityLevel(String level) {
        return em.createQuery("select h from Headquarters h where h.securityLevel = :level",
                        Headquarters.class)
                .setParameter("level", level)
                .getResultList();
    }
}
