package de.coldessential;

import net.minecraft.client.gui.DrawContext;

public class Backgrounds {
    public static final String[] NAMES = {"Normal", "Sakura", "Silvester", "Schnee", "Sterne", "Aurora", "Galaxie", "Regen", "Glühwürmchen", "Synthwave", "Unterwasser"};

    // Kleines Menüfenster in der Mitte, Animationen bleiben darin
    public static void window(DrawContext c, int width, int height, int theme) {
        int l = width / 2 - 160, t = height / 2 - 110;
        c.fill(l - 1, t - 1, l + 321, t + 221, 0xFFFFD021);
        c.fill(l, t, l + 320, t + 220, 0xB0121626);
        c.enableScissor(l, t, l + 320, t + 220);
        c.getMatrices().pushMatrix();
        c.getMatrices().translate((float) l, (float) t);
        draw(c, 320, 220, theme);
        c.getMatrices().popMatrix();
        c.disableScissor();
    }

    public static void draw(DrawContext c, int w, int h, int theme) {
        double t = System.currentTimeMillis() % 1_000_000 / 1000.0;
        // Kein Hintergrundbild: die Welt bleibt sichtbar, nur die Animation liegt darüber
        switch (theme) {
            case 1 -> { tree(c, h); petals(c, w, h, t); }
            case 2 -> { pads(c, w, h, t); rockets(c, w, h, t); }
            case 3 -> { winter(c, w, h, t); snow(c, w, h, t); }
            case 4 -> stars(c, w, h, t);
            case 5 -> {
                c.fillGradient(0, 0, w, h, 0xF0020818, 0xF00A2440);
                int[] col = {0x40FFB0, 0x40C8FF, 0xA060FF};
                for (int i = 0; i < 3; i++) for (int x = 0; x < w; x += 2) {
                    int y = 30 + i * 35 + (int) (Math.sin(x / 45.0 + t * 0.6 + i * 2) * 22 + Math.sin(x / 13.0 - t) * 4);
                    c.fillGradient(x, y - 30, x + 2, y + 10, col[i], 0x80000000 | col[i]);
                }
                stars(c, w, h, t);
            }
            case 6 -> {
                c.fill(0, 0, w, h, 0xF0050210);
                stars(c, w, h, t);
                for (int i = 0; i < 700; i++) {
                    double r = rnd(i, 140), a = r / 24.0 + (i % 3) * 2.094 + t * 0.15 + rnd(i + 9, 50) / 90.0;
                    int x = w / 2 + (int) (Math.cos(a) * r), y = h / 2 + (int) (Math.sin(a) * r * 0.55);
                    c.fill(x, y, x + 2, y + 2, r < 40 ? 0xD0FFE8C0 : i % 2 == 0 ? 0xB0B080FF : 0xB060B0FF);
                }
            }
            case 7 -> {
                c.fillGradient(0, 0, w, h, 0xF0101822, 0xF0304458);
                for (int i = 0; i < 130; i++) {
                    int y = (int) ((rnd(i, h) + t * (150 + i % 60)) % h), x = rnd(i + 99, w);
                    c.fillGradient(x, y, x + 1, y + 9, 0x00A0C8FF, 0xB0C8E0FF);
                }
            }
            case 8 -> {
                c.fillGradient(0, 0, w, h, 0xF0040C14, 0xF0102818);
                for (int i = 0; i < 40; i++) {
                    int x = rnd(i, w) + (int) (Math.sin(t * 0.7 + i) * 18), y = rnd(i + 77, h) + (int) (Math.cos(t * 0.5 + i * 2) * 12);
                    int glow = (int) (110 + 100 * Math.sin(t * 2 + i));
                    c.fill(x - 2, y - 2, x + 4, y + 4, ((glow / 4) << 24) | 0xD8FF60);
                    c.fill(x, y, x + 2, y + 2, ((glow + 40) << 24) | 0xF4FFB0);
                }
            }
            case 9 -> {
                c.fillGradient(0, 0, w, h / 2, 0xF0100428, 0xF0FF4C9A);
                c.fill(0, h / 2, w, h, 0xF00C0220);
                for (int dy = -34; dy < 0; dy += 1) {
                    if (dy > -18 && dy % 4 == 0) continue;
                    int dx = (int) Math.sqrt(34 * 34 - dy * dy);
                    c.fill(w / 2 - dx, h / 2 + dy, w / 2 + dx, h / 2 + dy + 1, 0xFFFFC060);
                }
                for (int i = 0; i < 9; i++) {
                    double p = (i + t * 0.8) % 9 / 9;
                    int y = h / 2 + (int) (p * p * h / 2);
                    c.fill(0, y, w, y + 1, 0xC000E8FF);
                }
                for (int i = -8; i <= 8; i++) for (int y = h / 2; y < h; y += 2) {
                    int x = w / 2 + i * (6 + (y - h / 2) / 2);
                    c.fill(x, y, x + 1, y + 2, 0x9000E8FF);
                }
            }
            case 10 -> {
                c.fillGradient(0, 0, w, h, 0xF01478A8, 0xF0021830);
                for (int i = 0; i < 45; i++) {
                    int r = 2 + i % 4, y = h - (int) ((rnd(i, h) + t * (14 + r * 6)) % h), x = rnd(i + 5, w) + (int) (Math.sin(t + i) * 5);
                    c.fill(x, y - r, x + r, y - r + 1, 0xA0D0F8FF);
                    c.fill(x, y + 1, x + r, y + 2, 0xA0D0F8FF);
                    c.fill(x - 1, y - r + 1, x, y + 1, 0xA0D0F8FF);
                    c.fill(x + r, y - r + 1, x + r + 1, y + 1, 0xA0D0F8FF);
                }
            }
            default -> { }
        }
    }

