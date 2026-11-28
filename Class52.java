/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1202;
import manthe.Class1216;
import manthe.Class1516;
import manthe.Class938;
import manthe.Class939;
import manthe.Class956;

public abstract class Class52
implements Class939 {
    private double field_0;
    private double field_1;
    private double field_2;
    private double field_3;
    private final String field_4;
    private final Class1202 field_5;
    private final Class956 field_6;
    private final Color field_7;
    private Class1216 field_8 = new Class1216();

    public Class52(Class956 class956, String string, Class1202 class1202, double d3, double d4) {
        this.field_0 = this.field_2 = d3;
        this.field_1 = this.field_3 = d4;
        this.field_4 = string;
        this.field_5 = class1202;
        this.field_6 = class956;
        this.field_7 = new Color(class956.a());
    }

    public String i() {
        return this.field_4;
    }

    public Class1202 l() {
        return this.field_5;
    }

    public Class956 j() {
        return this.field_6;
    }

    @Override
    public double b() {
        double d3 = Class938.field_6.j().b(this.field_4) + 2.0;
        return Math.max(d3, this.field_5.b());
    }

    @Override
    public double e() {
        return 25.0 + this.field_5.a();
    }

    @Override
    public double a() {
        return this.field_0;
    }

    @Override
    public void d(double d3) {
        this.field_0 = d3;
    }

    @Override
    public double h() {
        return this.field_1;
    }

    @Override
    public void c(double d3) {
        this.field_1 = d3;
    }

    @Override
    public double d() {
        return this.field_2;
    }

    @Override
    public void a(double d3) {
        this.field_2 = d3;
    }

    @Override
    public double f() {
        return this.field_3;
    }

    @Override
    public void b(double d3) {
        this.field_3 = d3;
    }

    public Color k() {
        if (!Class1516.field_2.ab()) {
            return this.field_7;
        }
        return Color.WHITE;
    }

    public String m() {
        if (!Class1516.field_2.ab()) {
            return "noti_info";
        }
        return this.field_6.c();
    }
}

