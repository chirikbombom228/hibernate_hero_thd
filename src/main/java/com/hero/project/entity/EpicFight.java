package com.hero.project.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

@Entity
public class EpicFight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 60)
    private String name;

    @Column
    private LocalDate dateFight;

    @Column(nullable = false, length = 60)
    private String place;

    @Column(nullable = false, length = 60)
    private String resultFight;

    @ManyToMany
    @JoinTable (
            name = "epic_fight_hero",
            joinColumns = @JoinColumn(name = "fight_id"),
            inverseJoinColumns = @JoinColumn(name = "hero_id")
    )
    private Set<Hero> heroes = new HashSet<>();


    protected EpicFight(){}

    public EpicFight(String name, LocalDate dateFight, String place, String resultFight) {
        this.name = name;
        this.dateFight = dateFight;
        this.place = place;
        this.resultFight = resultFight;
    }

    public void addHero(Hero hero) {heroes.add(hero);}
    public void deleteHero(Hero hero) {heroes.remove(hero);}

    public Integer getId() {return id;}
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public LocalDate getDateFight() {
        return dateFight;
    }
    public void setDateFight(LocalDate dateFight) {
        this.dateFight = dateFight;
    }
    public String getPlace() {
        return place;
    }
    public void setPlace(String place) {
        this.place = place;
    }
    public String getResultFight() {
        return resultFight;
    }
    public void setResultFight(String resultFight) {
        this.resultFight = resultFight;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EpicFight)) return false;
        EpicFight epicFight = (EpicFight) o;
        return Objects.equals(name, epicFight.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return String.format("EpicFight{id=%d, name='%s', dateFight='%s', place='%s', resultFight='%s'}",
                id, name, dateFight.toString(), place, resultFight);
    }

    public Set<Hero> getHeroes() {
        return heroes;
    }
}
