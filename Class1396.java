/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1284;
import manthe.Class1290;
import manthe.Class1342;
import manthe.Class908;

public class Class1396
extends Class1342 {
    private boolean field_0 = false;
    private String field_1;
    private Class1284 field_2;

    public Class1396(Class1290 class1290) {
        super("");
        this.I.b("newnext");
        this.a(new Class908(this, class1290));
    }

    @Override
    public void a() {
        if (this.field_2 != null) {
            if (this.field_2.b()) {
                this.I.a(false);
                this.field_2.c(this.d());
                this.field_2.a(this.c());
                return;
            }
            this.field_2 = null;
            this.F().M();
        }
        this.I.a(true);
        if (this.field_0) {
            this.c("");
            this.b(Class1396.b.field_15);
            this.b("Press a key to bind");
            this.I.b("newbind");
            this.f(false);
        } else {
            this.b(Class1396.b.field_13);
            this.b("Type name");
            this.I.b("newnext");
            this.f(true);
        }
        super.a();
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return this.field_2 != null ? this.field_2.f() : 20.0;
    }

    @Override
    public void Q() {
        if (!this.field_0) {
            if (!this.L()) {
                this.c("");
                return;
            }
            this.field_1 = this.N();
        }
        this.field_0 = !this.field_0;
        this.G = this.field_0 ? Class1396.b.field_11 : null;
    }

    static boolean method_0(Class1396 class1396) {
        return class1396.field_0;
    }

    static String method_1(Class1396 class1396) {
        return class1396.field_1;
    }

    static Class1284 method_2(Class1396 class1396, Class1284 class1284) {
        class1396.field_2 = class1284;
        return class1396.field_2;
    }

    static Class1284 method_3(Class1396 class1396) {
        return class1396.field_2;
    }
}

