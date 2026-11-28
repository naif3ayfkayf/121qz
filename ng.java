/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.BI;
import manthe.CQ;
import manthe.nm_0;
import manthe.on;
import manthe.r1;
import manthe.r2;
import manthe.r5;
import manthe.r8;
import manthe.rA;
import manthe.rB;
import manthe.rC;
import manthe.rE;
import manthe.rJ;
import manthe.rL;
import manthe.rR;
import manthe.rU;
import manthe.rX;
import manthe.ra_0;
import manthe.rc_0;
import manthe.rd_0;
import manthe.rj_0;
import manthe.rm_0;
import manthe.rq_0;
import manthe.rr_0;
import manthe.rs_0;
import manthe.rx_0;
import manthe.we_0;
import manthe.y1;
import manthe.y5;
import manthe.zu_0;

public class ng {
    public static rc_0 m;
    public static rq_0 g;
    public static r5 n;
    public static rd_0 k;
    public static rx_0 o;
    public static rC e;
    public static rm_0 d;
    public static rX p;
    public static rB r;
    public static rR h;
    public static rE a;
    public static ra_0 l;
    public static rL b;
    public static r2 f;
    public static rs_0 i;
    public static r8 j;
    public static rJ s;
    private final List<r1> c = new CopyOnWriteArrayList<r1>();
    private final List<r1> q = new CopyOnWriteArrayList<r1>();

    public static void b() {
        m = null;
        g = null;
        n = null;
        k = null;
        o = null;
        e = null;
        d = null;
        p = null;
        r = null;
        h = null;
        a = null;
        l = null;
        b = null;
        f = null;
        i = null;
        j = null;
        s = null;
    }

    public void c() {
        List<CQ> list = CQ.b();
        this.c.clear();
        this.d().clear();
        for (CQ bI : list) {
            if (bI.equals(CQ.b) || bI.equals(CQ.g)) continue;
            rA rA2 = new rA(bI);
            ArrayList<y5> arrayList = new ArrayList<y5>(on.p.H().e());
            Collections.sort(arrayList, new nm_0());
            for (y5 y52 : arrayList) {
                if (y52.Q() != bI) continue;
                rA2.a(y52);
            }
            rA2.al();
            if (rA2.aj().v().size() <= 0) continue;
            this.c.add(rA2);
        }
        f = new r2();
        this.c.add(f);
        g = new rq_0();
        this.c.add(g);
        e = new rC();
        this.c.add(e);
        k = new rd_0();
        this.c.add(k);
        o = new rx_0();
        this.c.add(o);
        this.c.add(new rj_0());
        this.c.add(new rU());
        this.c.add(new rr_0());
        m = new rc_0();
        this.c.add(m);
        b = new rL();
        this.c.add(b);
        l = new ra_0();
        this.c.add(l);
        Iterator<BI> iterator = this.c.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                m.al();
                a = new rE();
                this.c.add(a);
                s = new rJ();
                this.c.add(s);
                p.a(new y1(this));
                h = new rR();
                this.a();
                this.d().addAll(this.c);
                zu_0.V();
                zu_0.T.U();
                return;
            }
            r1 r12 = (r1)iterator.next();
            if (!r12.ag()) continue;
            m.e(r12.ac());
        }
    }

    public void a() {
        int n = 0;
        List<r1> list = this.c;
        Iterator<r1> iterator = list.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                zu_0.a(null);
                return;
            }
            r1 r12 = iterator.next();
            if (r12.ad()) continue;
            if (!r12.equals(m)) {
                r12.a(false);
                r12.f(true);
                r12.a(90.0);
                r12.d(n += 22);
            } else {
                r12.a(true);
                r12.f(false);
                r12.a(5.0);
                r12.d(22.0);
            }
            if (r12.ac() == null || !r12.ac().G()) continue;
            r12.ac().F();
        }
    }

    public r1 a(String string) {
        r1 r12;
        Iterator<r1> iterator = this.d().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(r12 = iterator.next()).X().E().equalsIgnoreCase(string));
        return r12;
    }

    public List<r1> d() {
        return this.q;
    }

    public void a(JsonArray jsonArray) {
        if (jsonArray.size() == 0) {
            return;
        }
        jsonArray = jsonArray.get(0).getAsJsonArray();
        int n = 0;
        while (n < jsonArray.size()) {
            try {
                JsonObject jsonObject;
                JsonElement jsonElement = jsonArray.get(n);
                if (jsonElement.isJsonObject() && !jsonElement.isJsonNull() && (jsonObject = jsonElement.getAsJsonObject()).get("title") != null && !jsonObject.get("title").isJsonNull()) {
                    for (we_0 we_02 : zu_0.T()) {
                        if (!we_02.ad().equals(jsonObject.get("title").getAsString())) continue;
                        we_02.a(jsonObject);
                    }
                    r1 r12 = this.a(jsonObject.get("title").getAsString());
                    if (r12 != null) {
                        r12.a(jsonObject);
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++n;
        }
        return;
    }

    public JsonArray e() {
        JsonArray jsonArray = new JsonArray();
        if (zu_0.T.ab()) {
            for (we_0 we_02 : zu_0.T()) {
                jsonArray.add((JsonElement)we_02.l());
            }
        } else {
            for (r1 r12 : this.d()) {
                jsonArray.add((JsonElement)r12.ak());
            }
        }
        return jsonArray;
    }

    static {
        d = new rm_0();
        p = new rX();
        r = new rB();
        i = new rs_0();
        j = new r8();
    }
}

