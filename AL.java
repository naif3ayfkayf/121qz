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
import manthe.cr_0;
import manthe.on;
import manthe.w0;
import manthe.y5;
import manthe.z1;
import manthe.zZ;
import manthe.zf_0;
import manthe.zi_0;

public class AL {
    private final List<y5> a = new ArrayList<y5>();

    public AL() {
        cr_0 cr_02 = on.p.H();
        this.a(cr_02.b(z1.class));
        this.a(cr_02.b(zf_0.class));
        this.a(cr_02.b(zZ.class));
        this.a(cr_02.b(zi_0.class));
    }

    public List<y5> b() {
        return this.a;
    }

    private void a(y5 y52) {
        if (this.a.contains(y52)) {
            return;
        }
        this.a.add(y52);
        y52.b(true);
    }

    public void b(y5 y52) {
        if (this.a.contains(y52)) {
            return;
        }
        this.a.add(y52);
        y52.b(true);
        w0.ar();
    }

    public void c(y5 y52) {
        this.a.remove(y52);
        y52.b(false);
        w0.ar();
    }

    public JsonObject a() {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        Iterator<y5> iterator = this.a.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                jsonObject.add("modules", (JsonElement)jsonArray);
                return jsonObject;
            }
            y5 y52 = iterator.next();
            jsonArray.add((JsonElement)new JsonPrimitive(y52.H()));
        }
    }

    public void a(JsonObject jsonObject) {
        if (jsonObject.has("modules")) {
            this.a.clear();
            JsonArray jsonArray = jsonObject.get("modules").getAsJsonArray();
            for (JsonElement jsonElement : jsonArray) {
                y5 y52 = on.p.H().a(jsonElement.getAsString());
                this.a(y52);
            }
        }
    }
}

