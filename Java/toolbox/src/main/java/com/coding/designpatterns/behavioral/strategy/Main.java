package com.coding.designpatterns.behavioral.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Main {
    public static void main(String[] args) {

        Logger logger = LoggerFactory.getLogger(Main.class);

        Character player = new Player("Hero", 100, 20);
        Character enemy = new Enemy("Villain", 80, 15);

        logger.info("Firing..");

        player.attack();
        enemy.attack();
    }
}
