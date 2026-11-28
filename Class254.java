/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import manthe.Class169;
import manthe.Class938;

public class Class254 {
    private final List<Class169> field_0 = new ArrayList<Class169>();

    public void a(Class169 class169) {
        this.field_0.add(class169);
    }

    public JsonArray a() {
        JsonArray jsonArray = new JsonArray();
        JsonObject jsonObject = this.field_0.iterator();
        while (true) {
            if (!jsonObject.hasNext()) {
                jsonObject = new JsonObject();
                jsonObject.add("enemies", (JsonElement)Class938.field_6.b().b());
                jsonArray.add((JsonElement)jsonObject);
                return jsonArray;
            }
            Class169 class169 = jsonObject.next();
            jsonArray.add((JsonElement)class169.m());
        }
    }

    public void a(JsonArray jsonArray) {
        if (jsonArray.size() == 0) {
            return;
        }
        int n = 0;
        while (n < jsonArray.size()) {
            JsonElement jsonElement = jsonArray.get(n);
            if (jsonElement.isJsonObject() && !jsonElement.isJsonNull()) {
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                if (jsonObject.get("id") != null && !jsonObject.get("id").isJsonNull()) {
                    for (Class169 class169 : this.field_0) {
                        if (!class169.e().equalsIgnoreCase(jsonObject.get("id").getAsString())) continue;
                        class169.a(jsonObject);
                    }
                }
                if (jsonObject.get("enemies") != null && !jsonObject.get("enemies").isJsonNull()) {
                    JsonArray jsonArray2 = jsonObject.get("enemies").getAsJsonArray();
                    Class938.field_6.b().a(jsonArray2);
                }
            }
            ++n;
        }
        return;
    }

    public List<Class169> b() {
        return this.field_0;
    }
}

