/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import manthe.ng;
import manthe.on;
import manthe.qw;
import manthe.zE;

public class bu {
    private final Set<qw> a = new HashSet<qw>();

    public void a(qw qw2) {
        this.a.add(qw2);
        zE zE2 = on.p.H().b(zE.class);
        zE2.a(qw2);
    }

    public void b(qw qw2) {
        if (qw2 != null) {
            zE zE2 = on.p.H().b(zE.class);
            this.a.remove(qw2);
            zE2.b(qw2);
            if (qw2.j() != null) {
                ng.e.a(qw2.j());
            }
        }
    }

    public void b() {
        Iterator<qw> iterator = new HashSet<qw>(this.a).iterator();
        while (iterator.hasNext()) {
            qw qw2 = iterator.next();
            this.b(qw2);
        }
        return;
    }

    public boolean a(int n) {
        qw qw2;
        Iterator<qw> iterator = this.a.iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while ((qw2 = iterator.next()).g() != n);
        return true;
    }

    public JsonArray a() {
        JsonArray jsonArray = new JsonArray();
        Iterator<qw> iterator = this.a.iterator();
        while (iterator.hasNext()) {
            qw qw2 = iterator.next();
            jsonArray.add((JsonElement)qw2.d());
        }
        return jsonArray;
    }

    public void a(JsonArray jsonArray) {
        this.b();
        int n = 0;
        while (n < jsonArray.size()) {
            JsonElement jsonElement = jsonArray.get(n);
            if (jsonElement.isJsonObject() && !jsonElement.isJsonNull()) {
                qw qw2 = new qw(jsonElement.getAsJsonObject());
                this.a(qw2);
            }
            ++n;
        }
        return;
    }

    public Set<qw> c() {
        return this.a;
    }
}

