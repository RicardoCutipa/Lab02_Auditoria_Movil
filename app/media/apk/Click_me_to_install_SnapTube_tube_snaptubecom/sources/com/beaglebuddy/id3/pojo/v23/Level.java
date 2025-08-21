package com.beaglebuddy.id3.pojo.v23;
/* loaded from: classes.dex */
public class Level {
    private int adjustment;
    private Direction direction;
    private short frequency;

    /* loaded from: classes.dex */
    public enum Direction {
        DECREMENT,
        INCREMENT;

        public static Direction getDirection(int i) throws IllegalArgumentException {
            Direction[] values;
            for (Direction direction : values()) {
                if (i == direction.ordinal()) {
                    return direction;
                }
            }
            throw new IllegalArgumentException("Invalid direction " + i + ".  It must be either 0 or 1.");
        }
    }

    public Level() {
        this(Direction.INCREMENT, 0, 1);
    }

    public int getAdjustment() {
        return this.adjustment;
    }

    public Direction getDirection() {
        return this.direction;
    }

    public short getFrequency() {
        return this.frequency;
    }

    public void setAdjustment(int i) {
        if (i > 0) {
            this.adjustment = i;
            return;
        }
        throw new IllegalArgumentException("Invalid adjustment, " + i + ".  It must be > 0.");
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public void setFrequency(int i) {
        if (i >= 0 && i < 32768) {
            this.frequency = (short) i;
            return;
        }
        throw new IllegalArgumentException("Invalid frequency, " + i + ".  It must be 0 hz <= frequency < 32768 hz.");
    }

    public String toString() {
        return ((int) this.frequency) + " hz: " + this.direction + " " + this.adjustment;
    }

    public Level(Direction direction, int i, int i2) {
        setDirection(direction);
        setFrequency(i);
        setAdjustment(i2);
    }
}
