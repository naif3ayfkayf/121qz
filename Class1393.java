/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1360;
import manthe.Class204;

public class Class1393
extends Class1360 {
    private Class204 field_0;

    public Class1393(Class204 class204) {
        super(Class1393.b.field_0, class204.a());
        this.field_0 = class204;
    }

    @Override
    public boolean n() {
        return this.field_0.c();
    }

    @Override
    public void a(Class1217 class1217) {
        this.field_0.a(!this.field_0.c());
    }

    public Class204 J() {
        return this.field_0;
    }

    @Override
    public void a() {
        String string = this.field_0.a();
        if (!this.field_0.b().equals(this.field_0.a()) && !this.l()) {
            string = "*" + this.field_0.e();
        }
        this.b(string);
        super.a();
    }
}

