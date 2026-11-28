/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.concurrent.atomic.AtomicBoolean;

public class Class1167 {
    public int field_0;
    public int field_1;
    public int field_2;
    public int field_3;
    public Color field_4;
    private final AtomicBoolean field_5;
    private static int[] field_6;

    public Class1167(int n, int n6, int n10, int n11, Color color, AtomicBoolean atomicBoolean) {
        this.field_0 = n;
        this.field_1 = n6;
        this.field_2 = n10;
        this.field_3 = n11;
        this.field_4 = color;
        this.field_5 = atomicBoolean;
    }

    public Class1167(int n, int n6, int n10, int n11, Color color) {
        this(n, n6, n10, n11, color, null);
    }

    public boolean a() {
        if (this.field_5 == null) {
            return true;
        }
        return this.field_5.get();
    }

    public static void b(int[] nArray) {
        field_6 = nArray;
    }

    public static int[] b() {
        return field_6;
    }

    static {
        if (Class1167.b() != null) {
            Class1167.b(new int[2]);
        }
    }
}

