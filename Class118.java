/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class28;
import manthe.Class281;
import manthe.Class336;
import manthe.Class347;
import manthe.Class367;
import manthe.Class404;
import manthe.Class917;
import org.lwjgl.opengl.GL11;

public class Class118 {
    private static boolean field_0;
    private final Class367 field_1;
    private final Class28 field_2 = new Class28();
    public float field_3;
    public float field_4;
    public double field_5;
    public double field_6;
    public double field_7;
    private int field_8 = 720;
    private int field_9 = 400;
    private int field_10 = 30;
    private int field_11;
    private boolean field_12;
    private boolean field_13;
    private static Class281[] field_14;

    public Class118() {
        this(false);
    }

    public Class118(boolean bl) {
        this.field_13 = bl;
        this.field_1 = Class367.a(this.field_8, this.field_9, true);
        this.a();
    }

    public static boolean e() {
        return field_0;
    }

    public static void c(boolean bl) {
        field_0 = bl;
    }

    protected void method_0(boolean bl) {
        if (bl) {
            this.field_1.a(true);
        } else {
            this.field_1.h();
        }
        field_0 = bl;
    }

    public void f() {
        try {
            if (field_0 || !this.method_1()) {
                return;
            }
            if (Class336.s().w() > 0 || !Class336.s().z()) {
                return;
            }
            if (Class336.s().f() || Class336.s().f()) {
                return;
            }
            if (Class336.B().e()) {
                return;
            }
            int n = Class336.F();
            int n6 = Class336.H();
            float f10 = Class336.B().U();
            float f11 = Class336.B().ag();
            float f12 = Class336.B().K();
            float f13 = Class336.B().aa();
            boolean bl = Class336.s().h();
            int n10 = Class336.s().i();
            boolean bl2 = Class336.s().q();
            double d3 = Class336.B().z();
            double d4 = Class336.B().aq();
            double d5 = Class336.B().T();
            double d6 = Class336.B().l();
            double d7 = Class336.B().an();
            double d8 = Class336.B().R();
            double d10 = Class336.B().g();
            double d11 = Class336.B().ap();
            double d12 = Class336.B().X();
            float f14 = Class336.s().k();
            float f15 = Class336.M().g();
            float f16 = Class336.M().f();
            Class336.B().h(this.field_5);
            Class336.B().a(this.field_5);
            Class336.B().b(this.field_5);
            Class336.B().i(this.field_6);
            Class336.B().j(this.field_6);
            Class336.B().f(this.field_6);
            Class336.B().e(this.field_7);
            Class336.B().g(this.field_7);
            Class336.B().f(this.field_7);
            Class336.c(this.field_8);
            Class336.d(this.field_9);
            Class336.B().i(this.field_3);
            Class336.B().f(this.field_3);
            Class336.B().d(this.field_4);
            Class336.B().e(this.field_4);
            Class336.s().b(0);
            Class336.s().c(false);
            Class336.s().a(true);
            Class336.s().a((float)this.field_11);
            Class336.M().a(1.0f);
            Class336.M().b(1.0f);
            this.method_0(true);
            this.field_1.j();
            if (this.field_2.a(this.field_10)) {
                Class336.M().a(Class336.O().g(), 0L);
                this.field_2.d();
            }
            this.method_0(false);
            Class336.c(n);
            Class336.d(n6);
            Class336.B().i(f10);
            Class336.B().f(f11);
            Class336.B().d(f12);
            Class336.B().e(f13);
            Class336.s().b(n10);
            Class336.s().a(bl);
            Class336.s().c(bl2);
            Class336.B().h(d3);
            Class336.B().a(d4);
            Class336.B().b(d5);
            Class336.B().i(d6);
            Class336.B().j(d7);
            Class336.B().c(d8);
            Class336.B().e(d10);
            Class336.B().g(d11);
            Class336.B().f(d12);
            Class336.s().a(f14);
            Class336.M().a(f15);
            Class336.M().b(f16);
            this.field_1.h();
            Class336.w().a(true);
            this.field_12 = true;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private boolean method_1() {
        return true;
    }

    public void a(boolean bl, double d3, double d4, double d5, double d6) {
        GL11.glEnable(2903);
        boolean bl2 = GL11.glIsEnabled(3553);
        boolean bl3 = GL11.glIsEnabled(2896);
        boolean bl4 = GL11.glIsEnabled(3008);
        boolean bl5 = GL11.glIsEnabled(3042);
        if (!bl2) {
            Class347.p();
        }
        if (bl3) {
            Class347.l();
        }
        Class347.i();
        Class347.f();
        if (bl) {
            this.field_1.j();
            if (this.field_13) {
                Class917.b(130.0, d4, d5, d6);
            }
            this.field_1.g();
        }
        if (!bl2) {
            Class347.j();
        }
        if (bl3) {
            Class347.n();
        }
        if (bl4) {
            Class347.k();
        }
        if (bl5) {
            Class347.r();
        }
    }

    protected void method_2(Class404 class404) {
        this.field_5 = class404.T() - (class404.T() - class404.z()) * (double)Class336.O().f();
        this.field_6 = class404.R() - (class404.R() - class404.l()) * (double)Class336.O().f();
        this.field_7 = class404.X() - (class404.X() - class404.g()) * (double)Class336.O().f();
    }

    protected void method_3(Class404 class404) {
        this.method_2(class404);
        this.field_3 = class404.U();
        this.field_4 = class404.K();
    }

    public void a() {
        this.field_1.b(this.field_8, this.field_9);
    }

    public int d() {
        return this.field_8;
    }

    public void d(int n) {
        this.field_8 = n;
        this.field_12 = false;
    }

    public int b() {
        return this.field_9;
    }

    public void c(int n) {
        this.field_9 = n;
        this.field_12 = false;
    }

    public boolean g() {
        return this.field_12;
    }

    public Class118 a(boolean bl) {
        this.field_13 = bl;
        return this;
    }

    public void a(int n) {
        this.field_10 = n;
    }

    public void b(int n) {
        this.field_11 = n;
    }

    public static void b(Class281[] class281Array) {
        field_14 = class281Array;
    }

    public static Class281[] h() {
        return field_14;
    }

    static {
        if (Class118.h() != null) {
            Class118.b(new Class281[4]);
        }
    }
}

