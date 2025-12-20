package com.t04g06.spaceinvaders.observer;

public interface Observer<T> {
    void onNotify(T event);
}
