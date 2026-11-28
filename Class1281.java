/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class106;
import manthe.Class1297;
import manthe.Class1336;
import manthe.Class1337;
import manthe.Class1375;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class282;
import manthe.Class336;
import manthe.Class938;

public class Class1281
extends Class1336 {
    public Class1281() {
        super(Class106.field_0);
        this.a(Class1281.b.field_13);
        this.W().e(false);
        this.W().b("wrap");
        this.P = false;
        this.a(new Class1375(this));
    }

    @Override
    public void V() {
        if (this.c() != 7.0) {
            this.aq();
        }
    }

    @Override
    public void K() {
    }

    @Override
    public void S() {
    }

    public void b(String string) {
        this.J();
        if (string == null || string.length() < 1) {
            return;
        }
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (class1405.Q().equals(Class106.field_0) || !class1405.H().toLowerCase().contains(string.toLowerCase())) continue;
            Class1337 class1337 = new Class1337(this, class1405);
            this.a((Class1297)class1337, new Object[0]);
            class1337.R();
        }
        return;
    }

    public void aq() {
        Class282 class282 = Class336.p();
        this.a((double)class282.g() / 2.0 - this.e() / 2.0, 7.0);
    }

    @Override
    public void n() {
    }

    @Override
    public String ad() {
        return "ModuleSearch";
    }

    @Override
    public boolean b() {
        return Class1516.field_2.field_24.v().equals(Class1516.field_2.field_21);
    }
}

