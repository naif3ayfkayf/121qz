/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.A5;
import manthe.DB;
import manthe.DY;
import manthe.V;
import manthe.ds_2;
import manthe.ej_0;
import manthe.ex_0;
import manthe.on;
import manthe.pf_0;

/*
 * Renamed from manthe.aj
 */
public class aj_2 {
    private DY g;
    private DB i;
    private DB c;
    private DB d;
    private DB f;
    private DB e;
    private DB j;
    private DB h;
    private static boolean b;

    public aj_2(DY dY, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7) {
        this.g = dY;
        this.i = DB.a((Object)dY, "Players" + dY.e(), "Players", bl);
        this.c = DB.a((Object)dY, "Mobs" + dY.e(), "Mobs", bl2);
        this.d = DB.a((Object)dY, "Peaceful" + dY.e(), "Peaceful", bl3);
        this.f = DB.a((Object)dY, "Neutral" + dY.e(), "Neutral", bl4);
        this.e = DB.a((Object)dY, "Ignore Naked" + dY.e(), "Ignore naked", bl5);
        this.j = DB.a((Object)dY, "Ignore invisible" + dY.e(), "Ignore invisible", bl6);
        this.h = DB.a((Object)dY, "Ignore behind walls" + dY.e(), "Ignore behind walls", bl7);
    }

    public DB a() {
        return this.h;
    }

    public DB d() {
        return this.j;
    }

    public DB g() {
        return this.e;
    }

    public DB i() {
        return this.c;
    }

    public DB h() {
        return this.f;
    }

    public DB b() {
        return this.d;
    }

    public DB e() {
        return this.i;
    }

    public boolean a(ex_0 ex_02) {
        if (ex_02.e()) {
            return false;
        }
        if (ex_02.a(A5.dj)) {
            return false;
        }
        if (ex_02.equals(ds_2.k())) {
            return false;
        }
        if (!ex_02.a(A5.cF)) {
            return false;
        }
        if (V.c() > 13 && ex_02.a(A5.a8)) {
            return false;
        }
        ej_0 ej_02 = new ej_0(ex_02.a());
        if (ej_02.aD() <= 0.0f) {
            return false;
        }
        if (this.j.u().booleanValue() && pf_0.b(ej_02)) {
            return false;
        }
        if (this.h.u().booleanValue() && !ds_2.k().c(ex_02)) {
            return false;
        }
        if (on.p.N().a(ej_02)) {
            return false;
        }
        String string = ex_02.a().getClass().getName();
        boolean bl = ex_02.a(A5.L);
        boolean bl2 = ex_02.a(A5.P) || ex_02.a(A5.dK) || ex_02.a(A5.dI) || ex_02.a(A5.aV);
        boolean bl3 = ex_02.a(A5.ah) || string.contains(".passive.");
        boolean bl4 = ex_02.a(A5.cs);
        if (bl) {
            if (!this.i.u().booleanValue()) {
                return false;
            }
            if (on.p.b().a(ex_02.S())) {
                return true;
            }
        }
        if (bl2 && !this.c.u().booleanValue()) {
            return false;
        }
        if (bl3 && !this.d.u().booleanValue()) {
            return false;
        }
        if (bl4 && !this.f.u().booleanValue()) {
            return false;
        }
        if (this.e.u().booleanValue() && pf_0.a(ej_02)) {
            return false;
        }
        if (on.p.t().a(ej_02)) {
            return false;
        }
        return !on.p.t().b(ej_02);
    }

    public void a(String string) {
        DB[] dBArray = new DB[]{this.i, this.c, this.d, this.f, this.e, this.j, this.h};
        for (int i = 0; i < string.toCharArray().length; ++i) {
            if (dBArray.length <= i) {
                on.a("something went horribly wrong when deserializing target value");
                break;
            }
            dBArray[i].a((Boolean)(string.charAt(i) == '1' ? 1 : 0));
        }
    }

    public String toString() {
        boolean[] blArray = new boolean[]{this.i.u(), this.c.u(), this.d.u(), this.f.u(), this.e.u(), this.j.u(), this.h.u()};
        StringBuilder stringBuilder = new StringBuilder();
        boolean[] blArray2 = blArray;
        int n = blArray2.length;
        int n6 = 0;
        while (n6 < n) {
            boolean bl = blArray2[n6];
            stringBuilder.append(bl ? "1" : "0");
            ++n6;
        }
        return stringBuilder.toString();
    }

    public static void b(boolean bl) {
        b = bl;
    }

    public static boolean f() {
        return b;
    }

    public static boolean c() {
        boolean bl = aj_2.f();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException a(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!aj_2.f()) {
            aj_2.b(true);
        }
    }
}

