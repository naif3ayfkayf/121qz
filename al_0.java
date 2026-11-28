/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.aw_0;
import manthe.k9;
import manthe.on;
import manthe.pJ;
import manthe.pe_0;
import manthe.u9;
import manthe.uV;
import manthe.zu_0;
import org.lwjgl.opengl.GL11;

/*
 * Renamed from manthe.Al
 */
public class al_0
extends aw_0 {
    private final long l;
    private final long k;
    private uV j = new uV();

    public al_0(pJ pJ2, String string, u9 u92, double d3, double d4, long l) {
        super(pJ2, string, u92, d3, d4);
        this.l = l;
        this.k = System.currentTimeMillis() + l;
    }

    @Override
    public void a(double d3, double d4) {
        float f10 = zu_0.ac();
        if (!zu_0.T.aa.u().booleanValue()) {
            f10 = 1.0f;
        }
        boolean bl = GL11.glIsEnabled(3042);
        float f11 = 1.0f / f10;
        GL11.glScalef((float)f10, (float)f10, (float)f10);
        double d5 = this.a() + d3 + 3.0;
        double d6 = this.h() + d4;
        double d7 = this.b();
        Color color = this.k();
        pe_0.a(d5, d6, d7, this.e(), new Color(-1879048192, true), true, 3.0f, 1.0f);
        k9.a(color, (float)d5 - 4.0f, (float)d6 - 6.0f, this.m(), 1.0f, true);
        if (this.j().equals((Object)pJ.ALERT)) {
            k9.a(color, (float)d5 - 2.0f, (float)d6, "noti_alert_large", 0.65f, false);
        }
        on.p.a(0.9, true).a(this.i(), d5 + 23.0, d6 + 8.0, this.j().equals((Object)pJ.ALERT) ? new Color(this.j().a()) : this.j.c);
        this.l().a(d5 + 23.0, d6 + 21.0);
        double d8 = Math.max(Math.min((double)(this.k - System.currentTimeMillis()) / (double)this.l, 1.0), 0.0);
        pe_0.a(d5 + 1.0, d6 + this.e() - 1.0, d7 * d8 - 1.0, 0.5, new Color(this.j().a()), false, 1.0f, 1.0f);
        if (d8 <= 0.0) {
            this.c();
        }
        GL11.glScalef((float)f11, (float)f11, (float)f11);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl) {
            GL11.glEnable(3042);
        }
    }

    @Override
    public void b(double d3, double d4) {
        this.c();
    }

    @Override
    public double b() {
        return Math.max(100.0, super.b()) + 16.0 + 18.0;
    }

    @Override
    public double e() {
        return super.e();
    }

    @Override
    public void c() {
        this.a(5.0);
    }

    @Override
    public boolean g() {
        return this.a() >= 1.0;
    }
}

