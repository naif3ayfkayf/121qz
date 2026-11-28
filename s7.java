/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.a;
import java.util.Iterator;
import manthe.ah_0;
import manthe.bD;
import manthe.cc_0;
import manthe.mJ;
import manthe.oW;
import manthe.ok_0;
import manthe.on;
import manthe.p1;
import manthe.qc;
import manthe.r9;
import manthe.sI;
import manthe.vK;
import manthe.vY;
import manthe.y5;
import manthe.zu_0;

public class s7
extends sI {
    private final y5 W;
    private final ok_0 V;
    private boolean X;
    private String Y;

    public s7(y5 y52) {
        super(y52.H(), null);
        this.W = y52;
        this.Y = y52.H();
        this.b(this.W.M());
        this.V = new oW(this, y52, this.W());
        vK vK2 = this.W().a();
        this.W().a(new bD(this, y52, vK2));
        zu_0 zu_02 = on.p.H().b(zu_0.class);
        this.a(new cc_0(this, y52, zu_02));
        Iterator<p1> iterator = this.W.K().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.Y().a(new qc(this, y52));
                this.H.a(new vY(this, y52));
                this.H.a(new ah_0(this, y52));
                this.l(true);
                return;
            }
            p1 p12 = iterator.next();
            this.d(p12);
        }
    }

    private void a(String string, long l) {
        new mJ(this, string, l).start();
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
    }

    public void ae() {
        super.F();
    }

    @Override
    public void F() {
        if (this.W.n() && !a.ib() || this.W.p()) {
            return;
        }
        this.ae();
        if (this.W.p()) {
            return;
        }
        this.W.d(this.G());
    }

    @Override
    public boolean G() {
        return super.G();
    }

    @Override
    public void g(boolean bl) {
        this.W.d(bl);
    }

    public y5 ad() {
        return this.W;
    }

    public ok_0 ac() {
        return this.V;
    }

    public void a(String string) {
        this.Y = string;
        this.W().z().a(string);
    }

    public void p(boolean bl) {
        this.H.a(bl);
    }

    static String e(s7 s72) {
        return s72.Y;
    }

    static void a(s7 s72, String string, long l) {
        s72.a(string, l);
    }

    static ok_0 c(s7 s72) {
        return s72.V;
    }

    static boolean b(s7 s72) {
        return s72.X;
    }

    static boolean a(s7 s72, boolean bl) {
        s72.X = bl;
        return s72.X;
    }

    static boolean a(s7 s72) {
        return super.Z();
    }

    static boolean d(s7 s72) {
        return super.Z();
    }

    static r9 f(s7 s72) {
        return super.Y();
    }

    static y5 g(s7 s72) {
        return s72.W;
    }
}

