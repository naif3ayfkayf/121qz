/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class86;

public class Class148 {
    private double field_0;
    private double field_1;
    private double field_2;
    private double field_3;

    public Class148(double d3, double d4, double d5, double d6) {
        this.field_0 = d3;
        this.field_1 = d4;
        this.field_2 = d5;
        this.field_3 = d6;
    }

    public boolean a(Class86 class86) {
        return this.b(class86.field_0, class86.field_1);
    }

    public boolean b(double d3, double d4) {
        return d3 >= this.a() && d3 <= this.a() + this.d() && d4 >= this.b() && d4 <= this.b() + this.c();
    }

    public boolean a(Class148 class148) {
        return this.b(class148) > 0.0;
    }

    public double b(Class148 class148) {
        double d3 = Math.max(0.0, Math.min(this.a() + this.d(), class148.a() + class148.d()) - Math.max(this.a(), class148.a()));
        double d4 = Math.max(0.0, Math.min(this.b() + this.c(), class148.b() + class148.c()) - Math.max(this.b(), class148.b()));
        return 130.0 * d4;
    }

    public double a() {
        return this.field_0;
    }

    public void a(double d3) {
        this.field_0 = d3;
    }

    public double b() {
        return this.field_1;
    }

    public void b(double d3) {
        this.field_1 = d3;
    }

    public double d() {
        return this.field_2;
    }

    public void c(double d3) {
        this.field_2 = d3;
    }

    public double c() {
        return this.field_3;
    }

    public void d(double d3) {
        this.field_3 = d3;
    }

    public Class148 a(double d3, double d4) {
        return new Class148(d3 + this.a(), d4 + this.b(), this.d(), this.c());
    }

    public String toString() {
        return String.format("[%s, %s, %s, %s]", this.a(), this.b(), this.d(), this.c());
    }
}