    private static void moon(DrawContext c, int x, int y, int r, int color) {
        for (int dy = -r; dy <= r; dy++) {
            int dx = (int) Math.sqrt(r * r - dy * dy);
            c.fill(x - dx, y + dy, x + dx, y + dy + 1, color);
        }
    }

    private static void stars(DrawContext c, int w, int h, double t) {
        for (int i = 0; i < 90; i++) {
            int x = rnd(i + 7, w), y = rnd(i + 333, h * 2 / 3);
            c.fill(x, y, x + 1, y + 1, Math.sin(t * 2 + i) > 0 ? 0xFFFFFFFF : 0x60FFFFFF);
        }
    }

    private static int padX(int i, int w) {
        return i < 4 ? 14 + i * 22 : w - 82 + (i - 4) * 22;
    }

    private static void pads(DrawContext c, int w, int h, double t) {
        c.fill(0, h - 10, w, h, 0xFF15121F);
        for (int i = 0; i < 8; i++) {
            int x = padX(i, w);
            c.fill(x - 4, h - 22, x + 5, h - 10, 0xFF8A3B2E);
            c.fill(x - 4, h - 18, x + 5, h - 15, 0xFFE8C45A);
            double p = (t * 0.32 + i * 0.37) % 1.0;
            if (p > 0.92 || p < 0.1) { // Zündfunken und Rauch
                for (int k = 0; k < 8; k++) {
                    int dx = rnd(k + (int) (t * 25), 17) - 8, dy = rnd(k * 7 + (int) (t * 25), 9);
                    c.fill(x + dx, h - 22 - dy, x + dx + 2, h - 20 - dy, k % 2 == 0 ? 0xFFFFDD55 : 0x90BBBBCC);
                }
            }
        }
    }

    private static void tree(DrawContext c, int h) {
        c.fill(0, h - 12, 2000, h, 0xFF4E7A45);
        for (int y = h - 12; y > 70; y--) {
            int x = 26 + (int) (Math.sin(y / 25.0) * 5), half = 4 + Math.max(0, y - h + 45) / 5;
            c.fill(x - half, y, x + half, y + 1, 0xFF5B3A2E);
        }
        for (int k = 0; k < 40; k++) c.fill(28 + k, 110 - k / 2, 32 + k, 114 - k / 2, 0xFF5B3A2E);
        int[] col = {0xFFE778A8, 0xFFFF9EC4, 0xFFFFC2DA};
        for (int i = 0; i < 60; i++) moon(c, rnd(i, 95) - 5, 35 + rnd(i + 40, 70), 7 + rnd(i + 80, 7), col[i % 3]);
    }

    private static void winter(DrawContext c, int w, int h, double t) {
        int[] aurora = {0x55FFB0, 0x55D0FF, 0xB070FF};
        for (int i = 0; i < 3; i++) for (int x = 0; x < w; x += 3) {
            int y = 28 + i * 16 + (int) (Math.sin(x / 40.0 + t * 0.7 + i * 2) * 14);
            c.fillGradient(x, y, x + 3, y + 34, 0x70000000 | aurora[i], aurora[i]);
        }
        c.fill(0, h - 14, w, h, 0xFFE8F2FF);
        for (int x : new int[] {16, 50, 80, w - 20}) for (int r = 0; r < 42; r++) {
            int half = r % 14 + r / 4 + 1;
            c.fill(x - half, h - 58 + r, x + half, h - 57 + r, r % 14 < 3 ? 0xFFF4FAFF : 0xFF1F4D45);
        }
        int s = w - 60;
        moon(c, s, h - 24, 13, 0xFFFFFFFF);
        moon(c, s, h - 43, 9, 0xFFFFFFFF);
        c.fill(s - 4, h - 46, s - 2, h - 44, 0xFF111111);
        c.fill(s + 2, h - 46, s + 4, h - 44, 0xFF111111);
        c.fill(s, h - 42, s + 8, h - 40, 0xFFFF8A2A);
        c.fill(s - 9, h - 36, s + 9, h - 32, 0xFFD83A3A);
    }

