/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.concurrent.atomic.AtomicBoolean;

public class tV {
    public int a;
    public int b;
    public int f;
    public int g;
    public Color c;
    private final AtomicBoolean e;
    private static int[] d;

    public tV(int n, int n6, int n10, int n11, Color color, AtomicBoolean atomicBoolean) {
        this.a = n;
        this.b = n6;
        this.f = n10;
        this.g = n11;
        this.c = color;
        this.e = atomicBoolean;
    }

    public tV(int n, int n6, int n10, int n11, Color color) {
        this(n, n6, n10, n11, color, null);
    }

    public boolean a() {
        if (this.e == null) {
            return true;
        }
        return this.e.get();
    }

    public static void b(int[] nArray) {
        d = nArray;
    }

    public static int[] b() {
        return d;
    }

    static {
        if (tV.b() != null) {
            tV.b(new int[2]);
        }
    }
}

