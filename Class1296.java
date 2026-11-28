/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import manthe.Class1045;
import manthe.Class1278;
import manthe.Class1280;
import manthe.Class1295;
import manthe.Class1297;
import manthe.Class1309;
import manthe.Class1321;
import manthe.Class1351;
import manthe.Class1381;
import manthe.Class1516;

public class Class1296
extends Class1321 {
    private Class1280<String> field_0;
    private Class1295 field_1;
    private Class1295 field_2;
    private Class1295 field_3;
    private Class1295 field_4;
    private Class1295 field_5;
    private Class1295 field_6;
    private Class1278 field_7;

    public Class1296() {
        this.field_0 = new Class1280(Class1045.am().field_2);
        this.field_1 = new Class1295(Class1045.am().field_3);
        this.field_2 = new Class1295(Class1045.am().field_4);
        this.field_3 = new Class1295(Class1045.am().field_5);
        this.field_4 = new Class1295(Class1045.am().field_6);
        this.field_5 = new Class1295(Class1045.am().field_9);
        this.field_6 = new Class1295(Class1045.am().field_7);
        this.field_7 = new Class1278(Class1045.am().field_8);
        this.a(new Class1381(this, "newtextgui", "Text GUI"));
        this.field_0.a(Class1296.b.field_13);
        this.field_1.a(Class1296.b.field_13);
        this.field_2.a(Class1296.b.field_13);
        this.field_3.a(Class1296.b.field_13);
        this.field_4.a(Class1296.b.field_13);
        this.field_5.a(Class1296.b.field_13);
        this.field_6.a(Class1296.b.field_13);
        this.field_7.a(Class1296.b.field_13);
        this.b(this.field_0, this.field_1, this.field_2, this.field_3, this.field_4, this.field_5, this.field_6, this.field_7);
        this.a((Class1297)new Class1351(this), new Object[0]);
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    @Override
    public String ad() {
        return "Text GUI";
    }

    @Override
    public void a(JsonObject jsonObject) {
        super.a(jsonObject);
        Class1516.b(Class1309.class).al().f(this.b());
    }
}

