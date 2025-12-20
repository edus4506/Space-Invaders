package com.t04g06.spaceinvaders.utils;

public class FrameAnimator {
    private final String[] frames;
    private final int frameDuration;
    private int counter = 0;

    public FrameAnimator(int frameDuration, String... frames) {
        this.frames = frames;
        this.frameDuration = frameDuration;
    }

    public String next() {
        String frame = frames[counter / frameDuration];
        counter = (counter + 1) % (frameDuration * frames.length);
        return frame;
    }
}

