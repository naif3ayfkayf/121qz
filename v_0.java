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
import manthe.ng;
import manthe.wF;
import manthe.yU;
import manthe.ya_0;
import manthe.yu_0;

/*
 * Renamed from manthe.v
 */
public class v_0 {
    private final Set<ya_0> a = new HashSet<ya_0>();

    public void a(ya_0 ya_02) {
        this.a.add(ya_02);
        ng.o.c(ya_02);
        wF.V.b(ya_02);
    }

    public void b(ya_0 ya_02) {
        this.a.remove(ya_02);
        ng.o.b(ya_02);
        wF.V.a(ya_02);
    }

    public ya_0 a(String string) {
        ya_0 ya_02;
        Iterator<ya_0> iterator = this.a.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(ya_02 = iterator.next()).l().equalsIgnoreCase(string));
        return ya_02;
    }

    public ya_0 b(int n) {
        ya_0 ya_02;
        Iterator<ya_0> iterator = this.a.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while ((ya_02 = iterator.next()).n() != n);
        return ya_02;
    }

    public List<ya_0> a(int n) {
        ArrayList<ya_0> arrayList = new ArrayList<ya_0>();
        Iterator<ya_0> iterator = this.a.iterator();
        while (iterator.hasNext()) {
            ya_0 ya_02 = iterator.next();
            if (ya_02.n() != n) continue;
            arrayList.add(ya_02);
        }
        return arrayList;
    }

    private void a() {
        Iterator<ya_0> iterator = new HashSet<ya_0>(this.a).iterator();
        while (iterator.hasNext()) {
            ya_0 ya_02 = iterator.next();
            this.b(ya_02);
        }
        return;
    }

    public void a(JsonArray jsonArray) {
        this.a();
        int n = 0;
        while (n < jsonArray.size()) {
            JsonObject jsonObject;
            JsonElement jsonElement = jsonArray.get(n);
            if (jsonElement.isJsonObject() && !jsonElement.isJsonNull() && (jsonObject = jsonElement.getAsJsonObject()).get("name") != null && !jsonObject.get("name").isJsonNull()) {
                String string = jsonObject.get("name").getAsString();
                ya_0 ya_02 = string.startsWith("/") ? new yU(string) : (string.equalsIgnoreCase("fishing rod") ? new yu_0(string) : new ya_0(string));
                ya_02.a(jsonObject);
                this.a(ya_02);
            }
            ++n;
        }
        return;
    }

    public JsonArray b() {
        JsonArray jsonArray = new JsonArray();
        Iterator<ya_0> iterator = this.a.iterator();
        while (iterator.hasNext()) {
            ya_0 ya_02 = iterator.next();
            jsonArray.add((JsonElement)ya_02.r());
        }
        return jsonArray;
    }
}

