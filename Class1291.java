/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1259;
import manthe.Class1293;
import manthe.Class1316;
import manthe.Class1418;
import manthe.Class1516;
import manthe.Class590;
import manthe.Class725;
import manthe.Class859;
import manthe.Class970;

public class Class1291
extends Class1293 {
    private String field_0;
    private String field_1;
    private double field_2;
    private boolean field_3;
    private boolean field_4;
    private Class590 field_5 = new Class590(0.15, 0.0, 3.0);
    private float field_6 = 4.0f;
    private Color field_7;
    private Class1316 field_8;

    public Class1291(String string, String string2, double d3) {
        this.field_7 = Class1291.b.field_9;
        this.field_0 = string;
        this.field_1 = string2;
        this.field_2 = d3;
        this.field_8 = Class1516.f(string);
        this.c(new Class1259(this, string));
        this.method_0();
    }

    public Class1291(String string, String string2) {
        this(string, string2, 0.9);
    }

    public Class1291(String string, String string2, Class clazz) {
        this(string, string2);
        this.field_8 = Class1516.b(clazz);
        this.method_0();
    }

    private void method_0() {
        if (this.field_8 != null) {
            if (this.field_8.b()) {
                this.field_5.m();
                this.field_3 = true;
            } else if (this.field_5.k()) {
                this.field_5.e();
                this.field_3 = false;
            }
        }
    }

    private void method_1(Class1316 class1316) {
        if (class1316 != null) {
            if (class1316.b()) {
                if (!this.field_5.k()) {
                    this.field_5.g();
                    this.field_3 = true;
                }
            } else if (this.field_5.k()) {
                this.field_5.b();
                this.field_3 = false;
            }
        }
    }

    @Override
    public void a() {
        float f10 = 6.88f;
        Class859 class859 = this.e(this.field_2);
        double d3 = class859.a(this.field_0);
        double d4 = this.c() + this.f() / 2.0 - d3 / 2.0;
        double d5 = this.c() + this.f() / 2.0 - (double)(f10 / 2.0f);
        double d6 = this.c() + this.f() / 2.0 - (double)(this.field_6 / 2.0f);
        Color color = Class1291.b.field_14;
        Color color2 = Class1291.b.field_19;
        if (this.field_4) {
            color = Class1291.b.field_15;
            color2 = Class1291.b.field_18;
        }
        if (this.field_3) {
            color = Class1291.b.field_15;
            color2 = b.e();
            if (this.field_4) {
                color2 = Class1418.a(color2, 30.0);
            }
        }
        Class970.c(this.d(), this.c(), this.e(), this.f(), color);
        Class725.a(this.field_7, (float)this.d() + (float)this.e() - 5.0f - 5.0f + this.field_5.o().floatValue(), (float)d6, "expandarrow", this.field_6, this.field_6, false);
        if (this.field_1 != null) {
            class859.a(this.field_0, this.d() + 10.0 + (double)f10, d4, color2);
            Class725.a(color2, (float)this.d() + 5.0f, (float)d5, this.field_1, f10, f10, false);
        } else {
            class859.a(this.field_0, this.d() + 5.0, d4, color2);
        }
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_4 && !this.x()) {
            this.field_4 = false;
        }
        this.method_1(this.field_8);
    }

    @Override
    public void i() {
        this.field_4 = true;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }

    public boolean P() {
        return this.field_3;
    }

    public Class590 N() {
        return this.field_5;
    }

    static boolean method_2(Class1291 class1291, boolean bl) {
        class1291.field_3 = bl;
        return class1291.field_3;
    }

    static boolean method_3(Class1291 class1291) {
        return class1291.field_3;
    }

    static Class590 method_4(Class1291 class1291) {
        return class1291.field_5;
    }
}

