package com.coding.designpatterns.behavioral.strategy;


import com.coding.designpatterns.behavioral.strategy.Weapon;

public class Sword implements Weapon {

    @Override
    public void use() {
        System.out.println("Swinging the sword!");
    }

}
