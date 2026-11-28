/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.A3;
import manthe.A7;
import manthe.AI;
import manthe.AQ;
import manthe.Ag;
import manthe.V;
import manthe.ao_0;
import manthe.cy_0;
import manthe.on;
import manthe.pJ;
import manthe.y0;
import manthe.y5;
import manthe.yB;
import manthe.yD;
import manthe.yE;
import manthe.yF;
import manthe.yP;
import manthe.yR;
import manthe.yT;
import manthe.yX;
import manthe.yp_0;
import manthe.yq_0;
import manthe.yv_0;
import manthe.yy_0;
import manthe.z0;
import manthe.z1;
import manthe.z2;
import manthe.z3;
import manthe.z5;
import manthe.z6;
import manthe.z7;
import manthe.z8;
import manthe.z9;
import manthe.zA;
import manthe.zB;
import manthe.zC;
import manthe.zD;
import manthe.zE;
import manthe.zF;
import manthe.zG;
import manthe.zH;
import manthe.zI;
import manthe.zJ;
import manthe.zK;
import manthe.zL;
import manthe.zM;
import manthe.zN;
import manthe.zO;
import manthe.zP;
import manthe.zQ;
import manthe.zR;
import manthe.zT;
import manthe.zU;
import manthe.zV;
import manthe.zX;
import manthe.zY;
import manthe.zZ;
import manthe.z_;
import manthe.za_0;
import manthe.zb_0;
import manthe.zc_0;
import manthe.zd_0;
import manthe.ze_0;
import manthe.zf_0;
import manthe.zh_0;
import manthe.zi_0;
import manthe.zj_0;
import manthe.zk_0;
import manthe.zl_0;
import manthe.zm_0;
import manthe.zn_0;
import manthe.zo_0;
import manthe.zp_0;
import manthe.zr_0;
import manthe.zs_0;
import manthe.zt_0;
import manthe.zu_0;
import manthe.zv_0;
import manthe.zx_0;
import manthe.zy_0;
import manthe.zz_0;

/*
 * Renamed from manthe.cr
 */
public class cr_0 {
    private final Map<Class, y5> a = new HashMap<Class, y5>();
    private final HashSet<y5> b = new HashSet();

    public void g() {
        int n;
        block9: {
            int n6;
            int n10;
            block8: {
                this.b(new zx_0());
                this.b(new zu_0());
                this.b(new z1());
                this.b(new zi_0());
                this.b(new zZ());
                this.b(new yF());
                this.b(new yX());
                this.b(new z0());
                this.b(new zR());
                this.b(new zE());
                this.b(new z2());
                this.b(new Ag());
                this.b(new z7());
                this.b(new z5());
                this.b(new AI());
                this.b(new zO());
                int n11 = y5.o();
                this.b(new zo_0());
                n = n11;
                this.b(new zF());
                this.b(new zy_0());
                this.b(new A7());
                this.b(new zG());
                this.a(new yp_0(), false);
                this.b(new zr_0());
                this.b(new zn_0());
                this.b(new zN());
                this.b(new z6());
                this.a(new zl_0(), false);
                this.b(new zP());
                this.b(new yE());
                this.b(new zD());
                this.b(new zf_0());
                this.b(new zU());
                this.b(new zT());
                this.a(new zA(), false);
                this.b(new z9());
                this.b(new za_0());
                this.b(new zc_0());
                this.b(new zt_0());
                this.b(new z_());
                this.b(new zm_0());
                this.b(new zM());
                n10 = V.c();
                n6 = 13;
                if (n != 0) {
                    if (n10 > n6) {
                        this.b(new yy_0());
                    }
                    n10 = V.c();
                    n6 = 15;
                }
                if (n == 0) break block8;
                if (n10 <= n6) {
                    this.a(new zI(), false);
                    this.b(new zK());
                }
                this.b(new zz_0());
                this.a(new zk_0(), false);
                this.b(new z3());
                this.b(new zV());
                this.b(new zC());
                this.b(new yT());
                this.b(new zQ());
                this.b(new yP());
                this.b(new zd_0());
                this.a(new zb_0(), false);
                this.b(new yv_0());
                this.a(new yD(), false);
                this.b(new zv_0());
                this.b(new yR());
                this.b(new ze_0());
                this.b(new yB());
                this.b(new zh_0());
                this.b(new z8());
                this.b(new yq_0());
                this.b(new A3());
                this.b(new zY());
                this.b(new zH());
                this.b(new zX());
                this.b(new AQ());
                this.b(new zs_0());
                this.b(new zp_0());
                this.b(new zB());
                this.b(new ao_0());
                this.b(new zJ());
                if (n == 0) break block9;
                n10 = V.c();
                n6 = 13;
            }
            if (n10 > n6) {
                this.b(new y0());
            }
            this.b(new zL());
            this.b(new zj_0());
        }
        if (n == 0) {
            cy_0.b(!cy_0.b());
        }
    }

