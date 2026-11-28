/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.A5;
import manthe.DB;
import manthe.DF;
import manthe.DX;
import manthe.ds_0;
import manthe.ds_2;
import manthe.dy_0;
import manthe.eJ;
import manthe.eP;
import manthe.ei_0;
import manthe.fG;
import manthe.fh_0;
import manthe.fk_0;
import manthe.kf_0;
import manthe.pb_0;
import manthe.u_;
import manthe.y8;

public class yE
extends y8 {
    private final CopyOnWriteArrayList<u_> z = new CopyOnWriteArrayList();
    private final pb_0 v = new pb_0("All");
    private final pb_0 B = new pb_0("One of each");
    private final pb_0 x = new pb_0("First");
    private final DX w = DX.a((Object)this, "Mode", "All - Throws all debuffs on hotbar\nOne of each - Throws one of each debuff\nFirst - Throws only first debuff on hotbar", this.B, this.v, this.B, this.x);
    private final DB[] u = new DB[]{DB.a(this, "Harming", true), DB.a(this, "Weakness", true), DB.a(this, "Poison", true), DB.a(this, "Slowness", true)};
    private final dy_0 y = dy_0.a(this, "Delay", "#.#", "", 0.0, 70.0, 120.0, 200.0);
    private final DB A = DB.a(this, "Scroll", false);
    private final DF D = DF.a(this, "Scroll delay", "#", "ms", 0.0, 100.0, 200.0);
    private boolean C;

    public yE() {
        super("ThrowDebuff");
        this.a(this.w);
        DB[] dBArray = this.u;
        int n = dBArray.length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                this.a(this.y);
                this.A.a(new ds_0[]{this.D});
                this.a(this.A);
                this.a(this.D);
                return;
            }
            DB dB = dBArray[n6];
            this.a(dB);
            ++n6;
        }
    }

    private void e(int n) {
        if (!this.A.u().booleanValue()) {
            ds_2.k().aU().a(n);
            return;
        }
        int n6 = ds_2.k().aU().i();
        while (true) {
            ds_2.k().aU().a(n6);
            try {
                Thread.sleep(this.D.a().longValue());
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
            if (n > n6) {
                ++n6;
                continue;
            }
            if (n >= n6) {
                return;
            }
            --n6;
        }
    }

    private boolean S() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i = 0; i < 9; ++i) {
            arrayList.add(i);
        }
        Object[] objectArray = ds_2.k().aU().h();
        ArrayList<DB> arrayList2 = new ArrayList<DB>();
        block1: for (Integer n : arrayList) {
            fk_0 fk_02;
            fG fG2 = new fG(objectArray[n]);
            if (fG2.e() || (fk_02 = fG2.k()).e() || !A5.dx.isInstance(fk_02.a())) continue;
            fh_0 fh_02 = new fh_0(fk_02.a());
            for (DB dB : this.u) {
                if (this.w.v().equals(this.B) && arrayList2.contains(dB)) continue;
                String string = fh_02.a(fG2).toLowerCase();
                String string2 = dB.H().toLowerCase();
                if (!dB.u().booleanValue() || !string.contains(string2)) continue;
                this.z.add(new u_(n, fG2));
                arrayList2.add(dB);
                if (!this.w.v().equals(this.x)) continue block1;
                break block1;
            }
        }
        return !this.z.isEmpty();
    }

    @Override
    public void q() {
        eJ eJ2 = ds_2.k();
        eP eP2 = eJ2.aU();
        int n = eP2.i();
        Iterator<u_> iterator = this.z.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.e(n);
                this.C = false;
                return;
            }
            u_ u_2 = iterator.next();
            try {
                this.e(u_2.a());
                int n6 = ds_2.s().s().i();
                ei_0.a(n6, true);
                ei_0.a(n6);
                Thread.sleep(51L);
                ei_0.a(n6, false);
                Thread.sleep((long)this.y.t());
            }
            catch (Exception exception) {
            }
        }
    }

    @Override
    public void a(kf_0 kf_02) {
        if (!this.C && this.N()) {
            this.d(false);
        }
    }

    @Override
    public void s() {
        if (this.S()) {
            this.C = true;
            this.a(0L, false);
        } else {
            this.d(false);
        }
    }

    @Override
    public void J() {
        this.z.clear();
    }
}

