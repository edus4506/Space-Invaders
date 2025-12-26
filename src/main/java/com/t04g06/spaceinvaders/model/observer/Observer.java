package com.t04g06.spaceinvaders.model.observer;

public interface Observer<T> {
    void onNotify(T event);
}
