package com.example.helloprocessing;

import processing.core.PApplet;

public class HelloProcessing extends PApplet {
    public static void main(String[] args) {
        PApplet.main(new String[] { HelloProcessing.class.getName() });
    }

    public float x = 100;

    public void settings() {
        size(500, 500);
    }

    public void setup() {
        background(0);
        text("Hello Processing", 90, 100);
    }

    public void draw() {
        stroke(255, 30, 30);
        line(x, x * 1.25F, x * 3, x * 1.25F);
        x++;
    }
}
