/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1405;
import manthe.Class154;
import manthe.Class281;
import manthe.Class404;
import manthe.Class761;
import manthe.Class938;

public class Class762
extends Class761 {
    public static Class404 field_0;
    static double field_1;
    static boolean field_2;
    private static Class404 field_3;
    private static float field_4;
    private static float field_5;
    private static boolean field_6;
    private static Class281[] field_7;

    public Class762(Class404 class404, int n) {
        field_0 = class404;
        if (n == Class154.field_0) {
            field_2 = false;
            field_4 = field_0.U();
            field_5 = field_0.K();
            field_6 = field_0.v();
            field_1 = field_0.Y().l();
        }
        this.a = n;
    }

    public static float getRotationYaw() {
        return field_4;
    }

    public static void setRotationYaw(float f10) {
        field_4 = f10;
    }

    public static float getRotationPitch() {
        return field_5;
    }

    public static void setRotationPitch(float f10) {
        field_5 = f10;
    }

    public static boolean isOnGround() {
        return field_6;
    }

    public static void setOnGround(boolean bl) {
        field_6 = bl;
    }

    public static double getY() {
        return field_1;
    }

    public static void setY(double d3) {
        field_1 = d3;
    }

    public static void setShouldAlwaysSend(boolean bl) {
    }

    public static boolean shouldAlwaysSend() {
        return field_2;
    }

    @Override
    public boolean fire() {
        for (Class1405 class1405 : Class938.field_6.H().e()) {
            if (!class1405.N()) continue;
            class1405.a(this);
        }
        if (this.a == Class154.field_0) {
            field_3 = field_0.m();
            if (Class762.shouldAlwaysSend()) {
                field_0.b(new Class404(null));
            }
        } else {
            field_0.b(field_3);
        }
        return this.d();
    }

    public static void a(Class281[] class281Array) {
        field_7 = class281Array;
    }

    public static Class281[] e() {
        return field_7;
    }

    static {
        if (Class762.e() != null) {
            Class762.a(new Class281[4]);
        }
    }
}

