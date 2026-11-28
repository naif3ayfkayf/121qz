/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class407;

public class Class471
extends Class407<Color> {
    private Color field_0;
    private Color field_1;
    private int field_2;
    private int field_3;
    private int field_4;
    private int field_5;
    private int field_6;
    private int field_7;
    private int field_8;
    private int field_9;
    private static String[] field_10;

    public Class471(double d3, Color color, Color color2) {
        super(d3);
        this.field_0 = color;
        this.field_1 = color2;
        this.field_2 = color.getRed();
        this.field_3 = color.getGreen();
        this.field_4 = color.getBlue();
        this.field_5 = color.getAlpha();
        this.field_6 = color2.getRed() - this.field_2;
        this.field_7 = color2.getGreen() - this.field_3;
        this.field_8 = color2.getBlue() - this.field_4;
        this.field_9 = color2.getAlpha() - this.field_5;
    }

    public Color q() {
        double d3 = this.l();
        if (d3 == 0.0) {
            return this.field_0;
        }
        if (d3 == 100.0) {
            return this.field_1;
        }
        int n = this.field_2 + (int)(this.l() * (double)this.field_6 / 100.0);
        int n6 = this.field_3 + (int)(this.l() * (double)this.field_7 / 100.0);
        int n10 = this.field_4 + (int)(this.l() * (double)this.field_8 / 100.0);
        int n11 = this.field_5 + (int)(this.l() * (double)this.field_9 / 100.0);
        return new Color(n, n6, n10, n11);
    }

    public void b(Color color) {
        this.field_0 = color;
        this.field_2 = color.getRed();
        this.field_3 = color.getGreen();
        this.field_4 = color.getBlue();
        this.field_5 = color.getAlpha();
        this.field_6 = this.field_1.getRed() - this.field_2;
        this.field_7 = this.field_1.getGreen() - this.field_3;
        this.field_8 = this.field_1.getBlue() - this.field_4;
        this.field_9 = this.field_1.getAlpha() - this.field_5;
    }

    public void a(Color color) {
        this.field_1 = color;
        this.field_6 = color.getRed() - this.field_2;
        this.field_7 = color.getGreen() - this.field_3;
        this.field_8 = color.getBlue() - this.field_4;
        this.field_9 = color.getAlpha() - this.field_5;
    }

    public Color n() {
        return this.field_0;
    }

    public Color p() {
        return this.field_1;
    }

    @Override
    public Object f() {
        return this.q();
    }

    public static void a(String[] stringArray) {
        field_10 = stringArray;
    }

    public static String[] o() {
        return field_10;
    }

    static {
        if (Class471.o() == null) {
            Class471.a(new String[5]);
        }
    }
}

