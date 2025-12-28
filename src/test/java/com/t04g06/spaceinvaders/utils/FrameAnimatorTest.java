package com.t04g06.spaceinvaders.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FrameAnimatorTest {

    @Test
    void next_returnsSameFrameForFrameDuration() {
        FrameAnimator animator = new FrameAnimator(2, "A", "B");

        assertEquals("A", animator.next());
        assertEquals("A", animator.next());
        assertEquals("B", animator.next());
        assertEquals("B", animator.next());
    }

    @Test
    void next_loopsBackToFirstFrame() {
        FrameAnimator animator = new FrameAnimator(1, "X", "Y");

        assertEquals("X", animator.next());
        assertEquals("Y", animator.next());
        assertEquals("X", animator.next());
    }

    @Test
    void next_withSingleFrameAlwaysReturnsThatFrame() {
        FrameAnimator animator = new FrameAnimator(3, "ONLY");

        assertEquals("ONLY", animator.next());
        assertEquals("ONLY", animator.next());
        assertEquals("ONLY", animator.next());
        assertEquals("ONLY", animator.next());
    }
}
