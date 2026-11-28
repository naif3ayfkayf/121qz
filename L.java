/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;

public class L
extends Color {
    private int b = super.getRed();
    private int c = super.getGreen();
    private int a = super.getBlue();
    private int d;

    public L(int n) {
        super(n);
        this.d = 255;
    }

    public L(Color color) {
        super(color.getRGB(), true);
        this.d = super.getAlpha();
    }

    public L(int n, int n6, int n10, int n11) {
        super(n, n6, n10, n11);
        this.d = super.getAlpha();
    }

    @Override
    public int getRed() {
        return this.b;
    }

    @Override
    public int getGreen() {
        return this.c;
    }

    @Override
    public int getBlue() {
        return this.a;
    }

    @Override
    public int getAlpha() {
        return this.d;
    }

    public void c(int n) {
        this.b = n;
    }

    public void b(int n) {
        this.c = n;
    }

    public void a(int n) {
        this.a = n;
    }

    public void d(int n) {
        this.d = n;
    }

    public void a(Color color) {
        this.b = color.getRed();
        this.c = color.getGreen();
        this.a = color.getBlue();
        this.d = color.getAlpha();
    }

    public int a() {
        return (this.d & 0xFF) << 24 | (this.b & 0xFF) << 16 | (this.c & 0xFF) << 8 | (this.a & 0xFF) << 0;
    }
}

