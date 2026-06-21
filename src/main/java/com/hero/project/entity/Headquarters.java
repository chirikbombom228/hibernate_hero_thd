package com.hero.project.entity;


import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class Headquarters {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name_headquarters", length = 60, unique = true)
    private String nameHeadquarters;

    @Column(name = "type_hq", nullable = false, length = 20)
    private String typeHq;

    @Column(name = "address", nullable = false, length = 60, unique = true)
    private String address;

    @Column(name = "security_level", nullable = false, length = 60)
    private String securityLevel;

    @OneToOne(mappedBy = "headquarters")
    private Hero hero;

    public Headquarters() {}

    public Headquarters(String nameHeadquarters,String typeHq,
                        String address, String securityLevel) {
        this.nameHeadquarters = nameHeadquarters;
        this.typeHq = typeHq;
        this.address = address;
        this.securityLevel = securityLevel;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getTypeHq() {
        return typeHq;
    }
    public void setTypeHq(String typeHq) {
        this.typeHq = typeHq;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getSecurityLevel() {
        return securityLevel;
    }
    public void setSecurityLevel(String securityLevel) {
        this.securityLevel = securityLevel;
    }
    public String getNameHeadquarters() {
        return nameHeadquarters;
    }
    public void setNameHeadquarters(String nameHeadquarters) {
        this.nameHeadquarters = nameHeadquarters;
    }
    public Hero getHero() {
        return hero;
    }
    public void setHero(Hero hero) {
        this.hero = hero;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Headquarters)) return false;
        Headquarters headquarters = (Headquarters) o;
        return Objects.equals(id, headquarters.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nameHeadquarters);
    }

    @Override
    public String toString() {
        return String.format("Headquarters{id=%d, type_hq='%s', address='%s', security_level='%s'}",
                id, typeHq, address, securityLevel);
    }
}
