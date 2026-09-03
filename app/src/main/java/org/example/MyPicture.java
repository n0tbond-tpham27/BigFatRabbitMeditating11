package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * MyPicture.java
 * --------------
 * Write the code to draw your scene here. Most of your changes should go inside
 * the drawPicture method below, unless you're defining additional methods or
 * variables to help organize your code.
 *
 * If you want to enhance the functionality of the drawing library itself (e.g. add
 * a new shape function), put that in SimpleGraphics.java instead.
 *
 * The scene: a big round rabbit meditating on a grassy hill, drawn to match the
 * reference picture (736 x 559).
 *
 * Two tricks are used over and over below, so they're worth knowing up front:
 *
 *  1. "Ink first, cream second." Every part of the rabbit is drawn twice -- once in
 *     black with a very fat pen (which spills OUTLINE pixels out past the shape) and
 *     once in cream on top. What's left showing of the black is a neat outline. Doing
 *     the black passes for a whole body part *before* any of the cream ones lets two
 *     overlapping shapes melt into one silhouette with no seam between them.
 *
 *  2. Symmetry for free. Most of the rabbit is a mirror image of itself, so shapes are
 *     described once for the right (or left) side and then flipped with mirror(...) or
 *     mirrorHalf(...) rather than typed out twice.
 */
public class MyPicture {

    // ----- the scene's palette, sampled from the reference picture -----
    private static final String SKY_TOP    = "#71e8ff";
    private static final String SKY_LOW    = "#b7f2fd";
    private static final String CLOUD      = "#fefffa";
    private static final String GRASS      = "#8cd605";
    private static final String GRASS_DARK = "#5aa300";
    private static final String LEAF_LIGHT = "#3eb707";
    private static final String LEAF_DARK  = "#33a00c";
    private static final String BARK       = "#514400";
    private static final String DIRT       = "#ec7433";
    private static final String MAT        = "#fdf8e4";
    private static final String CREAM      = "#fbf0d2";
    private static final String PINK       = "#f4cacc";
    private static final String INK        = "black";

    /** How far the black rim sticks out past each of the rabbit's shapes. */
    private static final double OUTLINE = 6;

    /** The rabbit is symmetric about this line; everything mirrors around it. */
    private static final double CENTER = 368.5;

    public static void drawPicture(double width, double height) {
        drawSky();
        drawClouds();
        drawBird();
        drawHill();
        drawGrassTufts();
        drawTree();
        drawRabbit();
    }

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
        
    // ================================ background ================================

    /** Sky: a pale band along the horizon fading up into a stronger blue. */
    private static void drawSky() {
        SimpleGraphics.fillBackground(SKY_LOW);
        SimpleGraphics.fillGradientRectangle(0, 0, 736, 205, SKY_TOP, SKY_LOW);
    }

    /** Two flat-bottomed cartoon clouds: one big one behind the ears, one clipped by the corner. */
    private static void drawClouds() {
        List<double[]> bigCloud = List.of(
            p(268, 150), p(270, 132), p(285, 120), p(304, 122), p(320, 131),
            p(333, 112), p(352,  99), p(378,  84), p(410,  80), p(438,  88), p(454, 105),
            p(470,  97), p(492, 101), p(506, 117), p(521, 123), p(537, 121), p(550, 133),
            p(556, 150), p(500, 152), p(440, 153), p(380, 153), p(320, 152));

        // Runs off the top-right corner of the canvas, so several points sit outside it.
        List<double[]> cornerCloud = List.of(
            p(474,  30), p(500,  27), p(520,  29), p(545,  22), p(570,  25), p(596,  14),
            p(624,   6), p(656,  -2), p(700,  -4), p(770, -10), p(770,  32), p(700,  34),
            p(650,  33), p(600,  34), p(540,  34), p(505,  33));

        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(3);
        for (List<double[]> cloud : List.of(bigCloud, cornerCloud)) {
            SimpleGraphics.setFillColor(CLOUD);
            SimpleGraphics.fillSmoothShape(cloud);
            SimpleGraphics.drawSmoothShape(cloud);
        }
    }

        // ----- Small rolled mat resting against the tree -----
        SimpleGraphics.setFillColor("#c9b48f");
        SimpleGraphics.fillCircle(30, 300, 45);
        SimpleGraphics.setFillColor("#c0392b");
        SimpleGraphics.fillTriangle(0, 265, 45, 285, 0, 315);
        drawGrass();
        drawRabbit();
    /** A single bird, far enough away to be two pen strokes. */
    private static void drawBird() {
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(1.5);
        SimpleGraphics.drawZigZagCurve(List.of(p(639, 95), p(643, 99), p(647, 94)));
    }

