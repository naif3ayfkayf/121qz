/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1295;
import manthe.Class1297;
import manthe.Class1316;
import manthe.Class1340;
import manthe.Class1347;
import manthe.Class1348;
import manthe.Class1373;
import manthe.Class1380;
import manthe.Class1388;
import manthe.Class248;
import manthe.Class868;
import manthe.Class938;
import manthe.Class977;

public class Class1324
extends Class1316
implements Class248 {
    private boolean field_0 = true;
    private Class1348 field_1;
    private Class1295 field_2;
    private Class1295 field_3;
    private Class1295 field_4;
    private Class1295 field_5;
    private Class1340 field_6;

    public Class1324() {
        this.field_6 = new Class1340(Class1324.b.field_16);
        this.a(Class1324.b.field_14);
        this.c(300.0);
        this.a(100.0);
        this.a(false);
        this.W().e(false);
        this.W().b("wrap");
        this.a(new Class1388(this, this, "newfriends", "Enemies"));
        this.field_1 = new Class1348(Class938.field_6.b().field_5);
        this.field_2 = new Class1295(Class938.field_6.N().field_4);
        this.field_3 = new Class1295(Class938.field_6.b().field_1);
        this.field_4 = new Class1295(Class938.field_6.N().field_2);
        this.field_5 = new Class1295(Class938.field_6.N().field_3);
        this.field_1.a(Class1324.b.field_13);
        this.field_2.a(Class1324.b.field_13);
        this.field_3.a(Class1324.b.field_13);
        this.field_4.a(Class1324.b.field_13);
        this.field_5.a(Class1324.b.field_13);
        this.field_1.a(false);
        this.field_2.a(false);
        this.field_3.a(false);
        this.field_4.a(false);
        this.field_5.a(false);
        this.field_6.a(false);
    }

    public void ak() {
        this.J();
        this.a(this.field_1, this.field_2, this.field_3, this.field_4, this.field_5, this.field_6);
        this.a((Class1297)new Class1347("Username / Alias"), new Object[0]);
        Iterator<Class977> iterator = Class938.field_6.b().e().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.M();
                return;
            }
            Class977 class977 = iterator.next();
            this.a((Class1297)new Class1373(class977).a(new Class868(this, class977)), new Object[0]);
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

    @Override
    public String ad() {
        return "Enemies";
    }

    static Class1348 method_0(Class1324 class1324) {
        return class1324.field_1;
    }

    static Class1295 method_1(Class1324 class1324) {
        return class1324.field_2;
    }

    static Class1295 method_2(Class1324 class1324) {
        return class1324.field_3;
    }

    static Class1295 method_3(Class1324 class1324) {
        return class1324.field_4;
    }

    static Class1295 method_4(Class1324 class1324) {
        return class1324.field_5;
    }

    static Class1340 method_5(Class1324 class1324) {
        return class1324.field_6;
    }
}

