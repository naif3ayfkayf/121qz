/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import manthe.Class1070;
import manthe.Class1280;
import manthe.Class1295;
import manthe.Class1297;
import manthe.Class1309;
import manthe.Class1321;
import manthe.Class1348;
import manthe.Class1381;
import manthe.Class1392;
import manthe.Class1397;
import manthe.Class1516;
import manthe.Class967;

public class Class1277
extends Class1321 {
    private Class1280<Class967> field_0;
    private Class1280<Class967> field_1;
    private Class1348 field_2;
    private Class1348 field_3;
    private Class1348 field_4;
    private Class1280<Class967> field_5;
    private Class1280<Class967> field_6;
    private Class1397 field_7;
    private Class1397 field_8;
    private Class1397 field_9;
    private Class1295 field_10;
    private Class1397 field_11;
    private Class1397 field_12;
    private Class1295 field_13;
    private Class1295 field_14;

    public Class1277() {
        this.field_0 = new Class1280(Class1070.al().field_2);
        this.field_1 = new Class1280(Class1070.al().field_11);
        this.field_2 = new Class1348(Class1070.al().field_18);
        this.field_3 = new Class1348(Class1070.al().field_19);
        this.field_4 = new Class1348(Class1070.al().field_20);
        this.field_5 = new Class1280(Class1070.al().field_14);
        this.field_6 = new Class1280(Class1070.al().field_17);
        this.field_7 = new Class1397(Class1070.al().field_4);
        this.field_8 = new Class1397(Class1070.al().field_3);
        this.field_9 = new Class1397(Class1070.al().field_5);
        this.field_10 = new Class1295(Class1070.al().field_22);
        this.field_11 = new Class1397(Class1070.al().field_6);
        this.field_12 = new Class1397(Class1070.al().field_7);
        this.field_13 = new Class1295(Class1070.al().field_21);
        this.field_14 = new Class1295(Class1070.al().field_23);
        this.a(new Class1381(this, "newradar", "Radar"));
        this.b(this.field_0, this.field_1, this.field_2, this.field_3, this.field_4, this.field_5, this.field_6, this.field_7, this.field_8, this.field_9, this.field_10, this.field_11, this.field_12, this.field_13, this.field_14);
        this.a((Class1297)new Class1392(this), new Object[0]);
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    @Override
    public String ad() {
        return "Radar";
    }

    @Override
    public void a(JsonObject jsonObject) {
        super.a(jsonObject);
        Class1516.b(Class1309.class).n().f(this.b());
    }
}

