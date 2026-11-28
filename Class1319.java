/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1306;
import manthe.Class471;
import manthe.Class970;

public class Class1319
extends Class1306 {
    private Class471 field_0;

    public Class1319(String string) {
        super(string, 1.0);
        this.field_0 = new Class471(0.1, this.I(), Class1319.b.field_20);
    }

    public Class1319(String string, double d3) {
        super(string, 130.0);
        this.field_0 = new Class471(0.1, this.I(), Class1319.b.field_20);
    }

    @Override
    public void a() {
        float f10 = 8.0f * (float)this.H;
        if (this.E) {
            Class970.b(this.d() + this.e() / 2.0 - (double)(f10 / 2.0f), this.c() + this.f() / 2.0 - (double)(f10 / 2.0f), (double)f10, 1.0, this.field_0.q());
        }
        super.a();
    }

    @Override
    public void j() {
        if (this.E && !this.x()) {
            this.E = false;
            this.field_0.c();
        }
    }

    @Override
    public void i() {
        if (!this.E) {
            this.field_0.c();
        }
        super.i();
    }
}

