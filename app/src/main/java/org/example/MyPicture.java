package org.example;

import java.util.List;

/**
 * MyPicture.java
 * --------------
 * Write the code to draw your scene here. Most of your changes should go inside
 * the drawPicture method below, unless you're defining additional methods or
 * variables to help organize your code.
 *
 * If you want to enhance the functionality of the drawing library itself (e.g. add
 * a new shape function), put that in SimpleGraphics.java instead.
 */
public class MyPicture {

    public static void drawPicture(double width, double height) {
        // ----- Sky -----
        SimpleGraphics.fillBackground("#6ee8ff");

        // ----- Cloud (a cluster of overlapping circles plus a flat "tail") -----
        SimpleGraphics.setFillColor("white");
        SimpleGraphics.fillCircle(350, 135, 30);
        SimpleGraphics.fillCircle(390, 120, 45);
        SimpleGraphics.fillCircle(430, 95, 55);
        SimpleGraphics.fillCircle(480, 110, 48);
        SimpleGraphics.fillCircle(520, 125, 35);
        SimpleGraphics.fillRectangle(230, 150, 360, 12);
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(2);
        SimpleGraphics.drawLine(230, 150, 590, 150);
        SimpleGraphics.drawLine(230, 162, 590, 162);

        // ----- Tiny bird, far off in the sky -----
        List<double[]> birdPoints = List.of(
            new double[]{678, 58},
            new double[]{686, 50},
            new double[]{694, 58},
            new double[]{702, 50},
            new double[]{710, 58}
        );
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(2);
        SimpleGraphics.drawZigZagCurve(birdPoints);

        // ----- Grassy hill (one big circle whose top edge forms the horizon curve) -----
        SimpleGraphics.setFillColor("#78cc00");
        SimpleGraphics.fillCircle(368, 1060, 900);
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(3);
        SimpleGraphics.drawCircle(368, 1060, 900);

        // ----- Tree foliage (layered circles for a rounded canopy) -----
        SimpleGraphics.setFillColor("#1e8c02");
        SimpleGraphics.fillCircle(60, 90, 90);
        SimpleGraphics.fillCircle(150, 70, 95);
        SimpleGraphics.fillCircle(110, 150, 85);
        SimpleGraphics.fillCircle(195, 115, 65);
        SimpleGraphics.setFillColor("#3fb906");
        SimpleGraphics.fillCircle(100, 55, 55);

        // ----- Tree trunk -----
        SimpleGraphics.setFillColor("#5c3d1a");
        SimpleGraphics.fillRectangle(0, 150, 45, 180);
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(2);
        SimpleGraphics.drawRectangle(0, 150, 45, 180);

        // ----- Small rolled mat resting against the tree -----
        SimpleGraphics.setFillColor("#c9b48f");
        SimpleGraphics.fillCircle(30, 300, 45);
        SimpleGraphics.setFillColor("#c0392b");
        SimpleGraphics.fillTriangle(0, 265, 45, 285, 0, 315);
    }

    public static void main(String[] args) {
        // Canvas dimensions match the reference photo (736 x 559).
        SimpleGraphics.start(MyPicture::drawPicture, 736, 559);
    }
}
