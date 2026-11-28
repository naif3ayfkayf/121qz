/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import manthe.ds_0;
import manthe.on;

/*
 * Renamed from manthe.c8
 */
public class c8_0 {
    private final List<ds_0> a = new ArrayList<ds_0>();

    public void a(ds_0 ds_02) {
        this.a.add(ds_02);
    }

    public JsonArray a() {
        JsonArray jsonArray = new JsonArray();
        JsonObject jsonObject = this.a.iterator();
        while (true) {
            if (!jsonObject.hasNext()) {
                jsonObject = new JsonObject();
                jsonObject.add("enemies", (JsonElement)on.p.b().b());
                jsonArray.add((JsonElement)jsonObject);
                return jsonArray;
            }
            ds_0 ds_02 = jsonObject.next();
            jsonArray.add((JsonElement)ds_02.m());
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
                    for (ds_0 ds_02 : this.a) {
                        if (!ds_02.e().equalsIgnoreCase(jsonObject.get("id").getAsString())) continue;
                        ds_02.a(jsonObject);
                    }
                }
                if (jsonObject.get("enemies") != null && !jsonObject.get("enemies").isJsonNull()) {
                    JsonArray jsonArray2 = jsonObject.get("enemies").getAsJsonArray();
                    on.p.b().a(jsonArray2);
                }
            }
            ++n;
        }
        return;
    }

    public List<ds_0> b() {
        return this.a;
    }
}

