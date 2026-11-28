/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.a;

public class u5 {
    public final static int e = 1;
    public final static int a = 2;
    public final static int d = 1;
    public final static int b = 2;
    public final static int g = 513;
    public final static int c = 514;
    public final static int f = 516;
    public final static int h = 517;

    public static boolean e() {
        return (a.a.gks(1) & 0x100) != 0;
    }

    public static boolean f() {
        return (a.a.gks(2) & 0x100) != 0;
    }

    public static void a() {
        a.a.smd(1, 513);
    }

    public static void d() {
        a.a.smd(1, 514);
    }

    public static void c() {
        a.a.smd(2, 516);
    }

    public static void b() {
        a.a.smd(2, 517);
    }

    public static void b(int n) {
        if (n == 0) {
            u5.a();
        }
        if (n == 1) {
            u5.c();
        }
    }

    public static void a(int n) {
        if (n == 0) {
            u5.d();
        }
        if (n == 1) {
            u5.b();
        }
    }
}

