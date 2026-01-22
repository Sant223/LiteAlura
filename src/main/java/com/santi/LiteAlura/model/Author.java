package com.santi.LiteAlura.model;

public class Author {
    private Long id;
    private Integer birthYear;
    private Integer deathYear;
    private String name;

    public Author() {
    }


    public Author(Long id, Integer birthYear, Integer deathYear, String name) {
        this.id = id;
        this.birthYear = birthYear;
        this.deathYear = deathYear;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
    }

    public Integer getDeathYear() {
        return deathYear;
    }

    public void setDeathYear(Integer deathYear) {
        this.deathYear = deathYear;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
