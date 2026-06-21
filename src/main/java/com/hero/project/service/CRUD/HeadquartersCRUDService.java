package com.hero.project.service.CRUD;

import com.hero.project.entity.Headquarters;
import com.hero.project.repository.HeadquartersRepo;
import com.hero.project.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class HeadquartersCRUDService {
    private final HeadquartersRepo headquartersRepo;
    private final EntityManager em;

    public HeadquartersCRUDService() {
        this.em = HibernateUtil.createEntityManager();
        this.headquartersRepo = new HeadquartersRepo(em);
    }

    public List<Headquarters> getAllHeadquarters() {
        return headquartersRepo.findAll();
    }

    public Optional<Headquarters> findById(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("ID не может быть null");
        }
        return headquartersRepo.findById(id);
    }


    public Headquarters save(Headquarters hq) {
        if (hq == null) throw new IllegalArgumentException("Штаб-квартира не может быть null");
        return headquartersRepo.save(hq);
    }

    public Headquarters update(Headquarters hq) {
        if (hq == null) throw new IllegalArgumentException("Штаб-квартира не может быть null");
        if (hq.getId() == null) throw new IllegalArgumentException("ID штаба не может быть null для обновления");
        return headquartersRepo.update(hq);
    }

    public boolean deleteById(Integer id) {
        if (id == null || id <= 0) throw new IllegalArgumentException("ID должен быть положительным числом");
        return headquartersRepo.deleteById(id);
    }

    public long count() {
        return headquartersRepo.count();
    }

    public boolean existsById(Integer id) {
        if (id == null || id <= 0) return false;
        return headquartersRepo.existsById(id);
    }

    public List<Headquarters> findByType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Тип штаб-квартиры не может быть пустым");
        }
        return headquartersRepo.findByType(type);
    }

    public List<Headquarters> findBySecurityLevel(String level) {
        if (level == null || level.trim().isEmpty()) {
            throw new IllegalArgumentException("Уровень безопасности не может быть пустым");
        }
        return headquartersRepo.findBySecurityLevel(level);
    }

    public Optional<Headquarters> findByNameWithHero(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название штаб-квартиры не может быть пустым");
        }
        return headquartersRepo.findByNameWithHero(name);
    }

    public void close() {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}