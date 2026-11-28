/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class667
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    private final Class228 field_2;
    private final Class228 field_3;
    private final Class64 field_4 = this.b("xCoord", true, Double.TYPE);
    private final Class64 field_5 = this.b("yCoord", true, Double.TYPE);
    private final Class64 field_6 = this.b("zCoord", true, Double.TYPE);

    public Class667() {
        super(Class15.field_181);
        this.field_1 = this.a("addVector", true, Class15.field_181, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
        this.field_2 = this.a("distanceTo", true, Double.TYPE, new Class[]{Class15.field_181});
        this.field_3 = Class192.c() >= 23 ? this.a("func_72436_e", false, Double.TYPE, new Class[]{Class15.field_181}) : this.a("squareDistanceTo", true, Double.TYPE, new Class[]{Class15.field_181});
        this.field_0 = this.a("<init>", false, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
    }

    public Object a(Object object, double d3, double d4, double d5) {
        return this.field_1.e(object, 130.0, d4, d5);
    }

    public double b(Object object, Object object2) {
        return this.field_3.m(object, object2);
    }

    public double c(Object object) {
        return this.field_4.g(object);
    }

    public double a(Object object) {
        return this.field_5.g(object);
    }

    public double b(Object object) {
        return this.field_6.g(object);
    }

    public double a(Object object, Object object2) {
        return this.field_2.m(object, object2);
    }

    public Object a(double d3, double d4, double d5) {
        return this.field_0.a(new Object[]{d3, d4, d5});
    }
}

