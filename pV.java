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
import manthe.ds_0;
import manthe.on;
import manthe.rC;
import manthe.y5;
import manthe.y8;
import manthe.ya_0;
import manthe.zu_0;

public class pV {
    private final List<Class<? extends Object>> c = Arrays.asList(y5.class, y8.class, ya_0.class, rC.class);
    private final List<Class<? extends Object>> a = Arrays.asList(zu_0.class);
    private final List<ds_0> b = new ArrayList<ds_0>();

    public void a(ds_0 ds_02) {
        this.b.add(ds_02);
    }

    public List<ds_0> a() {
        return this.b;
    }

    public void a(JsonArray jsonArray) {
        int n = 0;
        while (n < jsonArray.size()) {
            JsonObject jsonObject;
            JsonElement jsonElement = jsonArray.get(n);
            if (jsonElement.isJsonObject() && !jsonElement.isJsonNull() && (jsonObject = jsonElement.getAsJsonObject()).get("id") != null && !jsonObject.get("id").isJsonNull()) {
                for (ds_0 ds_02 : this.a()) {
                    if (!this.a.contains(ds_02.i().getClass().getSuperclass()) && !this.a.contains(ds_02.i().getClass()) && this.c.contains(ds_02.i().getClass().getSuperclass()) || this.c.contains(ds_02.i().getClass()) || !ds_02.e().equalsIgnoreCase(jsonObject.get("id").getAsString())) continue;
                    ds_02.a(jsonObject);
                }
                for (ds_0 ds_02 : on.p.T().b()) {
                    if (!ds_02.e().equalsIgnoreCase(jsonObject.get("id").getAsString()) || on.p.L()) continue;
                    ds_02.a(jsonObject);
                }
            }
            ++n;
        }
        return;
    }

    public JsonArray b() {
        JsonArray jsonArray = new JsonArray();
        for (ds_0 ds_02 : this.a()) {
            if (this.c.contains(ds_02.i().getClass()) || !ds_02.f()) continue;
            jsonArray.add((JsonElement)ds_02.m());
        }
        Iterator<ds_0> iterator = on.p.T().b().iterator();
        while (iterator.hasNext()) {
            ds_0 ds_02;
            ds_02 = iterator.next();
            if (!ds_02.f()) continue;
            jsonArray.add((JsonElement)ds_02.m());
        }
        return jsonArray;
    }
}

