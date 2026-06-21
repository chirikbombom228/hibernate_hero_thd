package com.hero.project.service.CRUD;

import com.hero.project.entity.EpicFight;
import com.hero.project.repository.EpicFightRepository;
import com.hero.project.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class EpicFightCRUDService {
    private final EpicFightRepository epicFightRepository;
    private final EntityManager em;

    public EpicFightCRUDService() {
        this.em = HibernateUtil.createEntityManager();
        this.epicFightRepository = new EpicFightRepository(em);
    }

    // Вывод всех
    public List<EpicFight> getAllFights() {
        return epicFightRepository.findAll();
    }

    // Поиск по айди
    public Optional<EpicFight> findById(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("ID не может быть null");
        }
        return epicFightRepository.findById(id);
    }

    public EpicFight save(EpicFight fight) {
        if (fight == null) throw new IllegalArgumentException("Битва не может быть null");
        return epicFightRepository.save(fight);
    }

    public EpicFight update(EpicFight fight) {
        if (fight == null) throw new IllegalArgumentException("Битва не может быть null");
        if (fight.getId() == null) throw new IllegalArgumentException("ID битвы не может быть null для обновления");
        return epicFightRepository.update(fight);
    }

    public boolean deleteById(Integer id) {
        if (id == null || id <= 0) throw new IllegalArgumentException("ID должен быть положительным числом");
        return epicFightRepository.deleteById(id);
    }

    public long count() {
        return epicFightRepository.count();
    }

    public boolean existsById(Integer id) {
        if (id == null || id <= 0) return false;
        return epicFightRepository.existsById(id);
    }

    // Вывод всех с героями
    public List<EpicFight> findAllWithHeroes() {
        return epicFightRepository.findAllWithHeroes();
    }

    // Поиск по названию со всеми героями
    public Optional<EpicFight> findByNameWithHeroes(String nameFight) {
        if (nameFight == null || nameFight.trim().isEmpty()) {
            throw new IllegalArgumentException("Название битвы не может быть пустым");
        }
        return epicFightRepository.findByNameWithHeroes(nameFight);
    }

    // Поиск по дате
    public Optional<EpicFight> findByDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Дата не может быть null");
        }
        return epicFightRepository.findByDate(date);
    }

    // Поиск битв, в которых участвовал определенный герой
    public List<EpicFight> findFightsWithHero(Integer heroId) {
        if (heroId == null) {
            throw new IllegalArgumentException("ID героя не может быть null");
        }
        return epicFightRepository.findFightsWithHero(heroId);
    }

    // Закрытие ресурсов (вызвать при завершении работы)
    public void close() {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}