/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.AS;
import manthe.Ah;
import manthe.D7;
import manthe.L;
import manthe.c7;
import manthe.o;
import manthe.on;
import manthe.p1;
import manthe.pI;
import manthe.pd;
import manthe.q_;
import manthe.q_0;
import manthe.qp;
import manthe.r1;
import manthe.rL;
import manthe.rf_0;
import manthe.rg_0;
import manthe.sW;
import manthe.zu_0;

public class r2
extends r1 {
    private final c7 af;
    private boolean ah;
    private long ae = 0L;
    private Color ag;

    public r2() {
        super("Settings", false);
        this.aj().a(new D7(0.0, 1.0, 5000, 1, new pd(0, 0, 0, 0)));
        this.af = new rf_0(false);
        this.af.a(new D7(0.0, 1.0, 5000, 1, new pd(0, 2, 0, 2)));
        this.c(84.0);
        this.b(20.0);
        ((sW)on.p.t().r.c()).c(this.q());
        this.af.c(this.q() - 5.0);
        Object object = on.p.t().e();
        int n = ((p1[])object).length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                object = on.p.t().s;
                ((rg_0)object).b(15.0);
                ((rg_0)object).c(this.af.q());
                ((qp)object).b("Save your settings");
                ((rg_0)object).a(new pI(this));
                ((qp)object).b("Saves your profiles to the cloud.\nClick this every time you change your settings.");
                ((qp)object).a(new AS(this, (rg_0)object));
                this.af.b((p1)object);
                rg_0 rg_02 = new rg_0("Reload", true);
                rg_02.a(new q_0(this));
                rg_02.b(15.0);
                rg_02.c(this.af.q());
                rg_02.a(new q_(this, rg_02));
                this.af.b(rg_02);
                rg_0 rg_03 = new rg_0("Reload GUI", true);
                rg_03.a(new o(this));
                rg_03.b(15.0);
                rg_03.c(this.af.q());
                rg_03.a(new Ah(this, rg_03));
                this.af.b(rg_03);
                this.d(this.af);
                return;
            }
            p1 p12 = object[n6];
            this.af.b(p12);
            p12.c(this.af.q());
            ++n6;
        }
    }

    public void al() {
        this.ag = null;
    }

    public void p(boolean bl) {
        L l = on.p.t().r.K();
        if (l.equals(this.ag)) {
            return;
        }
        zu_0 zu_02 = on.p.H().b(zu_0.class);
        for (r1 r12 : zu_02.Y()) {
            if (r12 instanceof rL) {
                if (!on.p.t().r.J()) {
                    if (!this.ah) continue;
                    this.ah = false;
                    continue;
                }
                this.ah = true;
            }
            if (bl && !r12.ai()) continue;
            r12.a(on.p.t().r.K(), on.p.t().r.J());
        }
        this.ag = l;
        if (bl) {
            this.ag = null;
        }
    }

    @Override
    public void c(double d3) {
        super.c(d3);
    }

    static long a(r2 r22) {
        return r22.ae;
    }

    static long a(r2 r22, long l) {
        r22.ae = l;
        return r22.ae;
    }
}

