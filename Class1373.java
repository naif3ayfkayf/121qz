/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1360;
import manthe.Class977;

public class Class1373
extends Class1360 {
    private Class977 field_0;

    public Class1373(Class977 class977) {
        super(Class1373.b.field_2, class977.b());
        this.field_0 = class977;
    }

    @Override
    public boolean n() {
        return !this.field_0.e();
    }

    @Override
    public void a(Class1217 class1217) {
        this.field_0.a(!this.field_0.e());
    }

    @Override
    public void a() {
        String string = this.field_0.b();
        if (!this.field_0.c().equals(this.field_0.b()) && !this.l()) {
            string = "*" + this.field_0.a();
        }
        this.b(string);
        super.a();
    }

    public Class977 J() {
        return this.field_0;
    }
}

