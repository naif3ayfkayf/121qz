/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1278;
import manthe.Class1330;
import manthe.Class1342;

public class Class1353
extends Class1342 {
    private int field_0;
    private boolean field_1;
    private Class1330 field_2;

    public Class1353(Class1330 class1330, String string, boolean bl) {
        super(string);
        this.field_2 = class1330;
        this.field_1 = bl;
        this.G = ((Class1278)class1330.m()).S() ? Class1353.b.field_2 : Class1353.b.field_0;
    }

    public Class1353(Class1330 class1330, String string) {
        this(class1330, string, false);
    }

    @Override
    public void Q() {
        if (!this.L()) {
            this.c("");
            return;
        }
        String string = this.N();
        ((Class1278)this.field_2.m()).Q().a(string, -1);
        ((Class1278)this.field_2.m()).Q().d();
        this.field_2.ak();
        this.c("");
    }

    @Override
    public double l() {
        return this.e() - 35.0;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }

    public int S() {
        return this.field_0;
    }

    public boolean R() {
        return this.field_1;
    }
}

