/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1297;
import manthe.Class859;

public class Class1372
extends Class1297 {
    protected String field_0;
    protected double field_1;
    private static String[] field_2;

    public Class1372(String string, double d3) {
        this.field_0 = string;
        this.field_1 = 130.0;
    }

    public Class1372(String string) {
        this(string, 0.75);
    }

    @Override
    public void a() {
        Class859 class859 = this.e(this.field_1);
        double d3 = class859.a(this.field_0);
        double d4 = this.c() + this.f() / 2.0 - 65.0;
        class859.a(this.field_0, this.d() + 5.0, d4, Class1372.b.field_20);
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
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 15.0;
    }

    public static void b(String[] stringArray) {
        field_2 = stringArray;
    }

    public static String[] l() {
        return field_2;
    }

    static {
        if (Class1372.l() != null) {
            Class1372.b(new String[1]);
        }
    }
}

