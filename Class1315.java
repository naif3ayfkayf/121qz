/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import java.util.Locale;
import manthe.Class1220;
import manthe.Class1297;
import manthe.Class1300;
import manthe.Class1335;
import manthe.Class1371;
import manthe.Class33;
import manthe.Class970;

public class Class1315
extends Class1335 {
    private final int field_0 = 21;
    private int field_1 = 21;
    private boolean field_2 = false;
    private Class1300 field_3;

    public Class1315(Class1300 class1300) {
        this.field_3 = class1300;
        this.P = false;
        this.W().e(false);
        this.W().a(false);
        this.W().c(false);
        this.W().d(false);
    }

    public void m() {
        int n = 0;
        this.J();
        Iterator<Class33> iterator = Class1220.c().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.field_2 = true;
                return;
            }
            Class33 class33 = iterator.next();
            if (n >= this.field_1) {
                return;
            }
            if (this.field_3.m().length() > 0 && !class33.r().toLowerCase(Locale.ROOT).contains(this.field_3.m().toLowerCase(Locale.ROOT)) && !this.field_3.m().equalsIgnoreCase(class33.l().toString())) continue;
            this.a((Class1297)new Class1371(class33), n > 0 && (n + 1) % 3 == 0 ? "wrap" : "");
            ++n;
        }
    }

    @Override
    public void a(boolean bl) {
        super.a(bl);
        this.n();
    }

    @Override
    public void V() {
        double d3;
        double d4 = this.Q().b() + this.Q().c();
        if (d4 + 1.0 > (d3 = this.c() + this.L()) && !this.field_2) {
            this.field_1 += 21;
            double d5 = this.P();
            this.m();
            this.h(d5);
        }
    }

    @Override
    public void C() {
        super.C();
        Class970.c(this.d() - 4.0, this.c(), 0.5, this.L() + 2.0, Class1315.b.field_16);
    }

    public void n() {
        this.field_2 = false;
        this.field_1 = 21;
    }

    @Override
    public void K() {
    }

    @Override
    public String ad() {
        return "publicprofilebrowser";
    }

    @Override
    public double g() {
        return 211.0;
    }
}

