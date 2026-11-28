/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class192;
import manthe.Class281;
import manthe.Class525;
import org.lwjgl.opengl.GL11;

public class Class309
extends Class281 {
    public Class309(Object object) {
        super(object);
    }

    public int d(String string, double d3, double d4, int n) {
        if (Class192.c() > 13) {
            return Class309.a.M().field_15.a(this.b, string, 130.0f, (float)d4, n);
        }
        return Class309.a.M().field_15.a(this.b, string, 130, (int)d4, n);
    }

    public int d(String string, double d3, double d4, Color color) {
        return this.d(string, 130.0, d4, color.getRGB());
    }

    public int c(String string, double d3, double d4, int n) {
        return Class309.a.M().field_15.b(this.b, string, 130, (int)d4, n);
    }

    public int c(String string, double d3, double d4, Color color) {
        return this.c(string, 130.0, d4, color.getRGB());
    }

    public int a(String string, double d3, double d4, int n, double d5) {
        double d6 = 1.0 / d5;
        GL11.glScaled((double)d5, (double)d5, (double)d5);
        int n6 = this.c(string, 130.0 * d6, d4 * d6, n);
        GL11.glScaled((double)d6, (double)d6, (double)d6);
        return n6;
    }

    public int c(String string) {
        return Class309.a.M().field_15.a(this.b, string);
    }

    public int a(String string, double d3, double d4, int n) {
        return this.c(string, (double)(130 - this.c(string) / 2), (double)((int)d4), n);
    }

    public int b(String string, double d3, double d4, int n) {
        return this.d(string, 130.0 - (double)(this.c(string) / 2), d4, n);
    }

    public int a(String string, double d3, double d4, Color color) {
        return this.a(string, 130.0, d4, color.getRGB());
    }

    public int b(String string, double d3, double d4, Color color) {
        return this.b(string, 130.0, d4, color.getRGB());
    }

    public int f() {
        return Class309.a.M().field_15.d(this.b);
    }

    public int h() {
        return this.f() / 2;
    }

    public Class525 g() {
        return new Class525(Class309.a.M().field_15.a(this.b));
    }

    public int b(String string) {
        return this.f();
    }

    public double a(String string) {
        return this.h();
    }

    public float a(Object object) {
        return Class309.a.M().field_15.c(object);
    }

    public float b(Object object) {
        return Class309.a.M().field_15.b(object);
    }

    public void c(Object object, float f10) {
        Class309.a.M().field_15.c(object, f10);
    }

    public void a(Object object, float f10) {
        Class309.a.M().field_15.a(object, f10);
    }

    public void b(Object object, float f10) {
        Class309.a.M().field_15.b(object, f10);
    }
}

