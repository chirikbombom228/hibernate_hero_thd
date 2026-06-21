package com.hero.project.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name_team", length = 100)
    private String nameTeam;

    @Column(name = "type_team", nullable = false, length = 60)
    private String typeTeam;

    @OneToMany(mappedBy = "team")
    private Set<Hero> heroes = new HashSet<>();

    public Team(){}

    public Team(String nameTeam, String typeTeam) {
        this.nameTeam = nameTeam;
        this.typeTeam = typeTeam;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNameTeam() {
        return nameTeam;
    }
    public void setNameTeam(String nameTeam) {
        this.nameTeam = nameTeam;
    }
    public String getTypeTeam() {
        return typeTeam;
    }
    public void setTypeTeam(String typeTeam) {
        this.typeTeam = typeTeam;
    }
    public Set<Hero> getHeroes() {
        return heroes;
    }
    public void setHeroes(Set<Hero> heroes) {
        this.heroes = heroes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Team t)) return false;
        return Objects.equals(nameTeam, t.nameTeam);
    }

    @Override
    public int hashCode() { return Objects.hashCode(nameTeam); }

    @Override
    public String toString() { return String.format("Team{id=%d, '%s', '%s'}", id, nameTeam, typeTeam); }
}
