package com.hero.project.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
public class Hero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", length = 100, unique = true)
    private String name;

    @Column(name = "real_person", length = 60)
    private String realPerson;

    @Column(name = "role_hero", length = 50)
    private String roleHero;
    @Column(name = "role_member_in_team", length = 30)
    private String roleMemberInTeam;

    @OneToOne
    @JoinColumn(name = "enemy_id", referencedColumnName = "id")
    private Hero enemy;

    @ManyToMany(mappedBy = "heroes")
    private Set<EpicFight> fights = new HashSet<>();

    //Во владельца добавляю промежуточную таблицу
    @ManyToMany
    @JoinTable (
            //Название промежуточной таблицы
            name = "have_powers_hero",
            //Поле нынешней сущности
            joinColumns = @JoinColumn(name = "hero_id"),
            //Поле связанной сущности
            inverseJoinColumns = @JoinColumn(name = "power_id")
    )
    //Список связанных сущностей
    private Set<SuperPowers> superPowers = new HashSet<>();

    @OneToOne
    @JoinColumn(name = "headquarter_id")
    private Headquarters headquarters;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    public Hero() {}

    public Hero(String name, String realPerson, String roleHero, String roleMemberInTeam,
                Hero enemy, Headquarters headquarters, Team team) {
        this.name = name;
        this.realPerson = realPerson;
        this.roleHero = roleHero;
        this.roleMemberInTeam = roleMemberInTeam;
        this.enemy = enemy;
        this.headquarters = headquarters;
        this.team = team;

    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getRealPerson() {
        return realPerson;
    }
    public void setRealPerson(String realPerson) {
        this.realPerson = realPerson;
    }
    public String getRoleHero() {
        return roleHero;
    }
    public void setRoleHero(String roleHero) {
        this.roleHero = roleHero;
    }
    public String getRoleMemberInTeam() {
        return roleMemberInTeam;
    }
    public void setRoleMemberInTeam(String roleMemberInTeam) {
        this.roleMemberInTeam = roleMemberInTeam;
    }
    public Hero getEnemy() {
        return enemy;
    }
    public void setEnemy(Hero enemy) {
        this.enemy = enemy;
    }
    public Set<EpicFight> getFights() {
        return fights;
    }
    public void setFights(Set<EpicFight> fights) {
        this.fights = fights;
    }
    public Set<SuperPowers> getSuperPowers() {
        return superPowers;
    }
    public void setSuperPowers(Set<SuperPowers> superPowers) {
        this.superPowers = superPowers;
    }
    public Headquarters getHeadquarters() {
        return headquarters;
    }
    public void setHeadquarters(Headquarters headquarters) {
        this.headquarters = headquarters;
    }
    public Team getTeam() {
        return team;
    }
    public void setTeam(Team team) {
        this.team = team;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Hero)) return false;
        Hero hero = (Hero) o;
        return Objects.equals(id, hero.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return String.format("Hero{id=%d, name='%s', realPerson='%s', role='%s'}",
                id, name, realPerson, roleHero);
    }
}
