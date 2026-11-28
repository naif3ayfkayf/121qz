/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1067;
import manthe.Class1083;
import manthe.Class130;
import manthe.Class969;

public class Class1050
extends Class1067 {
    private final Class1083 field_0;

    public Class1050(String string, float f10, float f11, float f12) {
        this(string, f10, f11, f12, false);
    }

    public Class1050(String string, float f10, float f11, float f12, boolean bl) {
        super(bl);
        this.a(new Class130(0.0, 0.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.field_0 = new Class1083(string, f10, false, false);
        this.b(this.field_0);
        this.field_0.c(f11);
        this.field_0.a(f12);
    }

    public Class1050(String string, String string2, float f10, float f11, float f12, boolean bl) {
        super(bl);
        this.a(new Class130(0.0, 0.0, 1, 2, new Class969(0, 0, 0, 0)));
        this.field_0 = new Class1083(string, f10, false, false);
        this.b(this.field_0);
        this.field_0.c(f11);
        this.field_0.a(f12);
        this.z().a(string2);
        this.b(this.z());
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        if (this.z().E().equalsIgnoreCase("")) {
            this.field_0.c(d3);
        }
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_0.b(d3);
    }

    public void d(Color color) {
        this.field_0.d(color);
    }

    public Class1083 x() {
        return this.field_0;
    }
}

