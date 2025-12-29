package com.t04g06.spaceinvaders.model;

public interface Collidable {
    Position getPosition();
    int getHitWidth();
    int getHitHeight();

    default boolean isHitBy(Position point) {
        return point.x() >= getPosition().x()
                && point.x() <= getPosition().x() + getHitWidth()
                && point.y() >= getPosition().y()
                && point.y() <= getPosition().y() + getHitHeight();
    }
}
