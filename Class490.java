/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class281;
import manthe.Class920;

public class Class490
extends Class281 {
    public Class490(Object object) {
        super(object);
    }

    public static Class490 b(double d3, double d4, double d5) {
        return new Class490(Class490.a.M().field_21.a(d3, d4, d5));
    }

    public Class490 a(double d3) {
        return Class490.b(this.g() * d3, this.h() * d3, this.f() * d3);
    }

    public Class490 c(Class490 class490) {
        return this.a(class490.g(), class490.h(), class490.f());
    }

    public Class490 a(double d3, double d4, double d5) {
        return new Class490(Class490.a.M().field_21.a(this.b, d3, d4, d5));
    }

    public double g() {
        return Class490.a.M().field_21.c(this.b);
    }

    public double h() {
        return Class490.a.M().field_21.a(this.b);
    }

    public double f() {
        return Class490.a.M().field_21.b(this.b);
    }

    public double a(Class490 class490) {
        return Class490.a.M().field_21.a(this.b, class490.a());
    }

    public double b(Class490 class490) {
        return Class490.a.M().field_21.b(this.b, class490.a());
    }

    @Override
    public String toString() {
        return "[" + this.g() + "," + this.h() + "," + this.f() + "]";
    }

    public Class920 i() {
        return new Class920(this.g(), this.h(), this.f());
    }
}

