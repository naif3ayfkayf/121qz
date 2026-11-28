/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class193;
import manthe.Class473;
import manthe.Class509;

public class Class220 {
    private final int field_0;
    private final int field_1;
    private final int field_2;
    private static String field_3;

    public Class220(int n, int n6, int n10) {
        this.field_0 = n;
        this.field_1 = n6;
        this.field_2 = n10;
    }

    public Class220(double d3, double d4, double d5) {
        this(Class193.c(d3), Class193.c(d4), Class193.c(d5));
    }

    public static Class220 a(Class473 class473) {
        return new Class220(class473.h(), class473.f(), class473.g());
    }

    public int d() {
        return this.field_0;
    }

    public int c() {
        return this.field_1;
    }

    public int a() {
        return this.field_2;
    }

    public Class220 a(Class509 class509) {
        return new Class220(this.d() + class509.i(), this.c() + class509.j(), this.a() + class509.k());
    }

    public Class220 a(int n, int n6, int n10) {
        return new Class220(this.d() + n, this.c() + n6, this.a() + n10);
    }

    public static void b(String string) {
        field_3 = string;
    }

    public static String b() {
        return field_3;
    }

    static {
        if (Class220.b() == null) {
            Class220.b("HAs3");
        }
    }
}

