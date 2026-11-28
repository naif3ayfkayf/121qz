/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import manthe.Class1020;
import manthe.Class1473;
import manthe.Class895;
import manthe.Class938;

public class Class245 {
    private final Set<Class1020> field_0 = new HashSet<Class1020>();

    public void a(Class1020 class1020) {
        this.field_0.add(class1020);
        Class1473 class1473 = Class938.field_6.H().b(Class1473.class);
        class1473.a(class1020);
    }

    public void b(Class1020 class1020) {
        if (class1020 != null) {
            Class1473 class1473 = Class938.field_6.H().b(Class1473.class);
            this.field_0.remove(class1020);
            class1473.b(class1020);
            if (class1020.j() != null) {
                Class895.field_5.a(class1020.j());
            }
        }
    }

    public void b() {
        Iterator<Class1020> iterator = new HashSet<Class1020>(this.field_0).iterator();
        while (iterator.hasNext()) {
            Class1020 class1020 = iterator.next();
            this.b(class1020);
        }
        return;
    }

    public boolean a(int n) {
        Class1020 class1020;
        Iterator<Class1020> iterator = this.field_0.iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while ((class1020 = iterator.next()).g() != n);
        return true;
    }

    public JsonArray a() {
        JsonArray jsonArray = new JsonArray();
        Iterator<Class1020> iterator = this.field_0.iterator();
        while (iterator.hasNext()) {
            Class1020 class1020 = iterator.next();
            jsonArray.add((JsonElement)class1020.d());
        }
        return jsonArray;
    }

    public void a(JsonArray jsonArray) {
        this.b();
        int n = 0;
        while (n < jsonArray.size()) {
            JsonElement jsonElement = jsonArray.get(n);
            if (jsonElement.isJsonObject() && !jsonElement.isJsonNull()) {
                Class1020 class1020 = new Class1020(jsonElement.getAsJsonObject());
                this.a(class1020);
            }
            ++n;
        }
        return;
    }

    public Set<Class1020> c() {
        return this.field_0;
    }
}

