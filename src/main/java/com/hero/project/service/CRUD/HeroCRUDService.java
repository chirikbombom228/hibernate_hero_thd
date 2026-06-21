package com.hero.project.service.CRUD;

import com.hero.project.entity.Hero;
import com.hero.project.repository.HeroRepo;
import com.hero.project.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class HeroCRUDService {
    private final HeroRepo heroRepo;
    private final EntityManager em;

    public HeroCRUDService() {
        this.em = HibernateUtil.createEntityManager();
        this.heroRepo = new HeroRepo(em);
    }

    public List<Hero> getAllHeroes() {
        return heroRepo.findAll();
    }

    public Optional<Hero> findById(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("ID не может быть null");
        }
        return heroRepo.findById(id);
    }

    public Hero save(Hero hero) {
        if (hero == null) throw new IllegalArgumentException("Герой не может быть null");
        return heroRepo.save(hero);
    }

    public Hero update(Hero hero) {
        if (hero == null) throw new IllegalArgumentException("Герой не может быть null");
        if (hero.getId() == null) throw new IllegalArgumentException("ID героя не может быть null для обновления");
        return heroRepo.update(hero);
    }

    public boolean deleteById(Integer id) {
        if (id == null || id <= 0) throw new IllegalArgumentException("ID должен быть положительным числом");
        return heroRepo.deleteById(id);
    }

    public long count() {
        return heroRepo.count();
    }

    public boolean existsById(Integer id) {
        if (id == null || id <= 0) return false;
        return heroRepo.existsById(id);
    }

    public Optional<Hero> findByNameWithAllDetails(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя героя не может быть пустым");
        }
        return heroRepo.findByNameWithAllDetails(name);
    }

    public List<Hero> findByRole(String heroRole) {
        if (heroRole == null || heroRole.trim().isEmpty()) {
            throw new IllegalArgumentException("Роль героя не может быть пустой");
        }
        // Дополнительная проверка, что роль допустима
        if (!heroRole.equals("Герой") && !heroRole.equals("Злодей")) {
            throw new IllegalArgumentException("Роль должна быть 'Герой' или 'Злодей'");
        }
        return heroRepo.findByRole(heroRole);
    }

    public List<Hero> findByTeamId(Integer teamId) {
        if (teamId == null) {
            throw new IllegalArgumentException("ID команды не может быть null");
        }
        if (teamId <= 0) {
            throw new IllegalArgumentException("ID команды должен быть положительным числом");
        }
        return heroRepo.findByTeamId(teamId);
    }

    public List<Hero> findHeroesWithSuperPower(Integer powerId) {
        if (powerId == null) {
            throw new IllegalArgumentException("ID суперсилы не может быть null");
        }
        if (powerId <= 0) {
            throw new IllegalArgumentException("ID суперсилы должен быть положительным числом");
        }
        return heroRepo.findHeroesWithSuperPower(powerId);
    }

    public void close() {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}