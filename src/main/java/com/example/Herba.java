/*
* File: Herba.java
* Author: Szász Benedek
* Copyright: 2026, Szász Benedek
* Group: Szoft II-N
* Date: 2026-12-10
* Github: https://github.com/BenedekSzasz
* Licenc: MIT
*/

package com.example;

public class Herba {
    private int id;
    private String name;
    
    public Herba() {
    }

    public Herba(String name) {
        this.name = name;
    }

    public Herba(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Herba [id=" + id + ", name=" + name + "]";
    }

    
}
