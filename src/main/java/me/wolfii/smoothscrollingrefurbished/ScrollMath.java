package me.wolfii.smoothscrollingrefurbished;

import me.wolfii.smoothscrollingrefurbished.config.SmoothScrollingConfig;

public class ScrollMath {
    public static double scrollbarVelocity(double timer, double factor) {
        return Math.pow(1 - SmoothScrollingConfig.scrollbarFriction, timer) * factor;
    }

    /// Distance travelled by a velocity decaying under [#scrollbarVelocity] with the timer advancing 10 per delta,
    /// until it drops below the 1.0 cutoff used by the list mixin.
    public static double remainingDistance(double velocity) {
        return Math.max(0, Math.abs(velocity) - 1) / decayRate();
    }

    public static double velocityForDistance(double distance) {
        return 1 + distance * decayRate();
    }

    private static double decayRate() {
        return -10 * Math.log(1 - SmoothScrollingConfig.scrollbarFriction);
    }

    public static double pushBackStrength(double distance, float delta) {
        return ((distance + 4d) * delta / 0.3d) / (3.2d / SmoothScrollingConfig.pushBackStrength);
    }
}
