/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1025;
import manthe.Class1026;
import manthe.Class1028;
import manthe.Class1105;
import manthe.Class1516;
import manthe.Class159;
import manthe.Class207;
import manthe.Class938;

public class Class1090
extends Class1105 {
    private final Class1025 field_0;

    public Class1090(Class1025 class1025) {
        super(class1025.X().E(), class1025.ah());
        this.field_0 = class1025;
        this.b(15.0);
        Class1516 class1516 = Class938.field_6.H().b(Class1516.class);
        Class1028 class1028 = this.W();
        class1028.a(new Class159(this));
        this.a(new Class207(this, class1516, class1025));
        if (!(class1025 instanceof Class1026)) {
            this.k(true);
        }
        this.l(false);
    }

    public Class1025 ac() {
        return this.field_0;
    }

    @Override
    public boolean i() {
        return true;
    }

    @Override
    public void F() {
        super.F();
        Class1516 class1516 = Class938.field_6.H().b(Class1516.class);
        if (class1516 == null) {
            return;
        }
        if (!this.G()) {
            this.field_0.a(false);
        } else {
            if (this.field_0.t() < -100.0 || this.field_0.k() < -100.0) {
                this.field_0.a(50.0);
                this.field_0.d(50.0);
            }
            this.field_0.a(true);
            class1516.a(this.field_0);
            if (class1516.Z()) {
                this.field_0.a(this.e());
            }
            Class938.field_6.F().d().remove(this.field_0);
            Class938.field_6.F().d().add(0, this.field_0);
        }
        class1516.b(this.field_0);
    }
}

