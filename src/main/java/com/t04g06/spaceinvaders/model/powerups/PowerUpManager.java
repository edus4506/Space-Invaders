package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.factory.PowerUpFactory;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.observer.Observer;
import com.t04g06.spaceinvaders.observer.PowerUpEvent;
import com.t04g06.spaceinvaders.observer.PowerUpEventType;
import com.t04g06.spaceinvaders.observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class PowerUpManager implements Subject<PowerUpEvent> {

    private final List<PowerUpType> unlocked = new ArrayList<>();
    private PowerUpType pendingChoice;
    private final List<Observer<PowerUpEvent>> observers = new ArrayList<>();

    public void setPendingChoice(PowerUpType choice) {
        this.pendingChoice = choice;
    }

    public void commitPendingChoice() {
        if (pendingChoice != null && !unlocked.contains(pendingChoice)) {
            unlocked.add(pendingChoice);
            notifyObservers(new PowerUpEvent(PowerUpEventType.POWERUP_UNLOCKED, pendingChoice));
        }
        pendingChoice = null;
    }

    public void replayUnlockedPowerUps() {
        for (PowerUpType type : unlocked) {
            notifyObservers(new PowerUpEvent(PowerUpEventType.POWERUP_UNLOCKED, type));
        }
    }

    public List<PowerUpType> getUnlocked() {
        return unlocked;
    }

    public void clear() {
        unlocked.clear();
        pendingChoice = null;
    }

    @Override
    public void addObserver(Observer<PowerUpEvent> observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer<PowerUpEvent> observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(PowerUpEvent event) {
        for (Observer<PowerUpEvent> o : observers) {
            o.onNotify(event);
        }
    }

}
