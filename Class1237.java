/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import manthe.Class1290;
import manthe.Class1430;
import manthe.Class1436;
import manthe.Class1453;
import manthe.Class895;

public class Class1237 {
    private final Set<Class1436> field_0 = new HashSet<Class1436>();

    public void a(Class1436 class1436) {
        this.field_0.add(class1436);
        Class895.field_4.c(class1436);
        Class1290.field_0.b(class1436);
    }

    public void b(Class1436 class1436) {
        this.field_0.remove(class1436);
        Class895.field_4.b(class1436);
        Class1290.field_0.a(class1436);
    }

    public Class1436 a(String string) {
        Class1436 class1436;
        Iterator<Class1436> iterator = this.field_0.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class1436 = iterator.next()).l().equalsIgnoreCase(string));
        return class1436;
    }

    public Class1436 b(int n) {
        Class1436 class1436;
        Iterator<Class1436> iterator = this.field_0.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while ((class1436 = iterator.next()).n() != n);
        return class1436;
    }

    public List<Class1436> a(int n) {
        ArrayList<Class1436> arrayList = new ArrayList<Class1436>();
        Iterator<Class1436> iterator = this.field_0.iterator();
        while (iterator.hasNext()) {
            Class1436 class1436 = iterator.next();
            if (class1436.n() != n) continue;
            arrayList.add(class1436);
        }
        return arrayList;
    }

    private void method_0() {
        Iterator<Class1436> iterator = new HashSet<Class1436>(this.field_0).iterator();
        while (iterator.hasNext()) {
            Class1436 class1436 = iterator.next();
            this.b(class1436);
        }
        return;
    }

    public void a(JsonArray jsonArray) {
        this.method_0();
        int n = 0;
        while (n < jsonArray.size()) {
            JsonObject jsonObject;
            JsonElement jsonElement = jsonArray.get(n);
            if (jsonElement.isJsonObject() && !jsonElement.isJsonNull() && (jsonObject = jsonElement.getAsJsonObject()).get("name") != null && !jsonObject.get("name").isJsonNull()) {
                String string = jsonObject.get("name").getAsString();
                Class1436 class1436 = string.startsWith("/") ? new Class1430(string) : (string.equalsIgnoreCase("fishing rod") ? new Class1453(string) : new Class1436(string));
                class1436.a(jsonObject);
                this.a(class1436);
            }
            ++n;
        }
        return;
    }

    public JsonArray b() {
        JsonArray jsonArray = new JsonArray();
        Iterator<Class1436> iterator = this.field_0.iterator();
        while (iterator.hasNext()) {
            Class1436 class1436 = iterator.next();
            jsonArray.add((JsonElement)class1436.r());
        }
        return jsonArray;
    }
}

