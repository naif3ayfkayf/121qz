/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;

public class Class1199 {
    public final static int field_0 = 1;
    public final static int field_1 = 2;
    public final static int field_2 = 1;
    public final static int field_3 = 2;
    public final static int field_4 = 513;
    public final static int field_5 = 514;
    public final static int field_6 = 516;
    public final static int field_7 = 517;

    public static boolean e() {
        return (Class1.gks(1) & 0x100) != 0;
    }

    public static boolean f() {
        return (Class1.gks(2) & 0x100) != 0;
    }

    public static void a() {
        Class1.smd(1, 513);
    }

    public static void d() {
        Class1.smd(1, 514);
    }

    public static void c() {
        Class1.smd(2, 516);
    }

    public static void b() {
        Class1.smd(2, 517);
    }

    public static void b(int n) {
        if (n == 0) {
            Class1199.a();
        }
        if (n == 1) {
            Class1199.c();
        }
    }

    public static void a(int n) {
        if (n == 0) {
            Class1199.d();
        }
        if (n == 1) {
            Class1199.b();
        }
    }
}

