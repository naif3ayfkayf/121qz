/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1025;
import manthe.Class1040;
import manthe.Class1067;
import manthe.Class1516;
import manthe.Class251;
import manthe.Class725;
import manthe.Class92;
import manthe.Class938;

public class Class1069
extends Class1025 {
    private final Class1067 field_0;
    private boolean field_1;

    public Class1069(String string, int n, int n6) {
        super(string, false);
        this.n(true);
        if (Class725.b(string)) {
            this.field_0 = new Class1040(string, n, n6, 0.8f);
        } else {
            this.field_0 = new Class1067(string, true);
            this.field_0.c(n);
            this.field_0.b(n6);
        }
        this.field_0.b(new Color(45, 45, 45));
        this.field_0.j(false);
        Class1516 class1516 = Class938.field_6.H().b(Class1516.class);
        this.field_0.a(new Class251(this, class1516));
    }

    public Class1067 al() {
        return this.field_0;
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        this.Z().a(false);
        this.a(this.field_0.t());
        this.d(this.field_0.k() + this.field_0.b() + 2.0);
        if (this.z()) {
            this.b(0.0);
        }
    }

    @Override
    public void b(int n, int n6, int n10) {
        if (!this.g() && !this.field_0.g()) {
            this.f(true);
            this.field_1 = false;
            Class92 class92 = Class938.field_6.H().b(Class1516.class).ak();
            class92.a(null);
            return;
        }
    }

    static boolean method_0(Class1069 class1069, boolean bl) {
        class1069.field_1 = bl;
        return class1069.field_1;
    }

    static boolean method_1(Class1069 class1069) {
        return class1069.field_1;
    }
}

