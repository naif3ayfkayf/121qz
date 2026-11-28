/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import manthe.Class1061;
import manthe.Class1295;
import manthe.Class1297;
import manthe.Class1309;
import manthe.Class1321;
import manthe.Class1356;
import manthe.Class1364;
import manthe.Class1381;
import manthe.Class1397;
import manthe.Class1516;

public class Class1294
extends Class1321 {
    private Class1397 field_0;
    private Class1397 field_1;
    private Class1397 field_2;
    private Class1295 field_3;

    public Class1294() {
        this.field_0 = new Class1397(Class1061.al().field_0);
        this.field_1 = new Class1397(Class1061.al().field_1);
        this.field_2 = new Class1397(Class1061.al().field_2);
        this.field_3 = new Class1295(Class1061.al().field_3);
        this.a(new Class1381(this, "newrearview", "Rearview"));
        this.field_0.a(Class1294.b.field_13);
        this.field_1.a(Class1294.b.field_13);
        this.field_2.a(Class1294.b.field_13);
        this.field_3.a(Class1294.b.field_13);
        this.b(this.field_0, this.field_1, this.field_2, this.field_3, new Class1356(this, Class1294.b.field_16));
        this.a((Class1297)new Class1364(this), new Object[0]);
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    @Override
    public String ad() {
        return "Rearview";
    }

    @Override
    public void a(JsonObject jsonObject) {
        super.a(jsonObject);
        Class1516.b(Class1309.class).am().f(this.b());
    }
}

