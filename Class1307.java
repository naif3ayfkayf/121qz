/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1306;
import manthe.Class1418;
import manthe.Class471;
import manthe.Class526;
import manthe.Class970;

public class Class1307
extends Class1306 {
    private Class471 field_0;
    private boolean field_1;
    private boolean field_2;

    public Class1307(String string, double d3, Color color) {
        super(string, 130.0);
        this.field_0 = new Class471(0.15, this.I(), color);
    }

    public Class1307(String string, Color color) {
        super(string);
        this.field_0 = new Class471(0.15, this.I(), color);
    }

    public Class1307(String string) {
        super(string);
        this.field_0 = new Class526(0.15, this.I());
    }

    @Override
    public void a() {
        double d3 = 1.0;
        if (this.field_2 && this.E) {
            d3 = this.field_1 ? 0.9 : 0.5;
        }
        Class970.a(this.d(), this.c(), this.e(), this.f(), Class1307.b.field_16);
        if (this.E || this.field_1) {
            Color color = this.field_0.q();
            color = Class1418.a(color, (int)(d3 * 255.0));
            Class970.a(this.d() + 0.5, this.c() + 0.5, this.e() - 1.0, this.f() - 1.0, color);
        } else {
            Class970.a(this.d() + 0.5, this.c() + 0.5, this.e() - 1.0, this.f() - 1.0, this.I());
        }
        super.a();
    }

    @Override
    public void g(boolean bl) {
        if (this.E != bl && !this.field_1) {
            this.field_0.c();
        }
        super.g(bl);
    }

    public void h(boolean bl) {
        this.field_1 = bl;
    }

    public void i(boolean bl) {
        this.field_2 = bl;
    }

    public Class471 Q() {
        return this.field_0;
    }
}

