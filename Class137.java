/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1116;
import manthe.Class169;

public class Class137
extends Class169<Double, Class1116> {
    private double field_0 = 0.01;

    public Class137(Object object, String string, Class1116 class1116) {
        super(object, string, class1116);
    }

    public static Class137 a(Object object, String string, String string2, String string3, String string4, double d3, double d4, double d5) {
        Class1116 class1116 = new Class1116(d5, d3, 0.01, string3, string4, string2);
        class1116.c(100.0);
        class1116.b(7.0);
        class1116.f(d4);
        Class137 class137 = new Class137(object, string, class1116);
        class137.a(d4);
        class1116.a(class137);
        return class137;
    }

    public static Class137 a(Object object, String string, String string2, String string3, double d3, double d4, double d5, double d6, String string4) {
        Class1116 class1116 = new Class1116(d5, d3, d6, string2, " " + string3, string);
        class1116.c(100.0);
        class1116.b(7.0);
        class1116.f(d4);
        Class137 class137 = new Class137(object, string, class1116);
        class137.a(d4);
        class137.field_0 = d6;
        class1116.a(class137);
        class1116.b(string4);
        return class137;
    }

    public static Class137 a(Object object, String string, String string2, String string3, double d3, double d4, double d5, double d6) {
        Class1116 class1116 = new Class1116(d5, d3, d6, string2, " " + string3, string);
        class1116.c(100.0);
        class1116.b(7.0);
        class1116.f(d4);
        Class137 class137 = new Class137(object, string, class1116);
        class137.a(d4);
        class137.field_0 = d6;
        class1116.a(class137);
        return class137;
    }

    public static Class137 a(Object object, String string, String string2, String string3, double d3, double d4, double d5, String string4) {
        Class1116 class1116 = new Class1116(d5, d3, 0.01, string2, " " + string3, string);
        class1116.c(100.0);
        class1116.b(7.0);
        class1116.f(d4);
        Class137 class137 = new Class137(object, string, class1116);
        class137.a(d4);
        class1116.a(class137);
        class1116.b(string4);
        return class137;
    }

    public static Class137 a(Object object, String string, String string2, String string3, double d3, double d4, double d5) {
        Class1116 class1116 = new Class1116(d5, d3, 0.01, string2, " " + string3, string);
        class1116.c(100.0);
        class1116.b(7.0);
        class1116.f(d4);
        Class137 class137 = new Class137(object, string, class1116);
        class1116.a(class137);
        class137.a(d4);
        return class137;
    }

    public double r() {
        return this.field_0;
    }

    public Double a() {
        return ((Class1116)this.c()).B();
    }

    @Override
    public void b(Double d3) {
        if (this.b() == null) {
            this.a(d3);
        }
        if (d3 > ((Class1116)this.c()).C()) {
            this.b(((Class1116)this.c()).C());
        } else if (d3 < ((Class1116)this.c()).D()) {
            this.b(((Class1116)this.c()).D());
        }
        ((Class1116)this.c()).f(d3);
        this.d();
    }

    @Override
    public void a(String string) {
        this.b(Double.parseDouble(string));
    }

    @Override
    public void a(Double d3) {
        ((Class1116)this.c()).g(d3);
        this.d();
    }

    @Override
    public void b(Object object) {
        this.b((Double)object);
    }

    @Override
    public Object n() {
        return this.a();
    }
}

