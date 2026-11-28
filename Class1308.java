/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1169;
import manthe.Class1295;
import manthe.Class1297;
import manthe.Class1316;
import manthe.Class1340;
import manthe.Class1348;
import manthe.Class1363;
import manthe.Class1380;
import manthe.Class1384;
import manthe.Class1393;
import manthe.Class1399;
import manthe.Class204;
import manthe.Class248;
import manthe.Class938;

public class Class1308
extends Class1316
implements Class248 {
    private boolean field_0 = false;
    private Class1348 field_1;
    private Class1295 field_2;
    private Class1295 field_3;
    private Class1295 field_4;
    private Class1295 field_5;
    private Class1340 field_6;
    private Class1363 field_7;

    public Class1308() {
        this.field_6 = new Class1340(Class1308.b.field_16);
        this.field_1 = new Class1348(Class938.field_6.N().field_5);
        this.field_2 = new Class1295(Class938.field_6.N().field_4);
        this.field_3 = new Class1295(Class938.field_6.N().field_1);
        this.field_4 = new Class1295(Class938.field_6.N().field_2);
        this.field_5 = new Class1295(Class938.field_6.N().field_3);
        this.field_1.a(Class1308.b.field_13);
        this.field_2.a(Class1308.b.field_13);
        this.field_3.a(Class1308.b.field_13);
        this.field_4.a(Class1308.b.field_13);
        this.field_5.a(Class1308.b.field_13);
        this.field_1.a(false);
        this.field_2.a(false);
        this.field_3.a(false);
        this.field_4.a(false);
        this.field_5.a(false);
        this.field_6.a(false);
        this.a(Class1308.b.field_14);
        this.c(300.0);
        this.a(100.0);
        this.a(false);
        this.W().e(false);
        this.W().b("wrap");
        this.field_7 = new Class1384(this, this, "newfriends", "Friends");
        this.a(this.field_7);
        this.ak();
    }

    public void ak() {
        this.J();
        this.field_2.a(this.field_1);
        this.field_4.a(this.field_5);
        this.a(this.field_2, this.field_1, this.field_3, this.field_4, this.field_5, this.field_6);
        this.a((Class1297)new Class1399("Username / Alias"), new Object[0]);
        Iterator<Class204> iterator = Class938.field_6.N().e().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.M();
                return;
            }
            Class204 class204 = iterator.next();
            this.a((Class1297)new Class1393(class204).a(new Class1169(this, class204)), new Object[0]);
        }
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    @Override
    public void M() {
        boolean bl = this.field_7.J();
        if (this.field_0) {
            bl = false;
        }
        this.field_1.a(bl);
        this.field_2.a(bl);
        this.field_3.a(bl);
        this.field_4.a(bl);
        this.field_5.a(bl);
        this.field_6.a(bl);
        super.M();
    }

    @Override
    public void n() {
        for (Class1297 class1297 : this.w()) {
            if (class1297 instanceof Class1380) continue;
            class1297.a(this.field_0);
        }
        if (!this.field_0) {
            this.field_7.f(false);
        }
        this.M();
        this.field_0 = !this.field_0;
    }

    @Override
    public boolean m() {
        return this.field_0;
    }

    @Override
    public String ad() {
        return "Friends";
    }
}

