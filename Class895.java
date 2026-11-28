/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class1025;
import manthe.Class1026;
import manthe.Class1029;
import manthe.Class1032;
import manthe.Class1034;
import manthe.Class1035;
import manthe.Class1036;
import manthe.Class1038;
import manthe.Class1043;
import manthe.Class1045;
import manthe.Class1051;
import manthe.Class1054;
import manthe.Class1057;
import manthe.Class106;
import manthe.Class1061;
import manthe.Class1063;
import manthe.Class1064;
import manthe.Class1070;
import manthe.Class1073;
import manthe.Class1077;
import manthe.Class1078;
import manthe.Class1079;
import manthe.Class1084;
import manthe.Class1316;
import manthe.Class1402;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class66;
import manthe.Class900;
import manthe.Class938;

public class Class895 {
    public static Class1063 field_0;
    public static Class1077 field_1;
    public static Class1029 field_2;
    public static Class1064 field_3;
    public static Class1084 field_4;
    public static Class1036 field_5;
    public static Class1073 field_6;
    public static Class1057 field_7;
    public static Class1035 field_8;
    public static Class1051 field_9;
    public static Class1038 field_10;
    public static Class1061 field_11;
    public static Class1045 field_12;
    public static Class1026 field_13;
    public static Class1079 field_14;
    public static Class1032 field_15;
    public static Class1043 field_16;
    private final List<Class1025> field_17 = new CopyOnWriteArrayList<Class1025>();
    private final List<Class1025> field_18 = new CopyOnWriteArrayList<Class1025>();

    public static void b() {
        field_0 = null;
        field_1 = null;
        field_2 = null;
        field_3 = null;
        field_4 = null;
        field_5 = null;
        field_6 = null;
        field_7 = null;
        field_8 = null;
        field_9 = null;
        field_10 = null;
        field_11 = null;
        field_12 = null;
        field_13 = null;
        field_14 = null;
        field_15 = null;
        field_16 = null;
    }

    public void c() {
        List<Class106> list = Class106.b();
        this.field_17.clear();
        this.d().clear();
        for (Class106 class66 : list) {
            if (class66.equals(Class106.field_0) || class66.equals(Class106.field_7)) continue;
            Class1034 class1034 = new Class1034(class66);
            ArrayList<Class1405> arrayList = new ArrayList<Class1405>(Class938.field_6.H().e());
            Collections.sort(arrayList, new Class900());
            for (Class1405 class1405 : arrayList) {
                if (class1405.Q() != class66) continue;
                class1034.a(class1405);
            }
            class1034.al();
            if (class1034.aj().v().size() <= 0) continue;
            this.field_17.add(class1034);
        }
        field_13 = new Class1026();
        this.field_17.add(field_13);
        field_1 = new Class1077();
        this.field_17.add(field_1);
        field_5 = new Class1036();
        this.field_17.add(field_5);
        field_3 = new Class1064();
        this.field_17.add(field_3);
        field_4 = new Class1084();
        this.field_17.add(field_4);
        this.field_17.add(new Class1070());
        this.field_17.add(new Class1054());
        this.field_17.add(new Class1078());
        field_0 = new Class1063();
        this.field_17.add(field_0);
        field_12 = new Class1045();
        this.field_17.add(field_12);
        field_11 = new Class1061();
        this.field_17.add(field_11);
        Iterator<Class66> iterator = this.field_17.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                field_0.al();
                field_10 = new Class1038();
                this.field_17.add(field_10);
                field_16 = new Class1043();
                this.field_17.add(field_16);
                field_7.a(new Class1402(this));
                field_9 = new Class1051();
                this.a();
                this.d().addAll(this.field_17);
                Class1516.V();
                Class1516.field_2.U();
                return;
            }
            Class1025 class1025 = (Class1025)iterator.next();
            if (!class1025.ag()) continue;
            field_0.e(class1025.ac());
        }
    }

    public void a() {
        int n = 0;
        List<Class1025> list = this.field_17;
        Iterator<Class1025> iterator = list.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Class1516.a(null);
                return;
            }
            Class1025 class1025 = iterator.next();
            if (class1025.ad()) continue;
            if (!class1025.equals(field_0)) {
                class1025.a(false);
                class1025.f(true);
                class1025.a(90.0);
                class1025.d(n += 22);
            } else {
                class1025.a(true);
                class1025.f(false);
                class1025.a(5.0);
                class1025.d(22.0);
            }
            if (class1025.ac() == null || !class1025.ac().G()) continue;
            class1025.ac().F();
        }
    }

    public Class1025 a(String string) {
        Class1025 class1025;
        Iterator<Class1025> iterator = this.d().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class1025 = iterator.next()).X().E().equalsIgnoreCase(string));
        return class1025;
    }

    public List<Class1025> d() {
        return this.field_18;
    }

    public void a(JsonArray jsonArray) {
        if (jsonArray.size() == 0) {
            return;
        }
        jsonArray = jsonArray.get(0).getAsJsonArray();
        int n = 0;
        while (n < jsonArray.size()) {
            try {
                JsonObject jsonObject;
                JsonElement jsonElement = jsonArray.get(n);
                if (jsonElement.isJsonObject() && !jsonElement.isJsonNull() && (jsonObject = jsonElement.getAsJsonObject()).get("title") != null && !jsonObject.get("title").isJsonNull()) {
                    for (Class1316 class1316 : Class1516.T()) {
                        if (!class1316.ad().equals(jsonObject.get("title").getAsString())) continue;
                        class1316.a(jsonObject);
                    }
                    Class1025 class1025 = this.a(jsonObject.get("title").getAsString());
                    if (class1025 != null) {
                        class1025.a(jsonObject);
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++n;
        }
        return;
    }

    public JsonArray e() {
        JsonArray jsonArray = new JsonArray();
        if (Class1516.field_2.ab()) {
            for (Class1316 class1316 : Class1516.T()) {
                jsonArray.add((JsonElement)class1316.l());
            }
        } else {
            for (Class1025 class1025 : this.d()) {
                jsonArray.add((JsonElement)class1025.ak());
            }
        }
        return jsonArray;
    }

    static {
        field_6 = new Class1073();
        field_7 = new Class1057();
        field_8 = new Class1035();
        field_14 = new Class1079();
        field_15 = new Class1032();
    }
}

