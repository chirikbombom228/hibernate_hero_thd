package com.hero.project.entity;


import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
public class SuperPowers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, name = "name_power", length = 30, unique = true)
    private String namePower;

    @Column(name = "description")
    private String description;

    @ManyToMany(mappedBy = "superPowers")
    private Set<Hero> heroes = new HashSet<>();

    public SuperPowers() {}

    public SuperPowers(String namePower, String description) {
        this.namePower = namePower;
        this.description = description;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNamePower() {
        return namePower;
    }
    public void setNamePower(String namePower) {
        this.namePower = namePower;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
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
        if (!(o instanceof SuperPowers)) return false;
        SuperPowers superPowers = (SuperPowers) o;
        return Objects.equals(namePower, superPowers.namePower);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(namePower);
    }

    @Override
    public String toString() {
        return String.format("SuperPowers{id=%d, name_power='%s, description='%s''}",
                id, namePower, description);
    }
}
