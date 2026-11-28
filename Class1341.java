/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1217;
import manthe.Class13;
import manthe.Class1306;
import manthe.Class1316;
import manthe.Class1380;
import manthe.Class248;
import manthe.Class725;
import manthe.Class859;

public class Class1341
extends Class1380 {
    private String field_0;
    private String field_1;
    private boolean field_2;
    private double field_3;
    private Class1306 field_4;
    private static String[] field_5;

    public Class1341(Class1316 class1316, String string, String string2, double d3) {
        super(class1316);
        this.field_0 = string;
        this.field_1 = string2;
        this.field_3 = d3;
        this.field_4 = new Class1306("", 0.3);
        this.field_4.c(new Class13(this, class1316));
        this.field_2 = ((Class248)((Object)class1316)).m();
        this.a(this.field_4);
    }

    public Class1341(Class1316 class1316, String string, String string2) {
        this(class1316, string, string2, 1.0);
    }

    @Override
    public void a() {
        Class859 class859 = this.e(0.9);
        this.getClass();
        float f10 = 8.0f * (float)this.field_3;
        Color color = Class1341.b.field_18;
        double d3 = class859.a(this.field_1);
        double d4 = this.c() + this.f() / 2.0 - d3 / 2.0;
        double d5 = this.c() + this.f() / 2.0 - (double)(f10 / 2.0f);
        class859.a(this.field_1, this.d() + 10.0 + (double)f10, d4, color);
        Class725.a(color, (float)this.d() + 5.0f, (float)d5, this.field_0, f10, f10, false);
        this.field_4.d(this.l().ai() ? Class1341.b.field_10 : null);
        double d6 = this.d() + this.e() - 7.5;
        this.getClass();
        this.field_4.c(d6 - 8.0);
        this.field_4.a(this.c());
        this.field_4.d(this.f());
        this.field_4.b(this.field_2 ? "upcollapse" : "downexpand");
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

    static boolean method_0(Class1341 class1341, boolean bl) {
        class1341.field_2 = bl;
        return class1341.field_2;
    }

    public static void b(String[] stringArray) {
        field_5 = stringArray;
    }

    public static String[] n() {
        return field_5;
    }

    static {
        if (Class1341.n() == null) {
            Class1341.b(new String[1]);
        }
    }
}

