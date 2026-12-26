package com.lowdragmc.lowdraglib2.math;

public class Size {
    public float width;
    public float height;

    public Size(float width, float height) {
        this.width = width;
        this.height = height;
    }

    public static Size of(float width, float height) {
        return new Size(width, height);
    }

    public float getWidth() { return width; }
    public float getHeight() { return height; }
    public Size copy() { return new Size(width, height); }

    @Override
    public String toString() { return "Size[" + width + ", " + height + "]"; }
}
