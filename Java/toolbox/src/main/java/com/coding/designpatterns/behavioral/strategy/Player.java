package com.coding.designpatterns.behavioral.strategy;

import com.coding.designpatterns.behavioral.strategy.Character;
import com.coding.designpatterns.behavioral.strategy.Sword;

class Player extends Character {

    public Player(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }

    @Override
    public void attack() {
        setWeapon(new Sword());
        super.attack();
    }

}
