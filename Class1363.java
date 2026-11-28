/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1206;
import manthe.Class1306;
import manthe.Class1316;
import manthe.Class1341;

public class Class1363
extends Class1341 {
    private Class1306 field_0 = new Class1306("newsettings");
    private boolean field_1;

    public Class1363(Class1316 class1316, String string, String string2, double d3) {
        super(class1316, string, string2, d3);
        this.field_0.c(new Class1206(this));
        this.a(this.field_0);
    }

    public Class1363(Class1316 class1316, String string, String string2) {
        this(class1316, string, string2, 1.0);
    }

    @Override
    public void a() {
        super.a();
        this.field_0.d(this.field_1 ? Class1363.b.field_10 : null);
        double d3 = this.d() + this.e() - 12.5;
        this.getClass();
        this.field_0.c(d3 - 16.0);
        this.field_0.a(this.c());
        this.field_0.d(this.f());
    }

    public boolean J() {
        return this.field_1;
    }

    public void f(boolean bl) {
        this.field_1 = bl;
    }

    public void K() {
    }

    static boolean method_0(Class1363 class1363, boolean bl) {
        class1363.field_1 = bl;
        return class1363.field_1;
    }

    static boolean method_1(Class1363 class1363) {
        return class1363.field_1;
    }
}

