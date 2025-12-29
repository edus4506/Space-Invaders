package com.t04g06.spaceinvaders.model;

import com.t04g06.spaceinvaders.controller.strategy.shipshooting.ShipShootingStrategy;
import com.t04g06.spaceinvaders.controller.strategy.shipshooting.SingleShotStrategy;
import com.t04g06.spaceinvaders.model.observer.Observer;
import com.t04g06.spaceinvaders.model.observer.ShipEvent;
import com.t04g06.spaceinvaders.model.observer.ShipEventType;
import com.t04g06.spaceinvaders.model.observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class Ship implements Subject<ShipEvent>, Collidable {

    private Position position;
    private final Position initialPosition;
    private int health;
    private int maxHealth;
    private int defaultShotCooldown = 1000;
    private int shotCooldown;
    private long lastShotTime = 0;
    private ShipShootingStrategy shootingStrategy;
    private final List<Observer<ShipEvent>> observers = new ArrayList<>();

    private final int hitWidth = 6;
    private final int hitHeight = 3;

    public Ship(int x, int y, int health) {
        this.position = new Position(x, y);
        this.initialPosition = new Position(x, y);
        this.health = health;
        this.maxHealth = health;
        this.shotCooldown = defaultShotCooldown;
        this.shootingStrategy = new SingleShotStrategy();
    }

    public int getHitWidth() { return hitWidth; }
    public int getHitHeight() { return hitHeight; }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
        notifyObservers(new ShipEvent(ShipEventType.HEALTH_CHANGED, health));

        if (health <= 0) {
            notifyObservers(new ShipEvent(ShipEventType.SHIP_DIED, 0));
        }
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;

        notifyObservers(new ShipEvent(ShipEventType.HEALTH_CHANGED, health));

        if (health == 0) {
            notifyObservers(new ShipEvent(ShipEventType.SHIP_DIED, 0));
        }
    }

    public boolean isDead() {
        return health <= 0;
    }

    public int getShotCooldown() {
        return shotCooldown;
    }

    public void setShotCooldown(int cooldown) {
        this.shotCooldown = cooldown;
        notifyObservers(new ShipEvent(ShipEventType.SHOT_COOLDOWN_CHANGED, (int)(getCooldownPercent() * 100)));
    }

    public int getDefaultShotCooldown() {
        return defaultShotCooldown;
    }

    public void setDefaultShotCooldown(int cooldown) {
        this.defaultShotCooldown = cooldown;
    }

    public double getCooldownPercent() {
        long elapsed = System.currentTimeMillis() - lastShotTime;
        return Math.min(1.0, (double) elapsed / shotCooldown);
    }

    public boolean canShoot() {
        return getCooldownPercent() >= 1.0;
    }

    public void shoot() {
        lastShotTime = System.currentTimeMillis();
    }

    public void updateCooldown() {
        notifyObservers(new ShipEvent(ShipEventType.SHOT_COOLDOWN_CHANGED, (int)(getCooldownPercent() * 100)));
    }

    public void setShootingStrategy(ShipShootingStrategy strategy) {
        this.shootingStrategy = strategy;
    }

    public ShipShootingStrategy getShootingStrategy() {
        return shootingStrategy;
    }

    public void reset() {
        this.position = new Position(initialPosition.x(), initialPosition.y());
        this.health = maxHealth;
        this.shotCooldown = defaultShotCooldown;
        this.lastShotTime = System.currentTimeMillis();

        notifyObservers(new ShipEvent(ShipEventType.HEALTH_CHANGED, health));
        notifyObservers(new ShipEvent(ShipEventType.SHOT_COOLDOWN_CHANGED, shotCooldown));
    }

    @Override
    public void addObserver(Observer<ShipEvent> observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer<ShipEvent> observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(ShipEvent event) {
        for (Observer<ShipEvent> o : observers) {
            o.onNotify(event);
        }
    }
}
