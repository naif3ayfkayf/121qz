/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1020;
import manthe.Class1135;
import manthe.Class1217;
import manthe.Class1295;
import manthe.Class1297;
import manthe.Class1319;
import manthe.Class133;
import manthe.Class136;
import manthe.Class1390;
import manthe.Class725;
import manthe.Class73;
import manthe.Class859;
import manthe.Class917;
import manthe.Class968;
import manthe.Class970;
import org.lwjgl.opengl.GL11;

public class Class1374
extends Class1297 {
    private boolean field_0;
    private boolean field_1;
    private final Class133 field_2 = Class133.a(null, "", false);
    private final Class1295 field_3 = new Class1295(this.field_2);
    private final Class1319 field_4 = new Class1319("newclose");
    private final Class1390 field_5;
    private final Class1390 field_6;
    private final Class1390 field_7;
    private final Class136 field_8;
    private final Class1020 field_9;

    public Class1374(Class1020 class1020) {
        this.field_9 = class1020;
        this.field_8 = Class136.a(null, class1020.i(), class1020.b());
        this.field_5 = new Class1390(Class1135.RAINBOW, this.field_8, "Color", 100.0, 1.0);
        this.field_5.a((Class1297)this);
        this.field_6 = new Class1390(Class1135.SATURATION, this.field_8, "", 100.0, 1.0);
        this.field_7 = new Class1390(Class1135.VIBRANCE, this.field_8, "", 100.0, 1.0);
        this.field_5.c(true);
        this.field_5.b(99.0);
        this.field_6.c(true);
        this.field_6.b(99.0);
        this.field_7.c(true);
        this.field_7.b(99.0);
        this.field_5.a(Class1374.b.field_15);
        this.field_6.a(Class1374.b.field_15);
        this.field_7.a(Class1374.b.field_15);
        this.field_2.a((Boolean)class1020.a());
        this.field_3.c(new Class73(this, class1020));
        class1020.a(this.field_8.s());
        this.a(this.field_3, this.field_4, this.field_5, this.field_6, this.field_7);
    }

    @Override
    public void a() {
        Class859 class859 = this.e(0.9);
        String string = this.field_9.i();
        double d3 = class859.a(string);
        double d4 = 18.0;
        double d5 = this.f() - 3.0;
        Color color = this.l() ? Class1374.b.field_19 : Class1374.b.field_19;
        Class970.a(this.d() + 5.0 - 0.5, this.c() + 1.0 - 0.5, this.e() - 10.0 + 1.0, d5 - 2.0 + 1.0, this.field_9.b());
        Class970.a(this.d() + 5.0, this.c() + 1.0, this.e() - 10.0, d5 - 2.0, Class1374.b.field_15);
        Class725.a(Color.WHITE, (float)this.d() + 10.0f, (float)(this.c() + 10.0) - 2.0f, this.field_1 ? "upcollapse" : "downexpand", 2.0f, 2.0f, false);
        double d6 = this.d() + this.e() - 30.0;
        double d7 = this.c() + d4 / 2.0 - d3 / 2.0;
        Class917.a(this.d(), this.c(), d6 - this.d(), d4);
        class859.a(string, this.d() + 15.0 + 8.0, d7, color);
        GL11.glDisable(3089);
        double d8 = class859.a(string);
        double d10 = d6;
        double d11 = d10 - 10.0;
        double d12 = d7 - 2.0;
        double d13 = d12 + d8 + 2.0;
        Class917.a(new Color(Class1374.b.field_15.getRed(), Class1374.b.field_15.getGreen(), Class1374.b.field_15.getBlue(), 0), Class1374.b.field_15, d10, d13, d10, d12, d11, d12, d11, d13);
        this.field_4.c(this.d() + this.e() - 10.0 - 8.0);
        this.field_4.a(this.c());
        this.field_4.d(d4);
        this.field_3.e(false);
        this.field_3.c(d6);
        this.field_3.a(this.c());
        this.field_3.b(12.0);
        this.field_3.d(d4);
        this.field_3.c(true);
        this.field_5.a(this.field_1);
        this.field_6.a(this.field_1);
        this.field_7.a(this.field_1);
        this.field_5.c(this.d() + 6.0);
        this.field_6.c(this.d() + 6.0);
        this.field_7.c(this.d() + 6.0);
        this.field_5.a(this.c() + 18.0);
        this.field_6.a(this.c() + 40.0);
        this.field_7.a(this.c() + 65.0);
        this.field_9.a(this.field_8.s());
    }

    public Class1374 a(Class968 class968) {
        this.field_4.c(class968);
        return this;
    }

    public void f(boolean bl) {
        this.field_3.f(bl);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_0 && !this.x()) {
            this.field_0 = false;
        }
    }

    @Override
    public void a(Class1217 class1217) {
        if ((double)class1217.b() > this.c() + 20.0 - 2.0) {
            return;
        }
        this.field_1 = !this.field_1;
        this.F().M();
    }

    @Override
    public void i() {
        this.field_0 = true;
    }

    public boolean l() {
        return this.field_3.T();
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return (this.field_1 ? 95.0 : 18.0) + 3.0;
    }

    static Class133 method_0(Class1374 class1374) {
        return class1374.field_2;
    }
}

