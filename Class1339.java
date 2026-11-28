/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1304;
import manthe.Class1342;
import manthe.Class1368;
import manthe.Class1375;
import manthe.Class1516;
import manthe.Class250;

public class Class1339
extends Class1342 {
    private Class1375 field_0;
    private Class1368 field_1;
    private int field_2 = 0;

    public Class1339(Class1375 class1375) {
        super("");
        this.field_0 = class1375;
        this.I.a(false);
    }

    public Class1339(Class1368 class1368) {
        super("");
        this.field_1 = class1368;
        this.I.a(false);
    }

    @Override
    public void Q() {
    }

    @Override
    public void a() {
        if (!(this.field_1 == null || Class1516.field_38 != null && Class1516.field_38.equals(this))) {
            Class1516.field_38 = this;
        }
        this.K();
    }

    @Override
    public void j() {
        int n;
        if (this.b() && this.field_0 != null && (n = this.N().length()) != this.field_2) {
            this.field_0.n();
            this.field_2 = n;
        }
    }

    @Override
    public void i() {
    }

    @Override
    public void a(Class1217 class1217) {
        if (this.field_0 != null) {
            super.a(class1217);
            return;
        }
        if (class1217.c().equals((Object)Class250.RIGHT_CLICK)) {
            this.c("");
            ((Class1304)this.field_1.l()).ar();
        }
        if (Class1516.field_38 != null && !this.q().b(class1217.a(), class1217.b())) {
            Class1516.field_38 = null;
            this.field_1.f(false);
            this.a(false);
        }
    }

    @Override
    public double g() {
        return 0.0;
    }

    @Override
    public double h() {
        return 20.0;
    }
}