    /** The hill: one big green shape whose top edge is the gently curving horizon. */
    private static void drawHill() {
        List<double[]> horizon = List.of(
            p(-60, 209), p(60, 203), p(180, 196), p(300, 193),
            p(420, 194), p(540, 200), p(660, 210), p(796, 223));

        // Extra corner points drag the rest of the shape well off-canvas, so only the
        // horizon curve above is actually visible.
        List<double[]> hill = new ArrayList<>(horizon);
        hill.add(p(796, 400));
        hill.add(p(796, 640));
        hill.add(p(-60, 640));
        hill.add(p(-60, 400));

        SimpleGraphics.setFillColor(GRASS);
        SimpleGraphics.fillSmoothShape(hill);
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(3.5);
        SimpleGraphics.drawSmoothCurve(horizon);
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
    /** Little tufts of darker grass, thinning out and shrinking towards the horizon. */
    private static void drawGrassTufts() {
        Random rng = new Random(7);       // fixed seed: the same scatter every run
        SimpleGraphics.setOutlineColor(GRASS_DARK);
        SimpleGraphics.setLineThickness(2);

        for (int i = 0; i < 120; i++) {
            double depth = rng.nextDouble();
            double y = 205 + 355 * depth * depth;   // squaring crowds them near the horizon
            double x = -20 + rng.nextDouble() * 776;
            drawTuft(x, y, 3 + 5.5 * depth, rng);
        }
    }

    /** One tuft: a few short blades of grass leaning slightly different ways. */
    private static void drawTuft(double x, double y, double size, Random rng) {
        int blades = 2 + rng.nextInt(2);
        for (int i = 0; i < blades; i++) {
            double bladeX = x + i * size * 0.6;
            double lean = (rng.nextDouble() - 0.5) * size * 0.5;
            SimpleGraphics.drawSmoothCurve(List.of(
                p(bladeX, y),
                p(bladeX + lean * 0.35, y - size * 0.55),
                p(bladeX + lean, y - size)));
        }
    }

    /** The tree in the top-left corner: most of the canopy is off-canvas. */
    private static void drawTree() {
        List<double[]> mound = List.of(
            p(-40, 252), p(-4, 250), p(30, 258), p(48, 275),
            p(40, 293), p(10, 303), p(-40, 305));
        SimpleGraphics.setFillColor(DIRT);
        SimpleGraphics.fillSmoothShape(mound);

        List<double[]> trunk = List.of(
            p(-40, 84), p(0, 84), p(18, 96), p(34, 118), p(44, 142),
            p(45, 175), p(44, 208), p(38, 222), p(-40, 226));
        SimpleGraphics.setFillColor(BARK);
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(4);
        SimpleGraphics.fillSmoothShape(trunk);
        SimpleGraphics.drawSmoothShape(trunk);

        // Canopy: a lumpy blob, dark underneath with a lighter top catching the sun.
        List<double[]> canopy = List.of(
            p(-40,  96), p(  6,  86), p( 26, 100), p( 40, 114), p( 56, 128), p( 74, 140),
            p( 92, 132), p(110, 138), p(128, 128), p(148, 134), p(166, 143), p(184, 131),
            p(202, 137), p(220, 141), p(238, 126), p(254, 132), p(270, 118), p(278,  98),
            p(270,  76), p(277,  56), p(262,  38), p(240,  30), p(216,  16), p(196,  12),
            p(172,   2), p(138, -15), p( 88, -25), p( 28, -32), p(-40, -24));
        SimpleGraphics.setFillColor(LEAF_DARK);
        SimpleGraphics.fillSmoothShape(canopy);
        SimpleGraphics.setFillColor(LEAF_LIGHT);
        SimpleGraphics.fillSmoothShape(List.of(
            p(-40, -30), p( 60, -30), p(140, -16), p(200,   6), p(240,  34),
            p(256,  60), p(238,  76), p(198,  72), p(158,  74), p(118,  52),
            p( 68,  44), p( 18,  40), p(-40,  36)));
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(3);
        SimpleGraphics.drawSmoothShape(canopy);

        // A rolled-up mat left leaning against the trunk.
        List<double[]> mat = List.of(
            p(-40, 212), p(-6, 209), p(26, 216), p(44, 232),
            p(36, 252), p(6, 262), p(-40, 262));
        SimpleGraphics.setFillColor(MAT);
        SimpleGraphics.setLineThickness(3.5);
        SimpleGraphics.fillSmoothShape(mat);
        SimpleGraphics.drawSmoothShape(mat);
        SimpleGraphics.setLineThickness(2.5);
        SimpleGraphics.drawSmoothCurve(List.of(p(-40, 226), p(0, 223), p(24, 231), p(33, 243)));
    }

    // ================================= the rabbit =================================

    /**
     * Parts are drawn back to front: arms (which disappear behind the body), then the
     * ears (whose bases the head hides), then the body, its face, and finally the
     * crossed legs sitting in front of everything.
     */
    private static void drawRabbit() {
        drawArms();
        drawEars();
        drawBody();
        drawFace();
        drawCrossedLegs();
    }

    // Where each hand's thumb-and-finger circle sits.
    private static final double[] RING = p(115, 316);
    private static final double RING_HOLE = 10.5;

    /** Both arms, raised into a meditation pose with the fingertips touching. */
    private static void drawArms() {
        List<double[]> armPath = List.of(
            p(198, 411), p(168, 402), p(140, 391), p(118, 376), p(106, 357));

        // A hand: the two V notches in this outline are what separate the fingers. The
        // black rim closes the bottom of each notch up into a wedge all by itself, and
        // only their wide-open tops stay clear enough for the background to show.
        List<double[]> hand = List.of(
            p( 92, 358), p( 86, 350), p( 76, 341), p( 66, 333), p( 59, 324), p( 55, 313),
            p( 59, 302), p( 66, 296),                                  // little finger
            p( 73, 303), p( 79, 313), p( 86, 302), p( 94, 295),        // next finger
            p(102, 300), p(107, 307), p(114, 299), p(122, 292),        // finger making the ring
            p(131, 296), p(138, 301), p(143, 310), p(144, 320), p(140, 332), p(133, 342),
            p(126, 351), p(120, 358));

        // Black pass for both arms and both hands...
        SimpleGraphics.setFillColor(INK);
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(32 + OUTLINE * 2);
        SimpleGraphics.drawSmoothCurve(armPath);
        SimpleGraphics.drawSmoothCurve(mirror(armPath));
        inkShape(hand);
        inkShape(mirror(hand));

        // ...then the cream pass over the top, which joins each hand to its arm.
        SimpleGraphics.setFillColor(CREAM);
        SimpleGraphics.setOutlineColor(CREAM);
        SimpleGraphics.setLineThickness(32);
        SimpleGraphics.drawSmoothCurve(armPath);
        SimpleGraphics.drawSmoothCurve(mirror(armPath));
        SimpleGraphics.fillSmoothShape(hand);
        SimpleGraphics.fillSmoothShape(mirror(hand));

        drawHandDetails(RING);
        drawHandDetails(mirror(RING));
    }

    /** The circle a hand's thumb and finger make -- a real hole, not a drawn ring. */
    private static void drawHandDetails(double[] ring) {
        // The finger circle is a real hole, so punch the grass back through it.
        SimpleGraphics.setFillColor(INK);
        SimpleGraphics.fillCircle(ring[0], ring[1], RING_HOLE + OUTLINE);
        SimpleGraphics.setFillColor(GRASS);
        SimpleGraphics.fillCircle(ring[0], ring[1], RING_HOLE);

    }

    /** Tall thin ears, touching in the middle, each with a pink inner ear. */
    private static void drawEars() {
        List<double[]> ear = List.of(
            p(348, 112), p(356, 121), p(360, 134), p(362, 152), p(363, 172), p(363, 192),
            p(363, 216), p(348, 220), p(335, 216), p(334, 192), p(334, 170), p(336, 150),
            p(339, 133), p(343, 119));
        List<double[]> innerEar = List.of(
            p(347, 124), p(351, 137), p(351, 149), p(349, 161), p(348, 174), p(347, 188),
            p(345, 200), p(341, 208), p(336, 193), p(334, 177), p(336, 159), p(340, 143),
            p(343, 131));

        inkShape(ear);
        inkShape(mirror(ear));
        SimpleGraphics.setFillColor(CREAM);
        SimpleGraphics.fillSmoothShape(ear);
        SimpleGraphics.fillSmoothShape(mirror(ear));
        SimpleGraphics.setFillColor(PINK);
        SimpleGraphics.fillSmoothShape(innerEar);
        SimpleGraphics.fillSmoothShape(mirror(innerEar));
    }

    /** Head, tummy and the wide seated base, all one pear-shaped silhouette. */
    private static void drawBody() {
        List<double[]> body = mirrorHalf(List.of(
            p(CENTER, 199), p(405, 201), p(428, 207), p(447, 215), p(461, 224), p(472, 236),
            p(481, 252), p(487, 270), p(491, 290), p(493, 312), p(496, 338), p(501, 358),
            p(511, 372), p(526, 386), p(541, 400), p(550, 417), p(553, 437), p(551, 455),
            p(543, 470), p(526, 481), p(497, 489), p(452, 495), p(408, 498), p(CENTER, 499)));

        inkShape(body);
        SimpleGraphics.setFillColor(CREAM);
        SimpleGraphics.fillSmoothShape(body);
    }

    private static void drawFace() {
        // The two long creases sweeping down from the base of each ear.
        List<double[]> brow = List.of(
            p(330, 209), p(322, 217), p(306, 222), p(293, 231),
            p(285, 243), p(280, 256), p(279, 268));
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(3.5);
        SimpleGraphics.drawSmoothCurve(brow);
        SimpleGraphics.drawSmoothCurve(mirror(brow));

        drawEye(326);
        drawEye(411);
        drawCheek(289);
        drawCheek(448);

        // Mouth: one stroke across, and one that hooks down and back up like a "し".
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(5);
        SimpleGraphics.drawSmoothCurve(List.of(p(355, 324), p(365, 321), p(377, 324), p(388, 327)));
        SimpleGraphics.drawSmoothCurve(List.of(
            p(371, 313), p(368, 326), p(365, 336), p(370, 342), p(377, 343)));
    }

    /** One eye: a black bead with a tall highlight and a smaller one below it. */
    private static void drawEye(double x) {
        SimpleGraphics.setFillColor(INK);
        SimpleGraphics.fillEllipse(x, 291, 13.5, 14);
        SimpleGraphics.setFillColor("white");
        SimpleGraphics.fillEllipse(x - 1, 286, 3, 5.5);
        SimpleGraphics.fillEllipse(x - 4, 299, 2.5, 3);
    }

    /** One blushing cheek, with three little scratch marks across it. */
    private static void drawCheek(double x) {
        SimpleGraphics.setFillColor(PINK);
        SimpleGraphics.fillEllipse(x, 318, 25, 18);
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(3.5);
        for (int i = -1; i <= 1; i++) {
            SimpleGraphics.drawLine(x + i * 14 + 2, 309, x + i * 14 - 1, 323);
        }
    }

    /** Two shins folded across each other, the right one lying on top. */
    private static void drawCrossedLegs() {
        List<double[]> shin = List.of(
            p(254, 406), p(298, 444), p(348, 469), p(398, 481), p(436, 484));

        drawShin(shin);
        drawShin(mirror(shin));
        drawToes(254, false);
        drawToes(mirror(p(254, 0))[0], true);
    }

    /** One shin: fat black stroke, then a slightly thinner cream one inside it. */
    private static void drawShin(List<double[]> path) {
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(28 + OUTLINE * 2);
        SimpleGraphics.drawSmoothCurve(path);
        SimpleGraphics.setOutlineColor(CREAM);
        SimpleGraphics.setLineThickness(28);
        SimpleGraphics.drawSmoothCurve(path);
    }

    /** Three toes on the paw at the end of a shin. */
    private static void drawToes(double pawX, boolean flipped) {
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(4);
        int direction = flipped ? -1 : 1;
        for (int i = 0; i < 3; i++) {
            double x = pawX + direction * (i * 11 - 10);
            SimpleGraphics.drawLine(x, 392, x - direction * 3, 407);
        }
    }

    // ================================== helpers ==================================

    /** Shorthand for one point, so long lists of coordinates stay readable. */
    private static double[] p(double x, double y) {
        return new double[]{x, y};
    }

    /** The same point, flipped to the rabbit's other side. */
    private static double[] mirror(double[] point) {
        return p(2 * CENTER - point[0], point[1]);
    }

    /** The same shape or path, flipped to the rabbit's other side. */
    private static List<double[]> mirror(List<double[]> points) {
        List<double[]> flipped = new ArrayList<>();
        for (double[] point : points) {
            flipped.add(mirror(point));
        }
        return flipped;
    }

    /**
     * Builds a whole symmetric outline out of just its right-hand half, listed from the
     * top of the shape to the bottom. The first and last points sit on the mirror line
     * and so are used only once.
     */
    private static List<double[]> mirrorHalf(List<double[]> rightHalf) {
        List<double[]> whole = new ArrayList<>(rightHalf);
        for (int i = rightHalf.size() - 2; i > 0; i--) {
            whole.add(mirror(rightHalf.get(i)));
        }
        return whole;
    }

    /**
     * Lays down the black rim a shape sits inside: the shape is filled black *and*
     * outlined with a pen fat enough to spill OUTLINE pixels past its edge. Filling the
     * same shape in cream afterwards leaves that spill showing as the outline.
     */
    private static void inkShape(List<double[]> points) {
        SimpleGraphics.setFillColor(INK);
        SimpleGraphics.setOutlineColor(INK);
        SimpleGraphics.setLineThickness(OUTLINE * 2);
        SimpleGraphics.fillSmoothShape(points);
        SimpleGraphics.drawSmoothShape(points);
    }

    public static void main(String[] args) {
        // Canvas dimensions match the reference photo (736 x 559).
        SimpleGraphics.start(MyPicture::drawPicture, 736, 559);
    }
}
