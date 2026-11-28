/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.Class1036;
import manthe.Class1405;
import manthe.Class1408;
import manthe.Class1436;
import manthe.Class1516;
import manthe.Class169;
import manthe.Class938;

public class Class962 {
    private final List<Class<? extends Object>> field_0 = Arrays.asList(Class1405.class, Class1408.class, Class1436.class, Class1036.class);
    private final List<Class<? extends Object>> field_1 = Arrays.asList(Class1516.class);
    private final List<Class169> field_2 = new ArrayList<Class169>();

    public void a(Class169 class169) {
        this.field_2.add(class169);
    }

    public List<Class169> a() {
        return this.field_2;
    }

    public void a(JsonArray jsonArray) {
        int n = 0;
        while (n < jsonArray.size()) {
            JsonObject jsonObject;
            JsonElement jsonElement = jsonArray.get(n);
            if (jsonElement.isJsonObject() && !jsonElement.isJsonNull() && (jsonObject = jsonElement.getAsJsonObject()).get("id") != null && !jsonObject.get("id").isJsonNull()) {
                for (Class169 class169 : this.a()) {
                    if (!this.field_1.contains(class169.i().getClass().getSuperclass()) && !this.field_1.contains(class169.i().getClass()) && this.field_0.contains(class169.i().getClass().getSuperclass()) || this.field_0.contains(class169.i().getClass()) || !class169.e().equalsIgnoreCase(jsonObject.get("id").getAsString())) continue;
                    class169.a(jsonObject);
                }
                for (Class169 class169 : Class938.field_6.T().b()) {
                    if (!class169.e().equalsIgnoreCase(jsonObject.get("id").getAsString()) || Class938.field_6.L()) continue;
                    class169.a(jsonObject);
                }
            }
            ++n;
        }
        return;
    }

    public JsonArray b() {
        JsonArray jsonArray = new JsonArray();
        for (Class169 class169 : this.a()) {
            if (this.field_0.contains(class169.i().getClass()) || !class169.f()) continue;
            jsonArray.add((JsonElement)class169.m());
        }
        Iterator<Class169> iterator = Class938.field_6.T().b().iterator();
        while (iterator.hasNext()) {
            Class169 class169;
            class169 = iterator.next();
            if (!class169.f()) continue;
            jsonArray.add((JsonElement)class169.m());
        }
        return jsonArray;
    }
}

