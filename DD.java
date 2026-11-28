/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.D7;
import manthe.DP;
import manthe.fG;
import manthe.mD;
import manthe.p1;
import manthe.pd;
import manthe.r0;
import manthe.r6;
import manthe.rf_0;
import manthe.rh_0;
import manthe.ro_0;

public class DD
extends DP<mD> {
    public final static Color m = new Color(0, 170, 0);
    public final static Color r = new Color(170, 170, 170);
    public final static Color n = new Color(170, 0, 0);
    private final Color q;
    private final int p;
    protected r6 s;
    private List<mD> o = new ArrayList<mD>();

    private DD(Object object, String string, Color color, int n, rh_0 rh_02) {
        super(object, string, rh_02);
        this.q = color;
        this.p = n;
    }

    public static DD a(Object object, String string, String string2, Color color, List<mD> list) {
        return DD.a(object, string, string2, color, -1, list);
    }

    public static DD a(Object object, String string, String string2, Color color, mD ... mDArray) {
        return DD.a(object, string, string2, color, -1, Arrays.asList(mDArray));
    }

    public static DD a(Object object, String string, String string2, Color color, int n, List<mD> list) {
        rh_0 rh_02 = new rh_0(string2);
        rh_02.b(10.0);
        DD dD = new DD(object, string, color, n, rh_02);
        dD.a(list);
        rh_02.a(dD);
        DD.a(rh_02, dD, n != -1);
        dD.o.addAll(list);
        return dD;
    }

    private static void a(rh_0 rh_02, DD dD, boolean bl) {
        r0 r02 = new r0(dD, "Common item names: hand, swords, shovels, axes, pickaxes, blocks, slot[1-9]", "<item name / id>", dD.t(), bl);
        rh_02.a(r02);
    }

    public Color r() {
        return this.q;
    }

    public List<mD> s() {
        return this.o;
    }

    @Override
    public void a(List<mD> list) {
        this.o = list;
    }

    @Override
    public void a(String string) {
    }

    public mD b(String string, int n) {
        return this.b(new mD(string, n));
    }

    public mD b(mD mD2) {
        this.s().add(mD2);
        if (this.p == -1) {
            mD2.b(-1);
        }
        rf_0 rf_02 = new rf_0(false);
        rf_02.c(95.0);
        rf_02.a(new D7(1.0, 1.0, 2, 2, new pd(0, 5, 0, 0)));
        new ro_0(rf_02, mD2, this);
        this.s.d(rf_02);
        return mD2;
    }

    @Override
    public void a(r6 r62) {
        this.s = r62;
    }

    @Override
    public void a(mD mD2) {
        try {
            this.s().remove(mD2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        p1 p12 = null;
        Iterator<p1> iterator = this.s.A().v().iterator();
        block2: while (true) {
            ro_0 ro_02;
            p1 p13;
            p1 p14;
            if (iterator.hasNext()) {
                p14 = iterator.next();
                if (!(p14 instanceof rf_0)) continue;
            } else {
                if (p12 != null) {
                    this.s.A().a(p12);
                }
                return;
            }
            rf_0 rf_02 = (rf_0)p14;
            Iterator<p1> iterator2 = rf_02.v().iterator();
            do {
                if (!iterator2.hasNext()) continue block2;
            } while (!((p13 = iterator2.next()) instanceof ro_0) || !(ro_02 = (ro_0)p13).H().equals(mD2) && !ro_02.H().d().equalsIgnoreCase(mD2.d()));
            p12 = p14;
        }
    }

    @Override
    public boolean a(JsonObject jsonObject) {
        if (!jsonObject.get("id").getAsString().equalsIgnoreCase(this.e())) {
            return super.a(jsonObject);
        }
        if (jsonObject.get("value").isJsonArray()) {
            JsonArray jsonArray = jsonObject.get("value").getAsJsonArray();
            ArrayList<mD> arrayList = new ArrayList<mD>(this.s());
            for (mD mD2 : arrayList) {
                this.a(mD2);
            }
            for (mD mD2 : jsonArray) {
                try {
                    mD mD3 = new mD("", -1);
                    mD3.a(mD2.getAsJsonObject());
                    this.b(mD3);
                }
                catch (Exception exception) {}
            }
        }
        return true;
    }

    @Override
    public JsonObject m() {
        JsonObject jsonObject = super.m();
        JsonArray jsonArray = new JsonArray();
        Iterator<mD> iterator = this.s().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                jsonObject.add("value", (JsonElement)jsonArray);
                return jsonObject;
            }
            mD mD2 = iterator.next();
            jsonArray.add((JsonElement)mD2.g());
        }
    }

    public boolean a(fG fG2, boolean bl) {
        mD mD2;
        if (bl && this.o.isEmpty()) {
            return false;
        }
        Iterator<mD> iterator = this.s().iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!(mD2 = iterator.next()).a(fG2));
        return true;
    }

    public boolean a(fG fG2) {
        return this.a(fG2, false);
    }

    public boolean c(String string) {
        boolean bl = true;
        Iterator<mD> iterator = this.o.iterator();
        while (iterator.hasNext()) {
            mD mD2 = iterator.next();
            if (!mD2.c()) continue;
            if (mD2.d().toLowerCase().equals(string.toLowerCase())) {
                return true;
            }
            bl = false;
        }
        return bl;
    }

    public mD d(String string) {
        mD mD2;
        Iterator<mD> iterator = this.o.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(mD2 = iterator.next()).d().toLowerCase().equals(string.toLowerCase()));
        return mD2;
    }

    public int t() {
        return this.p;
    }

    @Override
    public Object a(String string, int n) {
        return this.b(string, n);
    }

    @Override
    public void b(Object object) {
        this.a((List)object);
    }

    @Override
    public Object n() {
        return this.s();
    }
}

