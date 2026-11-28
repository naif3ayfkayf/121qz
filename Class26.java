/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1275;
import manthe.Class1405;
import manthe.Class1460;
import manthe.Class1494;
import manthe.Class1501;
import manthe.Class1504;
import manthe.Class277;
import manthe.Class938;

public class Class26 {
    private final List<Class1405> field_0 = new ArrayList<Class1405>();

    public Class26() {
        Class277 class277 = Class938.field_6.H();
        this.method_0(class277.b(Class1460.class));
        this.method_0(class277.b(Class1501.class));
        this.method_0(class277.b(Class1494.class));
        this.method_0(class277.b(Class1504.class));
    }

    public List<Class1405> b() {
        return this.field_0;
    }

    private void method_0(Class1405 class1405) {
        if (this.field_0.contains(class1405)) {
            return;
        }
        this.field_0.add(class1405);
        class1405.b(true);
    }

    public void b(Class1405 class1405) {
        if (this.field_0.contains(class1405)) {
            return;
        }
        this.field_0.add(class1405);
        class1405.b(true);
        Class1275.ar();
    }

    public void c(Class1405 class1405) {
        this.field_0.remove(class1405);
        class1405.b(false);
        Class1275.ar();
    }

    public JsonObject a() {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        Iterator<Class1405> iterator = this.field_0.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                jsonObject.add("modules", (JsonElement)jsonArray);
                return jsonObject;
            }
            Class1405 class1405 = iterator.next();
            jsonArray.add((JsonElement)new JsonPrimitive(class1405.H()));
        }
    }

    public void a(JsonObject jsonObject) {
        if (jsonObject.has("modules")) {
            this.field_0.clear();
            JsonArray jsonArray = jsonObject.get("modules").getAsJsonArray();
            for (JsonElement jsonElement : jsonArray) {
                Class1405 class1405 = Class938.field_6.H().a(jsonElement.getAsString());
                this.method_0(class1405);
            }
        }
    }
}

