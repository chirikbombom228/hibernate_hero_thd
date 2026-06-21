package com.hero.project.repository;

import com.hero.project.entity.Team;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.List;
import java.util.Optional;

public class TeamRepo extends GenericRepo<Team, Integer>{

    public TeamRepo(EntityManager em) {
        super(em, Team.class);
    }

    //Вывод всех команд с героями
    public List<Team> findAllWithMember() {
        return em.createQuery("SELECT t FROM Team t LEFT JOIN FETCH t.heroes ORDER BY t.id",
                Team.class)
                .getResultList();
    }

    //Вывод команды с героями по имени самой команды
    public Optional<Team> findByName (String name) {
        try {
            return Optional.of(em.createQuery("SELECT t FROM Team t LEFT JOIN FETCH t.heroes WHERE t.nameTeam = :name ORDER BY t.id",
                            Team.class)
                    .setParameter("name", name)
                    .getSingleResult());
        }catch (NoResultException e) {
            return Optional.empty();
        }
    }

}
