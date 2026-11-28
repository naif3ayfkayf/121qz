/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1297;
import manthe.Class148;
import manthe.Class86;
import manthe.Class917;

public abstract class Class1367
extends Class1297 {
    private String field_0;
    protected final double field_1 = 1.0;
    protected boolean field_2;
    protected Class86 field_3;
    private static String field_4;

    public Class1367(String string) {
        this.field_0 = string;
    }

    public double a(double d3, double d4, double d5, double d6, double d7) {
        double d8 = d7 / d4 * 100.0;
        d8 = Math.min(d8, 100.0);
        d8 = Math.max(d8, 0.0);
        double d10 = d6 * d8;
        double d11 = d10 % d5;
        double d12 = d10 - d11;
        return d12 + d3;
    }

    public double m() {
        return Class917.b().field_0 - this.field_3.field_0;
    }

    public Class148 a(double d3, double d4, double d5) {
        return new Class148(d3 - d5, d4 - d5, d5 * 2.0, d5 * 2.0);
    }

    public String n() {
        return this.field_0;
    }

    public void c(String string) {
        this.field_0 = string;
    }

    public static void b(String string) {
        field_4 = string;
    }

    public static String l() {
        return field_4;
    }

    static {
        if (Class1367.l() == null) {
            Class1367.b("a0BFMb");
        }
    }
}

