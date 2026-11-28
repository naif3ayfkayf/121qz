/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import manthe.Class1027;
import manthe.Class1039;
import manthe.Class1046;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class130;
import manthe.Class191;
import manthe.Class271;
import manthe.Class938;
import manthe.Class969;
import manthe.Class995;

public class Class1085
extends Class1066 {
    private final List<Class191> field_0;
    private final HashMap<Class191, Class1046> field_1 = new HashMap();
    private boolean field_2;

    public Class1085(Class1039 class1039, List<Class191> list) {
        super(false);
        this.j(false);
        this.field_0 = list;
        this.b(Class938.field_6.t().field_27.K());
        this.a(new Class130(0.0, 0.0, 1, 2, new Class969(0, 0, 1, 0)));
        Class1067 class1067 = new Class1067("x", false);
        class1067.b(10.0);
        class1067.c(8.0);
        class1067.j(false);
        class1067.a(new Class271(this, class1039));
        Class1027 class1027 = new Class1027(this, true, list);
        class1027.b(10.0);
        class1027.c(65.0);
        class1027.a(new Class995(this, class1039));
        this.b(class1027);
        this.b(class1067);
    }

    public List<Class191> a() {
        return this.field_0;
    }

    public void a(List<Class191> list) {
        this.field_0.clear();
        int n = 0;
        while (n < 9) {
            Class191 class191 = list.get(n);
            this.field_0.add(class191);
            this.field_1.put(class191, new Class1046(0, false).a(class191));
            ++n;
        }
        return;
    }

    public void d(boolean bl) {
        this.field_2 = bl;
    }

    private JsonObject method_0() {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        Iterator<Class191> iterator = this.field_0.iterator();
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
            this.a().get(n6).a(jsonObject2);
            ++n6;
        }
        return;
    }

    static JsonObject method_1(Class1085 class1085) {
        return class1085.method_0();
    }

    static boolean method_2(Class1085 class1085) {
        return class1085.field_2;
    }
}

