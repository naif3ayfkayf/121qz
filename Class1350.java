/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1135;
import manthe.Class1207;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1306;
import manthe.Class136;
import manthe.Class1387;
import manthe.Class1390;
import manthe.Class1394;
import manthe.Class725;
import manthe.Class970;

public class Class1350
extends Class1297 {
    private boolean field_0 = true;
    private Class136 field_1;
    private Class1394 field_2;
    private Class1390 field_3;
    private Class1390 field_4;
    private Class1390 field_5;
    private Class1306 field_6 = new Class1306("", 0.3);

    public Class1350(Class136 class136) {
        this.field_1 = class136;
        this.a(class136);
        this.field_2 = new Class1394("GUI Theme", class136, new Color[]{new Color(250, 50, 56), new Color(242, 99, 33), new Color(252, 179, 22), Class1350.b.field_0, new Color(47, 122, 229), new Color(126, 84, 217), new Color(232, 96, 152)});
        this.field_3 = new Class1390(this.field_2);
        this.field_4 = new Class1390(Class1135.SATURATION, class136);
        this.field_5 = new Class1390(Class1135.VIBRANCE, class136);
        this.field_2.a(this.I());
        this.field_3.a(Class1350.b.field_13);
        this.field_4.a(Class1350.b.field_13);
        this.field_5.a(Class1350.b.field_13);
        this.field_2.a((Class1387)null);
        this.field_3.a("Double click for rainbow");
        this.field_4.a((Class1387)null);
        this.field_5.a((Class1387)null);
        this.field_6.c(new Class1207(this));
        this.a(this.field_6, this.field_2, this.field_3, this.field_4, this.field_5);
    }

    @Override
    public void a() {
        this.field_2.c(this.d());
        this.field_2.a(this.c());
        this.field_6.c(this.d() + this.field_2.N() + 5.0);
        this.field_6.a(this.c() + 2.5);
        this.field_6.d(this.field_2.f() / 2.0);
        this.field_6.b(this.field_0 ? "downexpand" : "upcollapse");
        Class725.a((Color)this.field_1.K(), (float)(this.d() + this.e() - 5.0 - 6.0), (float)this.c() + 5.0f, "colorpreview", 6.0f, 6.0f, false);
        if (this.field_0) {
            this.field_3.a(false);
            this.field_4.a(false);
            this.field_5.a(false);
        } else {
            float f10 = 7.0f;
            double d3 = this.field_2.Y().a() - (double)(f10 / 2.0f);
            double d4 = this.c() + this.field_2.f() + 2.5 + 3.0;
            double d5 = 130.0 + (double)f10;
            double d6 = d4 - 3.0;
            double d7 = 130.0 + (double)(f10 * 2.0f);
            double d8 = d4;
            Class970.a(130.0, d4, d5, d6, d7, d8, Class1350.b.field_13);
            this.field_3.a(true);
            this.field_3.c(this.d());
            this.field_3.a(this.c() + 20.0 + 5.0);
            this.field_4.a(true);
            this.field_4.c(this.d());
            this.field_4.a(this.c() + 40.0 + 10.0);
            this.field_5.a(true);
            this.field_5.c(this.d());
            this.field_5.a(this.c() + 60.0 + 15.0);
        }
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    @Override
    public void a(boolean bl) {
        super.a(bl);
        this.field_2.f(false);
        this.field_2.M();
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return this.field_0 ? 25.0 : 100.0;
    }

    public void l() {
        this.field_2.L();
    }

    static boolean method_0(Class1350 class1350, boolean bl) {
        class1350.field_0 = bl;
        return class1350.field_0;
    }

    static boolean method_1(Class1350 class1350) {
        return class1350.field_0;
    }
}

