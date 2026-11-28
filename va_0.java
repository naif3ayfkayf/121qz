/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.awt.Color;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import manthe.A5;
import manthe.DB;
import manthe.DE;
import manthe.ab_0;
import manthe.ds_0;
import manthe.ds_2;
import manthe.e2;
import manthe.eC;
import manthe.ej_0;
import manthe.ex_0;
import manthe.gb_0;
import manthe.nV;
import manthe.ng;
import manthe.qD;
import manthe.vK;
import manthe.wX;
import manthe.zu_0;

/*
 * Renamed from manthe.va
 */
public class va_0 {
    private final Set<ab_0> a = new HashSet<ab_0>();
    public DB d = DB.a(this, "Use Friends", true);
    public DB g = DB.a(this, "Use Alias", true);
    public DB b = DB.a((Object)this, "Spoof alias", false, "This will make the friends name be replaced in chat with their alias and on their regular Nametags as well");
    public DB c = DB.a((Object)this, "Recolor visuals", true, "Re-colors certain render modules to use \"Friends Color\" on friends");
    public DE e = DE.a((Object)this, "Friends Color", new Color(66, 244, 137));
    private static int[] f;

    public va_0() {
        vK vK2 = ((qD)this.b.c()).a().a();
        ((qD)this.b.c()).a().a(new nV(this, vK2));
        this.c.a(new ds_0[]{this.e});
        this.g.a(new ds_0[]{this.b});
    }

    public Set<ab_0> e() {
        return this.a;
    }

    public void b(ab_0 ab_02) {
        ab_0 ab_03 = this.a(ab_02.a());
        if (ab_03 != null) {
            this.a.remove(ab_03);
        }
        this.a.add(ab_02);
        ng.g.a(ab_02);
        this.b();
        zu_0.b(wX.class).ak();
    }

    public void f() {
        gb_0 gb_02 = ds_2.I();
        if (gb_02.e()) {
            return;
        }
        ex_0 ex_02 = gb_02.h();
        if (ex_02.e()) {
            return;
        }
        if (ex_02.a(A5.L)) {
            e2 e22 = new e2(ex_02);
            String string = e22.S();
            ab_0 ab_02 = this.a(string);
            if (ab_02 != null) {
                this.a(ab_02);
            } else {
                this.b(new ab_0(string, string));
            }
        }
    }

    public void a(ab_0 ab_02) {
        this.a.remove(ab_02);
        ng.g.b(ab_02);
        this.b();
    }

    public ab_0 a(String string) {
        ab_0 ab_02;
        Iterator<ab_0> iterator = this.a.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(ab_02 = iterator.next()).a().equalsIgnoreCase(string));
        return ab_02;
    }

    public boolean c(String string) {
        if (!this.d.u().booleanValue()) {
            return false;
        }
        ab_0 ab_02 = this.a(string);
        return ab_02 != null && ab_02.c();
    }

    public boolean a(ej_0 ej_02) {
        return this.c(ej_02.S());
    }

    public ab_0 a(String string, boolean bl) {
        if (!this.d.u().booleanValue() && bl) {
            return null;
        }
        ab_0 ab_02 = this.a(string);
        if (ab_02 != null && !ab_02.c()) {
            return null;
        }
        return ab_02;
    }

    public ab_0 b(String string) {
        return this.a(string, true);
    }

    public void a() {
        this.e().clear();
        ng.g.ah.A().v().clear();
    }

    public void a(JsonArray jsonArray) {
        if (jsonArray.size() == 0) {
            return;
        }
        this.a();
        int n = 0;
        while (n < jsonArray.size()) {
            try {
                JsonElement jsonElement = jsonArray.get(n);
                if (jsonElement.isJsonObject() && !jsonElement.isJsonNull()) {
                    ab_0 ab_02 = new ab_0("", "").a(jsonElement.getAsJsonObject());
                    this.b(ab_02);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++n;
        }
        return;
    }

    public JsonArray c() {
        JsonArray jsonArray = new JsonArray();
        Iterator<ab_0> iterator = this.e().iterator();
        while (iterator.hasNext()) {
            ab_0 ab_02 = iterator.next();
            jsonArray.add((JsonElement)ab_02.d());
        }
        return jsonArray;
    }

    public void b() {
        if (ds_2.t().e()) {
            return;
        }
        Iterator iterator = ds_2.t().j().iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            new eC(e10).aZ();
        }
        return;
    }

    public static void b(int[] nArray) {
        f = nArray;
    }

    public static int[] d() {
        return f;
    }

    static {
        if (va_0.d() != null) {
            va_0.b(new int[4]);
        }
    }
}

