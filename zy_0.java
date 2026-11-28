/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import manthe.A5;
import manthe.CQ;
import manthe.DB;
import manthe.DE;
import manthe.V;
import manthe.ac_1;
import manthe.ds_0;
import manthe.ds_2;
import manthe.ef_0;
import manthe.f6;
import manthe.fT;
import manthe.fY;
import manthe.kx_0;
import manthe.tV;
import manthe.tW;
import manthe.y5;
import org.lwjgl.opengl.GL11;

/*
 * Renamed from manthe.zy
 */
public class zy_0
extends y5 {
    private final ef_0 u;
    private final DB H = DB.a((Object)this, "Outline open", true, "Outlines open chests by contrasting color");
    private final DB E = DB.a(this, "Render Chests", true);
    private final DB w = DB.a(this, "Render Trapped Chests", true);
    private final DB K = DB.a(this, "Render Enderchests", false);
    private final DB C = DB.a(this, "Render Hopper", false);
    private final DB G = DB.a(this, "Render Furnace", false);
    private final DB v = DB.a(this, "Render Dispenser", false);
    private final DB B = DB.a(this, "Render Dropper", false);
    private final DB D = DB.a(this, "Render Shulker", false);
    private final DE J = DE.a((Object)this, "Chest Color", new Color(1, 255, 146, 100));
    private final DE y = DE.a((Object)this, "Chest Color", new Color(255, 0, 0, 100));
    private final DE F = DE.a((Object)this, "Ender Chest Color", new Color(126, 21, 156, 100));
    private final DE A = DE.a((Object)this, "Hopper Color", new Color(-7697782));
    private final DE I = DE.a((Object)this, "Furnace Color", new Color(-10855846));
    private final DE x = DE.a((Object)this, "Dispenser Color", new Color(1, 20, 200, 100));
    private final DE L = DE.a((Object)this, "Dropper Color", new Color(70, 200, 200, 100));
    private final DE z = DE.a((Object)this, "Shulker Color", new Color(255, 255, 255, 100));

    public zy_0() {
        super("StorageESP", 3465010, CQ.d);
        this.E.a(new ds_0[]{this.J});
        this.w.a(new ds_0[]{this.y});
        this.K.a(new ds_0[]{this.F});
        this.C.a(new ds_0[]{this.A});
        this.G.a(new ds_0[]{this.I});
        this.v.a(new ds_0[]{this.x});
        this.B.a(new ds_0[]{this.L});
        this.D.a(new ds_0[]{this.z});
        this.a(this.H, this.E, this.J, this.w, this.y, this.K, this.F, this.C, this.A, this.G, this.I, this.v, this.x, this.B, this.L, this.D, this.z);
        this.u = ds_2.r();
    }

    @Override
    public void a(kx_0 kx_02) {
        ds_2.M().a(1.0);
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glLineWidth(1.5f);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        double d3 = this.u.m();
        double d4 = this.u.n();
        double d5 = this.u.j();
        Iterator iterator = ds_2.t().h().iterator();
        while (true) {
            Object object;
            if (!iterator.hasNext()) {
                GL11.glDepthMask((boolean)true);
                GL11.glEnable(2929);
                GL11.glEnable(3553);
                GL11.glDisable(2848);
                GL11.glDisable(3042);
                GL11.glPopMatrix();
                ds_2.M().b(1.0);
                return;
            }
            Object e10 = iterator.next();
            Color color = null;
            fT fT2 = null;
            if ((this.E.u().booleanValue() || this.w.u().booleanValue()) && A5.N.isInstance(e10)) {
                object = new f6(e10);
                int n = ((f6)object).l();
                if (this.E.u().booleanValue() && n == 0) {
                    color = this.J.K();
                    fT2 = object;
                }
                if (this.w.u().booleanValue() && n == 1) {
                    color = this.y.K();
                    fT2 = object;
                }
            } else if (this.K.u().booleanValue() && A5.dN.isInstance(e10)) {
                color = this.F.K();
                fT2 = new fY(e10);
            } else if (this.C.u().booleanValue() && A5.du.isInstance(e10)) {
                color = this.A.K();
            } else if (this.G.u().booleanValue() && A5.d2.isInstance(e10)) {
                color = this.I.K();
            } else if (this.B.u().booleanValue() && A5.aK.equals(e10.getClass())) {
                color = this.L.K();
            } else if (this.v.u().booleanValue() && A5.cE.equals(e10.getClass())) {
                color = this.x.K();
            } else if (V.c() >= 23 && this.D.u().booleanValue() && A5.bZ.isInstance(e10)) {
                color = this.z.K();
            }
            if (color == null) continue;
            if (fT2 == null) {
                fT2 = new fT(e10);
            }
            color = new Color(((Color)color).getRed(), ((Color)color).getGreen(), ((Color)color).getBlue(), 100);
            if (fT2 instanceof f6) {
                f6 f62 = (f6)fT2;
                object = this.H.u().booleanValue() ? new tW(fT2.f(), fT2.g(), fT2.h(), -1, color, f62.j()) : new tV(fT2.f(), fT2.g(), fT2.h(), -1, color);
            } else if (fT2 instanceof fY) {
                fT fT3 = fT2;
                object = new tW(fT2.f(), fT2.g(), fT2.h(), -1, color, ((fY)fT3).k());
            } else {
                object = new tV(fT2.f(), fT2.g(), fT2.h(), -1, color);
            }
            ac_1.a(130.0, d4, d5, (tV)object);
        }
    }
}

