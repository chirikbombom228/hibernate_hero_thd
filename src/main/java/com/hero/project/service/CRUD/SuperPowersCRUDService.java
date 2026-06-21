package com.hero.project.service.CRUD;

import com.hero.project.entity.SuperPowers;
import com.hero.project.repository.SuperPowersRepo;
import com.hero.project.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class SuperPowersCRUDService {
    private final SuperPowersRepo superPowersRepo;
    private final EntityManager em;

    public SuperPowersCRUDService() {
        this.em = HibernateUtil.createEntityManager();
        this.superPowersRepo = new SuperPowersRepo(em);
    }

    // Вывод всех суперсил
    public List<SuperPowers> getAllPowers() {
        return superPowersRepo.findAll();
    }

    // Поиск по id
    public Optional<SuperPowers> findById(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("ID не может быть null");
        }
        return superPowersRepo.findById(id);
    }

    public SuperPowers save(SuperPowers power) {
        if (power == null) throw new IllegalArgumentException("Суперсила не может быть null");
        return superPowersRepo.save(power);
    }

    public SuperPowers update(SuperPowers power) {
        if (power == null) throw new IllegalArgumentException("Суперсила не может быть null");
        if (power.getId() == null) throw new IllegalArgumentException("ID суперсилы не может быть null для обновления");
        return superPowersRepo.update(power);
    }

    public boolean deleteById(Integer id) {
        if (id == null || id <= 0) throw new IllegalArgumentException("ID должен быть положительным числом");
        return superPowersRepo.deleteById(id);
    }

    public long count() {
        return superPowersRepo.count();
    }

    public boolean existsById(Integer id) {
        if (id == null || id <= 0) return false;
        return superPowersRepo.existsById(id);
    }


    // Вывод всех суперсил с их владельцами (героями)
    public List<SuperPowers> findAllWithHero() {
        return superPowersRepo.findAllWithHero();
    }

    // Поиск по названию силы
    public Optional<SuperPowers> findByNamePower(String namePower) {
        if (namePower == null || namePower.trim().isEmpty()) {
            throw new IllegalArgumentException("Название суперсилы не может быть пустым");
        }
        return superPowersRepo.findByNamePower(namePower);
    }

    // Закрытие ресурсов (вызвать при завершении работы)
    public void close() {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}