/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class107;
import manthe.Class1217;
import manthe.Class1316;
import manthe.Class1319;
import manthe.Class1380;
import manthe.Class725;
import manthe.Class859;
import manthe.Class968;

public class Class1359
extends Class1380 {
    private float field_0;
    private String field_1;
    private String field_2;
    private Class1319 field_3 = new Class1319("newclose", 1.5);
    private Class968 field_4;

    public Class1359(Class1316 class1316, String string, String string2, double d3) {
        super(class1316);
        this.field_0 = (float)d3;
        this.field_1 = string;
        this.field_2 = string2;
        this.field_3.c(new Class107(this, class1316));
        this.a(this.field_3);
    }

    public Class1359(Class1316 class1316, String string, String string2) {
        this(class1316, string, string2, 1.0);
    }

    public Class1359 a(Class968 class968) {
        this.field_4 = class968;
        return this;
    }

    @Override
    public void a() {
        Class859 class859 = this.e(0.9);
        Color color = Class1359.b.field_18;
        double d3 = class859.a(this.field_2);
        double d4 = this.c() + this.f() / 2.0 - d3 / 2.0;
        if (this.field_1 != null) {
            double d5 = this.c() + this.f() / 2.0 - (double)(8.0f * this.field_0 / 2.0f);
            class859.a(this.field_2, this.d() + 10.0 + 8.0, d4, color);
            Class725.a(color, (float)this.d() + 5.0f, (float)d5, this.field_1, 8.0f * this.field_0, 8.0f * this.field_0, false);
        } else {
            class859.a(this.field_2, this.d() + 5.0, d4, color);
        }
        this.field_3.c(this.d() + this.e() - 7.5 - 8.0);
        this.field_3.a(this.c());
        this.field_3.d(this.f());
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

    public Class1319 n() {
        return this.field_3;
    }

    static Class968 method_0(Class1359 class1359) {
        return class1359.field_4;
    }
}

