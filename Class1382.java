/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import manthe.Class1217;
import manthe.Class1289;
import manthe.Class1297;
import manthe.Class1319;
import manthe.Class1398;
import manthe.Class1516;
import manthe.Class191;
import manthe.Class424;
import manthe.Class968;
import manthe.Class970;

public class Class1382
extends Class1297 {
    private Class1319 field_0 = new Class1319("newclose");
    private List<Class191> field_1;
    private Class1398 field_2;
    private static String[] field_3;

    public Class1382(Class1398 class1398, List<Class191> list) {
        this.field_1 = list;
        this.field_2 = class1398;
        this.a(this.field_0);
    }

    @Override
    public void a() {
        boolean bl = this.field_2.N() != null && this.n().equals(this.field_2.N().n());
        Class970.a(this.d() + 5.0, this.c() + 1.0, this.e() - 10.0, this.f() - 2.0, bl ? Class1382.b.field_11 : Class1382.b.field_15);
        double d3 = this.d() + 10.0;
        Iterator<Class191> iterator = this.field_1.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.field_0.c(this.d() + this.e() - 10.0 - 8.0);
                this.field_0.a(this.c());
                this.field_0.d(this.f());
                return;
            }
            Class191 class191 = iterator.next();
            double d4 = 9.0;
            Class970.c(130.0, this.c() + this.f() / 2.0 - d4 / 2.0, 8.5, d4, Class1382.b.field_13);
            Class424 class424 = class191.a();
            if (class424 != null && class424.d()) {
                Class970.a(class424, 0.5, 130.0, this.c() + this.f() / 2.0 - 4.0);
            }
            d3 += 9.0;
        }
    }

    public Class1382 a(Class968 class968) {
        this.field_0.c(class968);
        return this;
    }

    public JsonObject l() {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        Iterator<Class191> iterator = this.field_1.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                jsonObject.add("hotbars", (JsonElement)jsonArray);
                return jsonObject;
            }
            Class191 class191 = iterator.next();
            jsonArray.add((JsonElement)class191.b());
        }
    }

    public void a(JsonObject jsonObject) {
        JsonArray jsonArray = jsonObject.getAsJsonArray("hotbars");
        int n = jsonArray.size();
        int n6 = 0;
        while (n6 < n) {
            JsonObject jsonObject2 = jsonArray.get(n6).getAsJsonObject();
            this.n().get(n6).a(jsonObject2);
            ++n6;
        }
        return;
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
    }

    @Override
    public void a(Class1217 class1217) {
        Class1516.b(Class1289.class).a(this);
        if (this.field_2.N().equals(this)) {
            Class1516.a(Class1289.class);
        }
        this.field_2.a(this);
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 15.0;
    }

    public List<Class191> n() {
        return this.field_1;
    }

    public void a(List<Class191> list) {
        this.field_1 = list;
    }

    public static void b(String[] stringArray) {
        field_3 = stringArray;
    }

    public static String[] m() {
        return field_3;
    }

    static {
        if (Class1382.m() != null) {
            Class1382.b(new String[5]);
        }
    }
}

