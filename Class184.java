/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;

public class Class184
extends Color {
    private int field_0 = super.getRed();
    private int field_1 = super.getGreen();
    private int field_2 = super.getBlue();
    private int field_3;

    public Class184(int n) {
        super(n);
        this.field_3 = 255;
    }

    public Class184(Color color) {
        super(color.getRGB(), true);
        this.field_3 = super.getAlpha();
    }

    public Class184(int n, int n6, int n10, int n11) {
        super(n, n6, n10, n11);
        this.field_3 = super.getAlpha();
    }

    @Override
    public int getRed() {
        return this.field_0;
    }

    @Override
    public int getGreen() {
        return this.field_1;
    }

    @Override
    public int getBlue() {
        return this.field_2;
    }

    @Override
    public int getAlpha() {
        return this.field_3;
    }

    public void c(int n) {
        this.field_0 = n;
    }

    public void b(int n) {
        this.field_1 = n;
    }

    public void a(int n) {
        this.field_2 = n;
    }

    public void d(int n) {
        this.field_3 = n;
    }

    public void a(Color color) {
        this.field_0 = color.getRed();
        this.field_1 = color.getGreen();
        this.field_2 = color.getBlue();
        this.field_3 = color.getAlpha();
    }

    public int a() {
        return (this.field_3 & 0xFF) << 24 | (this.field_0 & 0xFF) << 16 | (this.field_1 & 0xFF) << 8 | (this.field_2 & 0xFF) << 0;
    }
}

