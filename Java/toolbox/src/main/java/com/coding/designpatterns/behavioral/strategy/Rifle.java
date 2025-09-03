package com.coding.designpatterns.behavioral.strategy;


import com.coding.designpatterns.behavioral.strategy.Weapon;


public class Rifle implements Weapon {

    @Override
    public void use() {
        System.out.println("Firing the rifle!");
    }

}
