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
        drawGrass();
        drawRabbit();
    }
    // ----- Spiky grass -----
    private static void drawGrass() {
        SimpleGraphics.setOutlineColor("#237a00");
        SimpleGraphics.setLineThickness(3);

        for (int x = 0; x <= 736; x += 18) {
            double grassY = 520 - 25 * Math.sin(x * 0.02);

            SimpleGraphics.drawLine(x, grassY, x + 7, grassY - 18);
            SimpleGraphics.drawLine(x + 7, grassY - 18, x + 10, grassY);
            SimpleGraphics.drawLine(x + 10, grassY, x + 16, grassY - 14);
            SimpleGraphics.drawLine(x + 16, grassY - 14, x + 18, grassY);
        }
    }
    // ----- The meditating rabbit -----
    private static void drawRabbit() {
        String cream = "#fbf0d2";
        String innerEarPink = "#f6cdd2";
        String blush = "#f5c4ce";

        // Long droopy arms reaching up into an "OK sign" beside the head. Each arm is
        // drawn as a thick black curve first, then a slightly thinner cream curve on top,
        // which leaves a black border showing around the cream "tube".
        List<double[]> leftArm = List.of(
            new double[]{215, 345}, new double[]{110, 405},
            new double[]{75, 345}, new double[]{80, 300}
        );
        List<double[]> rightArm = List.of(
            new double[]{515, 345}, new double[]{620, 405},
            new double[]{655, 345}, new double[]{650, 300}
        );
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(34);
        SimpleGraphics.drawSmoothCurve(leftArm);
        SimpleGraphics.drawSmoothCurve(rightArm);
        SimpleGraphics.setOutlineColor(cream);
        SimpleGraphics.setLineThickness(26);
        SimpleGraphics.drawSmoothCurve(leftArm);
        SimpleGraphics.drawSmoothCurve(rightArm);

        // Hands: a filled circle for the palm, a small ring for the "OK" finger loop,
        // and two short lines for the extended fingers.
        SimpleGraphics.setFillColor(cream);
        SimpleGraphics.fillCircle(80, 295, 22);
        SimpleGraphics.fillCircle(650, 295, 22);
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(3);
        SimpleGraphics.drawCircle(80, 295, 22);
        SimpleGraphics.drawCircle(650, 295, 22);
        SimpleGraphics.setLineThickness(2);
        SimpleGraphics.drawCircle(92, 286, 8);
        SimpleGraphics.drawCircle(638, 286, 8);
        SimpleGraphics.drawLine(70, 280, 62, 258);
        SimpleGraphics.drawLine(86, 276, 92, 255);
        SimpleGraphics.drawLine(660, 280, 668, 258);
        SimpleGraphics.drawLine(644, 276, 638, 255);

        // Body: a handful of overlapping circles build one seamless cream blob (head,
        // torso, hips, and a wide seated base), then a single traced outline gives it
        // the cartoon border.
        SimpleGraphics.setFillColor(cream);
        SimpleGraphics.fillCircle(365, 270, 95);
        SimpleGraphics.fillCircle(365, 385, 112);
        SimpleGraphics.fillCircle(245, 420, 80);
        SimpleGraphics.fillCircle(485, 420, 80);
        SimpleGraphics.fillCircle(365, 465, 150);

        List<double[]> bodyOutline = List.of(
            new double[]{300, 215}, new double[]{270, 255}, new double[]{258, 300},
            new double[]{245, 345}, new double[]{205, 400}, new double[]{198, 455},
            new double[]{280, 498}, new double[]{365, 508}, new double[]{450, 498},
            new double[]{532, 455}, new double[]{525, 400}, new double[]{485, 345},
            new double[]{472, 300}, new double[]{450, 255}, new double[]{430, 215},
            new double[]{365, 200}, new double[]{300, 215}
        );
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(4);
        SimpleGraphics.drawSmoothCurve(bodyOutline);

        // Ears: same thick-black-then-thin-cream trick as the arms, with a rounded cap
        // circle at the tip and a thin pink stripe for the inner ear.
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(38);
        SimpleGraphics.drawLine(325, 213, 320, 108);
        SimpleGraphics.drawLine(405, 213, 410, 108);
        SimpleGraphics.setOutlineColor(cream);
        SimpleGraphics.setLineThickness(30);
        SimpleGraphics.drawLine(325, 213, 320, 108);
        SimpleGraphics.drawLine(405, 213, 410, 108);
        SimpleGraphics.setFillColor(cream);
        SimpleGraphics.fillCircle(320, 108, 15);
        SimpleGraphics.fillCircle(410, 108, 15);
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(3);
        SimpleGraphics.drawCircle(320, 108, 15);
        SimpleGraphics.drawCircle(410, 108, 15);
        SimpleGraphics.setOutlineColor(innerEarPink);
        SimpleGraphics.setLineThickness(14);
        SimpleGraphics.drawLine(325, 205, 322, 130);
        SimpleGraphics.drawLine(405, 205, 408, 130);
        SimpleGraphics.setFillColor(innerEarPink);
        SimpleGraphics.fillCircle(322, 130, 7);
        SimpleGraphics.fillCircle(408, 130, 7);

        // Face: eyebrows, eyes with a highlight, blush cheeks, and a little nose/smile.
        List<double[]> browL = List.of(new double[]{300, 262}, new double[]{320, 250}, new double[]{345, 258});
        List<double[]> browR = List.of(new double[]{385, 258}, new double[]{410, 250}, new double[]{430, 262});
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(3);
        SimpleGraphics.drawSmoothCurve(browL);
        SimpleGraphics.drawSmoothCurve(browR);

        SimpleGraphics.setFillColor("black");
        SimpleGraphics.fillCircle(325, 293, 13);
        SimpleGraphics.fillCircle(403, 293, 13);
        SimpleGraphics.setFillColor("white");
        SimpleGraphics.fillCircle(321, 288, 4);
        SimpleGraphics.fillCircle(399, 288, 4);

        SimpleGraphics.setFillColor(blush);
        SimpleGraphics.fillCircle(283, 325, 20);
        SimpleGraphics.fillCircle(447, 325, 20);

        List<double[]> nose = List.of(new double[]{357, 318}, new double[]{364, 325}, new double[]{371, 318});
        List<double[]> smile = List.of(new double[]{347, 330}, new double[]{364, 340}, new double[]{381, 330});
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(2);
        SimpleGraphics.drawSmoothCurve(nose);
        SimpleGraphics.drawSmoothCurve(smile);

        // Crossed paws resting on the lap, plus a peek of crossed feet at the base.
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(30);
        SimpleGraphics.drawLine(300, 400, 410, 425);
        SimpleGraphics.drawLine(430, 400, 320, 425);
        SimpleGraphics.setOutlineColor(cream);
        SimpleGraphics.setLineThickness(23);
        SimpleGraphics.drawLine(300, 400, 410, 425);
        SimpleGraphics.drawLine(430, 400, 320, 425);
        SimpleGraphics.setFillColor(cream);
        SimpleGraphics.fillCircle(300, 400, 12);
        SimpleGraphics.fillCircle(410, 425, 12);
        SimpleGraphics.fillCircle(430, 400, 12);
        SimpleGraphics.fillCircle(320, 425, 12);
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(3);
        SimpleGraphics.drawCircle(300, 400, 12);
        SimpleGraphics.drawCircle(410, 425, 12);
        SimpleGraphics.drawCircle(430, 400, 12);
        SimpleGraphics.drawCircle(320, 425, 12);

        SimpleGraphics.setFillColor(cream);
        SimpleGraphics.fillCircle(255, 470, 18);
        SimpleGraphics.fillCircle(475, 470, 18);
        SimpleGraphics.setOutlineColor("black");
        SimpleGraphics.setLineThickness(3);
        SimpleGraphics.drawCircle(255, 470, 18);
        SimpleGraphics.drawCircle(475, 470, 18);
    }

    public static void main(String[] args) {
        // Canvas dimensions match the reference photo (736 x 559).
        SimpleGraphics.start(MyPicture::drawPicture, 736, 559);
    }
}
