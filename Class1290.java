/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1217;
import manthe.Class1284;
import manthe.Class1297;
import manthe.Class1316;
import manthe.Class1341;
import manthe.Class1380;
import manthe.Class1396;
import manthe.Class1418;
import manthe.Class1436;
import manthe.Class248;
import manthe.Class970;

public class Class1290
extends Class1316
implements Class248 {
    public static Class1290 field_0;
    private boolean field_1;
    private Class1284 field_2;

    public Class1290() {
        this.a(Class1290.b.field_14);
        this.c(300.0);
        this.a(100.0);
        this.field_1 = true;
        this.a(false);
        this.W().e(false);
        this.W().b("wrap");
        this.a(new Class1341(this, "newmacros", "Macros"));
        this.a(new Class1297[]{new Class1396(this)});
        field_0 = this;
    }

    public void b(Class1436 class1436) {
        this.a(new Class1297[]{new Class1284(this, class1436)});
    }

    public void a(Class1436 class1436) {
        Iterator<Class1297> iterator = this.w().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            if (!(class1297 instanceof Class1284) || !((Class1284)class1297).N().l().equals(class1436.l())) continue;
            this.a(class1297);
        }
        return;
    }

    @Override
    public void E() {
        if (this.field_2 == null) {
            super.E();
            return;
        }
        if (this.field_2.x()) {
            this.field_2.E();
        }
    }

    @Override
    public void b(Class1217 class1217) {
        if (this.field_2 != null) {
            this.field_2.b(class1217);
            return;
        }
        super.b(class1217);
    }

    @Override
    public void C() {
        super.C();
        if (this.field_2 != null) {
            double d3 = this.field_2.c() + this.field_2.f() - (this.c() + this.L());
            if (d3 > 0.0) {
                this.f(this.P() - d3);
            }
            Class970.c(this.d(), this.c(), this.e(), Math.min(this.f(), this.L()), Class1418.a(this.I(), 100));
            this.field_2.C();
        }
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    @Override
    public void n() {
        this.field_1 = !this.field_1;
        this.method_0();
    }

    private void method_0() {
        Iterator<Class1297> iterator = this.w().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.M();
                return;
            }
            Class1297 class1297 = iterator.next();
            if (class1297 instanceof Class1380) continue;
            class1297.a(this.field_1);
        }
    }

    @Override
    public boolean m() {
        return this.field_1;
    }

    public Class1284 ak() {
        return this.field_2;
    }

    public void a(Class1284 class1284) {
        this.field_2 = class1284;
    }

    @Override
    public String ad() {
        return "Macros";
    }
}

