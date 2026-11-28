/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1217;
import manthe.Class1288;
import manthe.Class1297;
import manthe.Class1305;
import manthe.Class1316;
import manthe.Class1341;
import manthe.Class1346;
import manthe.Class1380;
import manthe.Class1418;
import manthe.Class248;
import manthe.Class44;
import manthe.Class970;

public class Class1333
extends Class1316
implements Class248 {
    private boolean field_0;
    private Class1305 field_1;

    public Class1333() {
        this.a(Class1333.b.field_14);
        this.c(300.0);
        this.a(100.0);
        this.field_0 = true;
        this.a(false);
        this.W().e(false);
        this.W().b("wrap");
        this.a(new Class1341(this, "newprofiles", "Profiles", 0.7));
        this.a(new Class1297[]{new Class1346()});
    }

    @Override
    public void E() {
        if (this.field_1 == null) {
            super.E();
            return;
        }
        if (this.field_1.x()) {
            this.field_1.E();
        }
    }

    @Override
    public void b(Class1217 class1217) {
        if (this.field_1 != null) {
            this.field_1.b(class1217);
            return;
        }
        super.b(class1217);
    }

    @Override
    public void C() {
        super.C();
        if (this.field_1 != null) {
            double d3 = this.field_1.c() + this.field_1.f() - (this.c() + this.L());
            if (d3 > 0.0) {
                this.f(this.P() - d3);
            }
            Class970.a(this.d(), this.c(), this.e(), Math.min(this.f(), this.L()), Class1418.a(this.I(), 100));
            this.field_1.C();
        }
    }

    public void a(Class44 class44) {
        this.a(new Class1297[]{new Class1305(this, class44)});
        Class1288.field_0.b(class44);
    }

    public void b(Class44 class44) {
        Iterator<Class1297> iterator = this.w().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Class1288.field_0.a(class44);
                return;
            }
            Class1297 class1297 = iterator.next();
            if (!(class1297 instanceof Class1305) || !((Class1305)class1297).N().l().equals(class44.l())) continue;
            this.a(class1297);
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
        this.field_0 = !this.field_0;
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
            class1297.a(this.field_0);
        }
    }

    @Override
    public boolean m() {
        return this.field_0;
    }

    public Class1305 ak() {
        return this.field_1;
    }

    public void a(Class1305 class1305) {
        this.field_1 = class1305;
    }

    @Override
    public String ad() {
        return "Profiles";
    }
}

