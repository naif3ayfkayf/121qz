/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class281;
import manthe.Class336;
import manthe.Class390;
import manthe.Class404;
import manthe.Class406;
import manthe.Class622;

public class Class386
extends Class281 {
    private static double field_0;
    private static double field_1;
    private static double field_2;

    public Class386(Object object) {
        super(object);
    }

    public static void l() {
        Class390 class390 = Class336.B();
        float f10 = Class336.O().g();
        field_0 = class390.T() + (class390.z() - class390.T()) * (double)f10;
        field_1 = class390.R() + (class390.l() - class390.R()) * (double)f10;
        field_2 = class390.X() + (class390.g() - class390.X()) * (double)f10;
    }

    public static Class386 k() {
        return new Class386(Class622.method_10(Class386.a.M().field_42));
    }

    public double m() {
        return field_0;
    }

    public double n() {
        return field_1;
    }

    public double j() {
        return field_2;
    }

    public float g() {
        return Class622.method_11(Class386.a.M().field_42, this.b);
    }

    public float i() {
        return Class622.method_12(Class386.a.M().field_42, this.b);
    }

    public double h() {
        return Class622.method_13(Class386.a.M().field_42, this.b);
    }

    public double o() {
        return Class622.method_14(Class386.a.M().field_42, this.b);
    }

    public double f() {
        return Class622.method_15(Class386.a.M().field_42, this.b);
    }

    public Class406 a(Class404 class404) {
        return new Class406(Class622.method_16(Class386.a.M().field_42, this.b, class404.a()));
    }
}