    private static void image(DrawContext c, String name, int w, int h) {
        c.drawTexture(net.minecraft.client.gl.RenderPipelines.GUI_TEXTURED,
                net.minecraft.util.Identifier.of("coldessential", "textures/" + name + ".png"),
                0, 0, 0f, 0f, w, h, w, h);
    }

    // Fester Pseudozufall, damit jedes Teilchen seine Bahn behält
    private static int rnd(int i, int max) {
        return Math.floorMod((i * 0x9E3779B9) >>> 7, Math.max(1, max));
    }

    private static void snow(DrawContext c, int w, int h, double t) {
        for (int i = 0; i < 110; i++) {
            int r = 1 + (i % 9 == 0 ? 2 : i % 3 == 0 ? 1 : 0);
            int y = (int) ((rnd(i, h) + t * (8 + r * 9)) % (h + 10)) - 5;
            int x = rnd(i + 99, w) + (int) (Math.sin(t * 0.8 + i) * 9);
            int col = r == 1 ? 0xA0FFFFFF : 0xFFFFFFFF;
            c.fill(x - r, y, x + r + 1, y + 1, col);
            c.fill(x, y - r, x + 1, y + r + 1, col);
            if (r == 3) for (int d = -2; d <= 2; d++) {
                c.fill(x + d, y + d, x + d + 1, y + d + 1, col);
                c.fill(x + d, y - d, x + d + 1, y - d + 1, col);
            }
        }
    }

    private static void petals(DrawContext c, int w, int h, double t) {
        for (int i = 0; i < 55; i++) {
            int y = (int) ((rnd(i, h) + t * (16 + i % 5 * 4)) % (h + 12)) - 6;
            int x = (int) ((rnd(i + 99, w) + t * 14 + Math.sin(t * 1.5 + i) * 12) % w);
            int k = 1 + (int) (Math.abs(Math.sin(t * 2 + i)) * 3);
            c.fill(x + 1, y, x + 1 + k, y + 1, 0xFFFFD6E8);
            c.fill(x, y + 1, x + 2 + k, y + 3, 0xFFFFADD0);
            c.fill(x + 1, y + 3, x + 1 + k, y + 4, 0xFFF286B5);
            c.fill(x + 1 + k / 2, y + 4, x + 2 + k / 2, y + 5, 0xFFE0679C);
        }
    }

    private static void rockets(DrawContext c, int w, int h, double t) {
        int[] colors = {0xFF5555, 0xFFDD44, 0x55FF99, 0x55CCFF, 0xDD77FF};
        for (int i = 0; i < 8; i++) {
            double p = (t * 0.32 + i * 0.37) % 1.0;
            int x = padX(i, w), peak = h / 8 + rnd(i, h / 3);
            if (p < 0.5) {
                double q = p / 0.5;
                int y = h - 22 - (int) ((h - 22 - peak) * (1 - (1 - q) * (1 - q)));
                c.fill(x - 1, y, x + 2, y + 6, 0xFFE8E8F0);
                c.fill(x, y - 2, x + 1, y, 0xFFFF5555);
                for (int k = 1; k < 10; k++) {
                    int sx = x + rnd(k + (int) (t * 20), 3) - 1;
                    c.fill(sx, y + 4 + k * 3, sx + 1, y + 6 + k * 3, ((230 - k * 22) << 24) | 0xFFAA33);
                }
            } else {
                double e = (p - 0.5) / 0.5, grow = 1 - Math.pow(1 - e, 3);
                for (int k = 0; k < 32; k++) {
                    double a = k * Math.PI / 16, r = grow * (k % 2 == 0 ? 55 : 34);
                    for (int tail = 0; tail < 3; tail++) {
                        int px = x + (int) (Math.cos(a) * r * (1 - tail * 0.12));
                        int py = peak + (int) (Math.sin(a) * r * (1 - tail * 0.12) + e * e * 26);
                        int alpha = (int) (255 * (1 - e)) / (tail + 1);
                        if (alpha > 8) c.fill(px, py, px + 2, py + 2, (alpha << 24) | colors[i % 5]);
                    }
                }
            }
        }
    }

    private static void city(DrawContext c, int w, int h, double t) {
        c.fillGradient(0, 0, w, h, 0xFF1A1040, 0xFFE07A5F);
        stars(c, w, h / 2, t);
        moon(c, w - 50, 50, 20, 0xFFFFF0C8);
        for (int i = 0; i * 34 < w; i++) {
            int x = i * 34, top = h - h / 5 - rnd(i, h / 3);
            c.fill(x, top, x + 30, h, 0xFF0D0B1F);
            for (int y = top + 5; y < h - 4; y += 9) {
                for (int k = 0; k < 3; k++) {
                    boolean on = rnd(i * 97 + y * 13 + k + (int) (t / 3 + i) / 4, 3) == 0;
                    c.fill(x + 4 + k * 9, y, x + 8 + k * 9, y + 4, on ? 0xFFFFD877 : 0xFF221C3D);
                }
            }
        }
    }
}
