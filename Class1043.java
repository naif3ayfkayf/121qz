/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1025;
import manthe.Class1068;
import manthe.Class130;
import manthe.Class1516;
import manthe.Class282;
import manthe.Class969;

public class Class1043
extends Class1025 {
    private Class1068 field_0;

    public Class1043() {
        super("panel", false);
        this.aj().a(new Class130(0.0, 0.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.l(false);
        this.f(false);
        this.a(true);
    }

    @Override
    public void c(boolean bl) {
        if (this.field_0 == null) {
            return;
        }
        Class1516.field_2.a(this);
        super.c(true);
    }

    public void a(Class1068 class1068) {
        this.aj().J();
        if (class1068 == this.field_0) {
            class1068 = null;
        }
        this.field_0 = class1068;
        if (class1068 == null) {
            this.a(false);
            return;
        }
        this.a(true);
        this.aj().b(class1068.x());
    }

    @Override
    public void c() {
        super.c();
        if (!this.field_0.I()) {
            this.a((Class1068)null);
        }
        if (this.field_0 == null) {
            return;
        }
        Class1025 class1025 = this.field_0.Q();
        int n = (int)(class1025.k() + class1025.b()) - 5;
        this.a(this.field_0.t() + this.field_0.q() + 5.0);
        this.d(Math.min(this.field_0.k(), (double)n));
    }

    @Override
    public boolean a(Class282 class282) {
        return false;
    }
}

