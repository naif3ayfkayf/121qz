/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1066;
import manthe.Class1072;
import manthe.Class1105;
import manthe.Class1112;
import manthe.Class1116;
import manthe.Class1131;
import manthe.Class126;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class1415;
import manthe.Class1420;
import manthe.Class1432;
import manthe.Class145;
import manthe.Class1460;
import manthe.Class1462;
import manthe.Class1482;
import manthe.Class1483;
import manthe.Class1494;
import manthe.Class1501;
import manthe.Class1504;
import manthe.Class169;
import manthe.Class175;
import manthe.Class44;
import manthe.Class865;
import manthe.Class895;
import manthe.Class90;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;
import manthe.Class991;

public class Class1035
extends Class1025 {
    private final Class1072 field_0 = new Class1072("Profile preview", Class865.field_1, 0.7);
    private final Class1405[] field_1 = new Class1405[]{Class938.field_6.H().b(Class1460.class), Class938.field_6.H().b(Class1501.class), Class938.field_6.H().b(Class1494.class), Class938.field_6.H().b(Class1504.class), Class938.field_6.H().b(Class1482.class), Class938.field_6.H().b(Class1415.class), Class938.field_6.H().b(Class1432.class), Class938.field_6.H().b(Class1483.class), Class938.field_6.H().b(Class1462.class)};
    private final boolean[] field_2 = new boolean[this.field_1.length];
    private Class1066 field_3;
    private Class1030 field_4;
    private Class44 field_5;

    public Class1035() {
        super("viewer", false);
        this.aj().a(new Class126(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.method_0();
        this.c(90.0);
        this.b(200.0);
        this.a(new Class1420(this));
    }

    private void method_0() {
        this.field_3 = new Class1066(false);
        this.field_3.a(new Class126(0.0, 0.0, 5000, 1, new Class969(0, 2, 0, 0)));
        this.d(this.field_3);
        this.field_0.c(65.0);
        this.field_0.b(12.0);
        this.field_3.b(this.field_0);
        this.field_4 = new Class1030(false);
        this.field_4.c(80.0);
        this.field_4.b(210.0);
        this.d(this.field_4);
    }

    @Override
    public void c() {
        this.a(this.field_5 != null);
        this.d(false);
        this.f(false);
        this.Z().a(false);
        this.a(Class895.field_6.t() - this.q());
        this.d(Class895.field_6.k());
        this.field_4.b(198.0);
        super.c();
    }

    @Override
    public void c(boolean bl) {
        super.c(false);
    }

    public void a(Class44 class44) {
        this.field_5 = class44;
        if (class44 == null) {
            return;
        }
        this.field_4.A().J();
        this.field_0.a(class44.r());
        String string = new String(Class90.a(Class1.gp(class44.l().toString())));
        if (string.length() == 0) {
            return;
        }
        JsonReader jsonReader = new JsonReader((Reader)new StringReader(string));
        jsonReader.setLenient(true);
        JsonElement jsonElement = (JsonElement)new Gson().fromJson(jsonReader, JsonElement.class);
        if (jsonElement == null || jsonElement.isJsonNull() || !jsonElement.isJsonArray()) {
            return;
        }
        JsonArray jsonArray = jsonElement.getAsJsonArray();
        if (jsonArray.size() == 0) {
            return;
        }
        JsonObject jsonObject = jsonArray.get(0).getAsJsonObject();
        this.b(jsonObject);
    }

    public void b(JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject.get("data").getAsJsonObject();
        JsonArray jsonArray = jsonObject2.get("modules").getAsJsonArray();
        int n = 0;
        Class1405[] class1405Array = this.field_1;
        int n6 = class1405Array.length;
        int n10 = 0;
        while (n10 < n6) {
            Class1405 class1405 = class1405Array[n10];
            try {
                Iterator iterator = jsonArray.iterator();
                while (iterator.hasNext()) {
                    try {
                        JsonElement jsonElement = (JsonElement)iterator.next();
                        JsonObject jsonObject3 = jsonElement.getAsJsonObject();
                        String string = jsonObject3.get("name").getAsString();
                        if (!string.equals(class1405.H())) continue;
                        this.method_1(class1405, jsonObject3.get("values").getAsJsonArray(), n);
                    }
                    catch (Exception exception) {}
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++n;
            ++n10;
        }
        return;
    }

    private void method_1(Class1405 class1405, JsonArray jsonArray, int n) {
        Class1066 class1066 = new Class1066(false);
        class1066.b(c);
        class1066.j(false);
        class1066.a(new Class126(0.0, 4.0, 5000, 1, new Class969(0, 2, 0, 2)));
        class1066.b(15.0);
        class1066.c(80.0);
        Class1066 class10662 = new Class1066(false);
        class10662.a(new Class126(0.0, 4.0, 5000, 1, new Class969(1, 0, 1, 0)));
        class10662.c(80.0);
        class10662.b(15.0);
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<Class945> arrayList2 = new ArrayList<Class945>();
        Object object = jsonArray.iterator();
        while (true) {
            Iterator<Class169> iterator;
            String string;
            JsonObject jsonObject;
            if (object.hasNext()) {
                JsonElement jsonElement = (JsonElement)object.next();
                jsonObject = jsonElement.getAsJsonObject();
                string = jsonObject.get("id").getAsString();
                if (arrayList.contains(string)) continue;
                iterator = class1405.r().iterator();
            } else {
                object = new Class1112(n, class1405.H(), arrayList2);
                if (this.field_2[n]) {
                    ((Class1105)object).F();
                }
                ((Class1105)object).W().e(true);
                ((Class1105)object).V().e(true);
                ((Class1105)object).c(80.0);
                ((Class1105)object).b(12.0);
                class1066.b((Class945)object);
                class10662.b(class1066);
                this.field_4.d(class10662);
                return;
            }
            while (iterator.hasNext()) {
                Class169 class169 = iterator.next();
                if (class169.o() != null || !string.equals(class169.e())) continue;
                this.method_2(arrayList2, class169, jsonObject, jsonArray);
                break;
            }
            arrayList.add(string);
        }
    }

    private void method_2(List<Class945> list, Class169 class169, JsonObject jsonObject, JsonArray jsonArray) {
        double d3;
        Class169 class1692;
        if (class169 instanceof Class175) {
            class1692 = (Class175)class169;
            d3 = jsonObject.get("minimum").getAsDouble();
            double d4 = jsonObject.get("maximum").getAsDouble();
            Class1131 object = new Class1131(((Class1131)class1692.c()).W(), ((Class1131)class1692.c()).E(), 0.1, "#.#", "", class1692.H());
            object.b(Class938.field_6.t().field_27.K());
            object.b(true);
            Class175 class175 = new Class175((Object)null, class169.e(), object);
            class175.a(new Double[]{d3, d4});
            object.a(class175);
            object.h(d3);
            object.f(d4);
            object.c(78.0);
            object.b(7.0);
            list.add(object);
        }
        if (class169 instanceof Class137) {
            class1692 = (Class137)class169;
            d3 = jsonObject.get("value").getAsDouble();
            Class1116 class1116 = new Class1116(((Class1116)class1692.c()).C(), ((Class1116)class1692.c()).D(), "#.#", "", class1692.H());
            class1116.b(Class938.field_6.t().field_27.K());
            class1116.b(true);
            Class137 class137 = new Class137((Object)null, class169.e(), class1116);
            class137.b(d3);
            class1116.a(class137);
            class1116.f(d3);
            class1116.c(78.0);
            class1116.b(7.0);
            list.add(class1116);
        }
        if (class169 instanceof Class133) {
            class1692 = (Class133)class169;
            boolean bl = jsonObject.get("value").getAsBoolean();
            Class991 class991 = new Class991(class169.e(), 10.0);
            class991.b(true);
            class991.b(Class938.field_6.t().field_27.K());
            Class133 class133 = new Class133((Object)null, class169.e(), class991);
            class133.a((Boolean)bl);
            class991.a(class133);
            class991.b(10.0);
            list.add(class991);
            if (bl) {
                for (Class169 class1693 : ((Class145)class1692).t()) {
                    for (JsonElement jsonElement : jsonArray) {
                        JsonObject jsonObject2 = jsonElement.getAsJsonObject();
                        String string = jsonObject2.get("id").getAsString();
                        if (!string.equals(class1693.e())) continue;
                        this.method_2(list, class1693, jsonObject2, jsonArray);
                    }
                }
            }
        }
    }

    public Class44 al() {
        return this.field_5;
    }

    static boolean[] method_3(Class1035 class1035) {
        return class1035.field_2;
    }
}

