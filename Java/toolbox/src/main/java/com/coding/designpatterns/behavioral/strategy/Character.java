package com.coding.designpatterns.behavioral.strategy;

import com.coding.designpatterns.behavioral.strategy.Weapon;

abstract class Character {
    private String name;
    private int health;
    private int attackPower;
    private Weapon weapon;

    Character(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void attack() {
        this.weapon.use();
    }

    // Getters and setters
}
