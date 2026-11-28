/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1016;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1085;
import manthe.Class130;
import manthe.Class191;
import manthe.Class945;
import manthe.Class969;

public class Class1039
extends Class1066 {
    private final Class1066 field_0;
    private final List<Class1085> field_1 = new ArrayList<Class1085>();
    private Class1085 field_2;

    public Class1039() {
        super(false);
        this.a(new Class130(0.0, 0.0, 2, 1, new Class969(0, -1, 0, 0)));
        this.field_0 = new Class1066(false);
        this.field_0.a(new Class130(1.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.field_0.b(50.0);
        this.field_0.c(72.0);
        Class1067 class1067 = new Class1067("+", true);
        class1067.j(false);
        class1067.b(c);
        class1067.b(8.0);
        class1067.c(72.0);
        class1067.a(new Class1016(this));
        this.b(this.field_0);
        this.b(class1067);
        this.method_2();
    }

    private List<Class191> method_0() {
        ArrayList<Class191> arrayList = new ArrayList<Class191>();
        int n = 0;
        while (n < 9) {
            Class191 class191 = new Class191(0);
            arrayList.add(class191);
            ++n;
        }
        return arrayList;
    }

    public Class1085 a(List<Class191> list) {
        Class1085 class1085 = new Class1085(this, list);
        this.field_1.add(class1085);
        this.field_0.b(class1085);
        if (this.field_2 == null) {
            this.b(class1085);
        }
        return class1085;
    }

    private void method_1(Class1085 class1085) {
        this.field_1.remove(class1085);
        this.field_0.a((Class945)class1085);
    }

    public Class1085 y() {
        return this.field_2;
    }

    public void b(Class1085 class1085) {
        this.field_2 = class1085;
        Iterator<Class1085> iterator = this.field_1.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                class1085.d(true);
                return;
            }
            Class1085 class10852 = iterator.next();
            if (class10852.equals(class1085)) continue;
            class10852.d(false);
        }
    }

    public JsonObject a() {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        for (Class1085 class1085 : this.field_1) {
            jsonArray.add((JsonElement)Class1085.method_1(class1085));
        }
        if (this.field_2 == null) {
            jsonObject.addProperty("selected", (Number)0);
        } else {
            jsonObject.addProperty("selected", (Number)this.field_1.indexOf(this.field_2));
        }
        jsonObject.add("panels", (JsonElement)jsonArray);
        return jsonObject;
    }

    private void method_2() {
        this.a(this.method_0());
        this.b(this.field_1.get(0));
    }

    public void a(JsonObject jsonObject) {
        ArrayList<Class1085> arrayList = new ArrayList<Class1085>();
        arrayList.addAll(this.field_1);
        for (Class1085 class1085 : arrayList) {
            this.method_1(class1085);
        }
        if (!jsonObject.has("panels")) {
            this.method_2();
            return;
        }
        JsonArray jsonArray = jsonObject.get("panels").getAsJsonArray();
        int n = jsonObject.get("selected").getAsInt();
        int n6 = jsonArray.size();
        for (int i = 0; i < n6; ++i) {
            Class1085 class1085 = new Class1085(this, this.method_0());
            class1085.a(jsonArray.get(i).getAsJsonObject());
            this.field_1.add(class1085);
            this.field_0.b(class1085);
        }
        if (this.field_1.isEmpty()) {
            this.method_2();
        } else {
            this.b(this.field_1.get(n));
        }
    }

    static List method_3(Class1039 class1039) {
        return class1039.method_0();
    }

    static void method_4(Class1039 class1039, Class1085 class1085) {
        class1039.method_1(class1085);
    }
}

