/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class154;
import manthe.Class281;

public class Class761 {
    protected int field_0 = Class154.field_0;
    private boolean field_1;
    private static Class281[] field_2;

    public boolean fire() {
        return this.field_1;
    }

    public boolean c() {
        return this.field_0 == Class154.field_0;
    }

    public boolean d() {
        return this.field_1;
    }

    public void a(boolean bl) {
        this.field_1 = bl;
    }

    public int a() {
        return this.field_0;
    }

    public static void b(Class281[] class281Array) {
        field_2 = class281Array;
    }

    public static Class281[] b() {
        return field_2;
    }

    static {
        if (Class761.b() == null) {
            Class761.b(new Class281[4]);
        }
    }
}

