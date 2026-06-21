package com.hero.project.service.CRUD;

import com.hero.project.entity.Team;
import com.hero.project.repository.TeamRepo;
import com.hero.project.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class TeamCRUDService {
    private final TeamRepo teamRepo;
    private final EntityManager em;

    public TeamCRUDService() {
        this.em = HibernateUtil.createEntityManager();
        this.teamRepo = new TeamRepo(em);
    }

    public List<Team> getAllTeams() {
        return teamRepo.findAll();
    }

    public Optional<Team> findById(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("ID не может быть null");
        }
        return teamRepo.findById(id);
    }

    public Team save(Team team) {
        if (team == null) throw new IllegalArgumentException("Команда не может быть null");
        return teamRepo.save(team);
    }

    public Team update(Team team) {
        if (team == null) throw new IllegalArgumentException("Команда не может быть null");
        if (team.getId() == null) throw new IllegalArgumentException("ID команды не может быть null для обновления");
        return teamRepo.update(team);
    }

    public boolean deleteById(Integer id) {
        if (id == null || id <= 0) throw new IllegalArgumentException("ID должен быть положительным числом");
        return teamRepo.deleteById(id);
    }

    public long count() {
        return teamRepo.count();
    }

    public boolean existsById(Integer id) {
        if (id == null || id <= 0) return false;
        return teamRepo.existsById(id);
    }

    public List<Team> findAllWithMember() {
        return teamRepo.findAllWithMember();
    }

    public Optional<Team> findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название команды не может быть пустым");
        }
        return teamRepo.findByName(name);
    }

    public void close() {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}