    public void d() {
        Iterator<y5> iterator = this.a.values().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            y52.m();
        }
        return;
    }

    public void a() {
        Iterator<y5> iterator = this.a.values().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            y52.k();
        }
        return;
    }

    private void a(y5 y52, boolean bl) {
        this.a.put(y52.getClass(), y52);
        y52.c(bl);
    }

    private void b(y5 y52) {
        this.a(y52, true);
    }

    public Collection<y5> e() {
        return this.a.values();
    }

    public <T extends y5> T b(Class<T> clazz) {
        return (T)this.a.get(clazz);
    }

    public y5 a(String string) {
        Map.Entry<Class, y5> entry;
        Iterator<Map.Entry<Class, y5>> iterator = this.a.entrySet().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(entry = iterator.next()).getValue().H().equals(string));
        return entry.getValue();
    }

    public boolean a(Class clazz) {
        y5 y52;
        Iterator<y5> iterator = this.e().iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!(y52 = iterator.next()).getClass().equals(clazz));
        return y52.N();
    }

    public void a(JsonArray jsonArray) {
        int n = 0;
        while (n < jsonArray.size()) {
            JsonObject jsonObject;
            JsonElement jsonElement = jsonArray.get(n);
            if (jsonElement.isJsonObject() && !jsonElement.isJsonNull() && (jsonObject = jsonElement.getAsJsonObject()).get("name") != null && !jsonObject.get("name").isJsonNull()) {
                String string = jsonObject.get("name").getAsString();
                for (y5 y52 : this.e()) {
                    try {
                        if (!y52.H().equalsIgnoreCase(string)) continue;
                        y52.a(jsonObject);
                    }
                    catch (Exception exception) {
                        on.a(y52.H());
                        on.a(exception);
                    }
                }
            }
            ++n;
        }
        return;
    }

    public void a(y5 y52) {
        if (y52.N()) {
            this.b.add(y52);
        } else {
            this.b.remove(y52);
        }
        Iterator<y5> iterator = this.f().iterator();
        while (iterator.hasNext()) {
            y5 y53 = iterator.next();
            y53.a(y52);
        }
        return;
    }

    public HashSet<y5> f() {
        return this.b;
    }

    public JsonArray h() {
        JsonArray jsonArray = new JsonArray();
        Iterator<y5> iterator = this.e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            jsonArray.add((JsonElement)y52.R());
        }
        return jsonArray;
    }

    public void c() {
        int n = 0;
        for (y5 y52 : this.e()) {
            if (y52.l() == null || y52.x() || y52 instanceof zu_0 || y52.y() == 0 || !y52.N()) continue;
            ++n;
            y52.z();
        }
        if (n > 0) {
            on.p.r().a("Hidden Disabled", n + " module(s) have been disabled!", pJ.WARNING, 2500L);
        }
    }

    public void a(JsonObject jsonObject) {
        Iterator<y5> iterator = this.e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (jsonObject.has(y52.H())) {
                if (y52.l() == null || y52.l().Y() == null || !y52.l().Y().G()) continue;
                y52.d(jsonObject.get(y52.H()).getAsBoolean());
                continue;
            }
            if (y52 instanceof zu_0 || y52.y() == 0 || !y52.N()) continue;
            y52.z();
        }
        return;
    }

    public List<y5> b(JsonObject jsonObject) {
        ArrayList<y5> arrayList = new ArrayList<y5>();
        Iterator<y5> iterator = this.e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (!jsonObject.has(y52.H()) || y52.l() == null || y52.l().Y() == null || !y52.l().Y().G()) continue;
            arrayList.add(y52);
        }
        return arrayList;
    }

    public JsonObject b() {
        JsonObject jsonObject = new JsonObject();
        Iterator<y5> iterator = this.e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (!y52.N()) continue;
            jsonObject.addProperty(y52.H(), Boolean.valueOf(y52.N()));
        }
        return jsonObject;
    }

    private static CodeAttribute$RuntimeCopyException a(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

