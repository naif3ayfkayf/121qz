/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class336;
import manthe.Class754;
import manthe.Class919;

public abstract class Class181 {
    float field_0;
    float field_1;
    float field_2 = 3.0f;
    float field_3 = 1.0f;
    private boolean field_4;
    private static String field_5;

    public void b() {
        if (Class336.x().d()) {
            return;
        }
        boolean bl = this.f();
        boolean bl2 = this.d();
        if (bl && bl2) {
            this.field_4 = true;
        }
    }

    public void a(Class754 class754) {
        float f10 = Class336.s().r();
        int n = (int)this.field_0;
        int n6 = (int)(-this.field_1);
        float f11 = f10 * 0.6f + 0.2f;
        float f12 = f11 * f11 * f11 * 8.0f;
        float f13 = (float)n * f12;
        float f14 = (float)n6 * f12;
        Class919.b(f13, f14);
        this.field_0 = 0.0f;
        this.field_1 = 0.0f;
    }

    public abstract boolean f();

    public abstract boolean d();

    public boolean e() {
        return this.field_4;
    }

    public void a(boolean bl) {
        this.field_4 = bl;
    }

    public Class181 a(float f10) {
        this.field_2 = f10;
        return this;
    }

    public float a() {
        return this.field_3;
    }

    public Class181 b(float f10) {
        this.field_3 = f10;
        return this;
    }

    public static void b(String string) {
        field_5 = string;
    }

    public static String c() {
        return field_5;
    }

    static {
        if (Class181.c() == null) {
            Class181.b("svfEpc");
        }
    }
}

