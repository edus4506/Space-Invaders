package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.observer.Observer;
import com.t04g06.spaceinvaders.model.observer.PowerUpEvent;
import com.t04g06.spaceinvaders.model.observer.PowerUpEventType;
import com.t04g06.spaceinvaders.model.observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class PowerUpManager implements Subject<PowerUpEvent> {

    private final List<PowerUp> unlocked = new ArrayList<>();
    private PowerUp pendingChoice;
    private final List<Observer<PowerUpEvent>> observers = new ArrayList<>();

    public void setPendingChoice(PowerUp powerUp) {
        this.pendingChoice = powerUp;
    }

    public void commitPendingChoice() {
        if (pendingChoice != null && !unlocked.contains(pendingChoice)) {
            unlocked.add(pendingChoice);
            notifyObservers(new PowerUpEvent(PowerUpEventType.POWERUP_UNLOCKED, pendingChoice));
        }
        pendingChoice = null;
    }

    public void replayUnlockedPowerUps() {
        for (PowerUp p : unlocked) {
            notifyObservers(new PowerUpEvent(PowerUpEventType.POWERUP_UNLOCKED, p));
        }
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
