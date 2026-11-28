/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1014;
import manthe.Class1030;
import manthe.Class1066;
import manthe.Class1091;
import manthe.Class1116;
import manthe.Class1122;
import manthe.Class130;
import manthe.Class144;
import manthe.Class969;

public class Class1024
extends Class1066 {
    Class1116 field_0;
    Class1122 field_1;
    Class1030 field_2;

    public Class1024(Class144 class144, String string, String string2, int n, boolean bl) {
        super(true);
        this.b(string);
        this.j(false);
        this.b(Class1014.c);
        this.a(new Class130(0.0, 1.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.c(120.0);
        this.a(true);
        this.field_0 = new Class1116(10.0, 1.0, "", " stacks", "Allowed Stacks");
        this.field_0.f(n);
        this.field_0.c(this.q());
        this.field_0.b(8.0);
        if (bl) {
            this.b(this.field_0);
        }
        this.field_1 = new Class1091(this, 64, bl, class144);
        this.field_1.a(string2);
        this.field_1.c(this.q());
        this.field_1.b(12.0);
        this.field_1.a(true);
        this.b(this.field_1);
        this.field_2 = new Class1030(true);
        class144.a(this.field_2);
        this.field_2.b(Class1014.a);
        this.field_2.c(this.q());
        this.field_2.b(60.0);
        this.b(this.field_2);
        this.a(this.m(), null);
    }

    @Override
    public void c(double d3) {
        super.c(d3);
    }

    @Override
    public void b(double d3) {
        super.b(d3);
    }
}

