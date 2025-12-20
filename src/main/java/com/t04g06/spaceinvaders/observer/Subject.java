package com.t04g06.spaceinvaders.observer;

import java.util.List;

public interface Subject<T> {
    void addObserver(Observer<T> observer);
    void removeObserver(Observer<T> observer);
    void notifyObservers(T event);
}
