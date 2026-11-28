/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1012;
import manthe.Class1217;
import manthe.Class1287;
import manthe.Class1306;
import manthe.Class1316;
import manthe.Class1380;
import manthe.Class20;
import manthe.Class248;
import manthe.Class725;
import manthe.Class859;

public class Class1381
extends Class1380 {
    private String field_0;
    private String field_1;
    private Class1306 field_2 = new Class1306("settingdots");
    private Class1306 field_3 = new Class1306("newpin");

    public Class1381(Class1316 class1316, String string, String string2) {
        super(class1316);
        this.field_0 = string;
        this.field_1 = string2;
        this.field_3.c(new Class20(this));
        this.field_2.c(new Class1012(this, class1316));
        this.a(this.field_2, this.field_3);
    }

    @Override
    public void a() {
        this.method_0();
    }

    @Override
    public void k() {
        if (this.l() instanceof Class248 && !((Class248)((Object)this.l())).m() && !(this.l() instanceof Class1287)) {
            ((Class248)((Object)this.l())).n();
        }
    }

    private void method_0() {
        Class859 class859 = this.e(0.9);
        Color color = Class1381.b.field_18;
        double d3 = class859.a(this.field_1);
        double d4 = this.c() + this.f() / 2.0 - d3 / 2.0;
        double d5 = this.c() + this.f() / 2.0 - 4.0;
        class859.a(this.field_1, this.d() + 10.0 + 8.0, d4, color);
        Class725.a(color, (float)this.d() + 5.0f, (float)d5, this.field_0, 8.0f, 8.0f, false);
        this.field_3.d(this.l().ai() ? Class1381.b.field_10 : null);
        this.field_3.c(this.d() + this.e() - 10.0 - 16.0);
        this.field_3.a(this.c());
        this.field_3.d(this.f());
        this.field_2.d(this.l() instanceof Class248 && !((Class248)((Object)this.l())).m() ? Class1381.b.field_10 : null);
        this.field_2.c(this.d() + this.e() - 5.0 - 8.0 + 4.0);
        this.field_2.a(this.c());
        this.field_2.d(this.f());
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
}

