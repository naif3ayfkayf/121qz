/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1297;
import manthe.Class1312;
import manthe.Class1316;
import manthe.Class1372;
import manthe.Class44;
import manthe.Class970;

public class Class1288
extends Class1316 {
    public static Class1288 field_0;

    public Class1288() {
        this.P = false;
        this.W().e(false);
        this.W().b("wrap");
        this.a(new Class1297[]{new Class1372("YOUR PROFILES")});
        field_0 = this;
    }

    @Override
    public void V() {
    }

    @Override
    public void C() {
        super.C();
        Class970.c(this.d(), this.c(), this.e() - 0.5, 0.5, Class1288.b.field_16);
    }

    @Override
    public void K() {
    }

    public void b(Class44 class44) {
        this.a(new Class1297[]{new Class1312(class44)});
    }

    public void a(Class44 class44) {
        Iterator<Class1297> iterator = this.w().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            if (!(class1297 instanceof Class1312) || !((Class1312)class1297).N().l().equals(class44.l())) continue;
            this.a(class1297);
        }
        return;
    }

    @Override
    public String ad() {
        return "privateprofiles";
    }
}

