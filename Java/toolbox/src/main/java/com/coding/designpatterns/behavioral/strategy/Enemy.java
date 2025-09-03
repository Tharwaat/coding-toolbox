package com.coding.designpatterns.behavioral.strategy;



import com.coding.designpatterns.behavioral.strategy.Character;
import com.coding.designpatterns.behavioral.strategy.Rifle;


public class Enemy extends Character {

    public Enemy(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }

    @Override
    public void attack() {
        setWeapon(new Rifle());
        super.attack();
    }

}
