/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import manthe.Class106;
import manthe.Class133;
import manthe.Class136;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class184;
import manthe.Class193;
import manthe.Class294;
import manthe.Class301;
import manthe.Class336;
import manthe.Class341;
import manthe.Class363;
import manthe.Class386;
import manthe.Class404;
import manthe.Class433;
import manthe.Class455;
import manthe.Class490;
import manthe.Class494;
import manthe.Class507;
import manthe.Class773;
import manthe.Class917;
import org.lwjgl.opengl.GL11;

public class Class1488
extends Class1405 {
    private final Class386 field_0;
    private final Class133 field_1 = Class133.a((Object)this, "Ghost Bow Charge", false, "Draws a ghost trajectory of a fully charged\nshot when not pulling back bow");
    private final Class136 field_2 = Class136.a((Object)this, "Trajectory Color", 128.0);
    private final Class136 field_3 = Class136.a((Object)this, "Target Color", 64.0);

    public Class1488() {
        super("Trajectories", -16535661, Class106.field_3, "Shows a path of where your projectile will land\nTarget Color will only be used on the cross if there is an entity intersecting it");
        this.a(this.field_2, this.field_3, this.field_1);
        this.field_0 = Class336.r();
    }

    public List a(Class433 class433) {
        ArrayList arrayList = new ArrayList();
        int n = Class193.c((class433.f() - 2.0) / 16.0);
        int n6 = Class193.c((class433.h() + 2.0) / 16.0);
        int n10 = Class193.c((class433.j() - 2.0) / 16.0);
        int n11 = Class193.c((class433.i() + 2.0) / 16.0);
        Class494 class494 = Class336.t();
        int n12 = n;
        while (n12 <= n6) {
            for (int i = n10; i <= n11; ++i) {
                if (!class494.f().a(n12, i)) continue;
                class494.a(n12, i).a(Class336.k(), class433, arrayList, null);
            }
            ++n12;
        }
        return arrayList;
    }

    @Override
    public void a(Class773 class773) {
        boolean bl = false;
        Class363 class363 = Class336.k();
        if (!class363.a_().d()) {
            return;
        }
        Class455 class455 = class363.a_().k();
        if (!(class455.a(Class15.field_115) || class455.a(Class15.field_89) || class455.a(Class15.field_41) || class455.a(Class15.field_90))) {
            return;
        }
        if (class455.a(Class15.field_115)) {
            bl = true;
        }
        double d3 = this.field_0.m() - (double)(Class193.d(class363.U() / 180.0f * (float)Math.PI) * 0.16f);
        double d4 = this.field_0.n() + (double)class363.am() - (double)0.1f;
        double d5 = this.field_0.j() - (double)(Class193.f(class363.U() / 180.0f * (float)Math.PI) * 0.16f);
        double d6 = (double)(-Class193.f(class363.U() / 180.0f * (float)Math.PI) * Class193.d(class363.K() / 180.0f * (float)Math.PI)) * (bl ? 1.0 : 0.4);
        double d7 = (double)(-Class193.f(class363.K() / 180.0f * (float)Math.PI)) * (bl ? 1.0 : 0.4);
        double d8 = (double)(Class193.d(class363.U() / 180.0f * (float)Math.PI) * Class193.d(class363.K() / 180.0f * (float)Math.PI)) * (bl ? 1.0 : 0.4);
        boolean bl2 = false;
        int n = 40;
        if (!this.field_1.u().booleanValue() && class363.bb() <= 0 && bl) {
            return;
        }
        if (class363.bb() > 0 && bl) {
            n = class363.bb();
            bl2 = true;
        }
        int n6 = 72000 - n;
        float f10 = (float)n6 / 20.0f;
        if ((double)(f10 = (f10 * f10 + f10 * 2.0f) / 3.0f) < 0.1) {
            return;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        Class184 class184 = this.field_2.K();
        Color color = new Color(((Color)class184).getRed(), ((Color)class184).getGreen(), ((Color)class184).getBlue(), bl2 || !bl ? 255 : 100);
        Class917.a(color);
        GL11.glPushMatrix();
        Class336.M().a(0.0);
        boolean bl3 = GL11.glIsEnabled(2929);
        boolean bl4 = GL11.glIsEnabled(3553);
        boolean bl5 = GL11.glIsEnabled(3042);
        if (bl3) {
            GL11.glDisable(2929);
        }
        if (bl4) {
            GL11.glDisable(3553);
        }
        GL11.glEnable(2848);
        GL11.glBlendFunc(770, 771);
        if (!bl5) {
            GL11.glEnable(3042);
        }
        float f11 = Class193.e(d6 * d6 + d7 * d7 + d8 * d8);
        d6 /= (double)f11;
        d7 /= (double)f11;
        d8 /= (double)f11;
        d6 *= (double)(bl ? f10 * 2.0f : 1.0f) * 1.5;
        d7 *= (double)(bl ? f10 * 2.0f : 1.0f) * 1.5;
        d8 *= (double)(bl ? f10 * 2.0f : 1.0f) * 1.5;
        GL11.glLineWidth(1.5f);
        GL11.glBegin(3);
        boolean bl6 = false;
        boolean bl7 = false;
        Class507 class507 = new Class507(null);
        float f12 = (float)(bl ? 0.3 : 0.25);
        for (int i = 0; i <= 100 && !bl6; ++i) {
            Class490 class490 = Class490.b(d3, d4, d5);
            Class490 class4902 = Class490.b(d3 + d6, d4 + d7, d5 + d8);
            Class507 class5072 = Class336.t().a(class490, class4902, false, true, false);
            class490 = Class490.b(d3, d4, d5);
            class4902 = Class490.b(d3 + d6, d4 + d7, d5 + d8);
            if (class5072.d()) {
                bl6 = true;
                class507 = class5072;
            }
            Class433 class433 = Class433.a(d3 - (double)f12, d4 - (double)f12, d5 - (double)f12, d3 + (double)f12, d4 + (double)f12, d5 + (double)f12);
            List list = this.a(class433.e(d6, d7, d8).d(1.0, 1.0, 1.0));
            for (int j = 0; j < list.size(); ++j) {
                Class404 class404 = new Class404(list.get(j));
                if (!class404.V() || class404 == class363) continue;
                float f13 = 0.3f;
                Class433 class4332 = class404.s().d(0.3f, 0.3f, 0.3f);
                Class507 class5073 = class4332.a(class490, class4902);
                if (!class5073.d()) continue;
                bl6 = true;
                bl7 = true;
                class507 = class5073;
            }
            if (bl7) {
                Class917.a(this.field_3.K());
            }
            d3 += d6;
            d4 += d7;
            d5 += d8;
            float f14 = 0.99f;
            d6 *= (double)f14;
            d7 *= (double)f14;
            d8 *= (double)f14;
            d7 -= bl ? 0.05 : 0.03;
            GL11.glVertex3d((double)(d3 - this.field_0.m()), (double)(d4 - this.field_0.n()), (double)(d5 - this.field_0.j()));
        }
        GL11.glEnd();
        GL11.glDisable(2929);
        GL11.glDisable(3042);
        GL11.glTranslated((double)(d3 - this.field_0.m()), (double)(d4 - this.field_0.n()), (double)(d5 - this.field_0.j()));
        if (class507.d()) {
            switch (class507.f()) {
                case 2: {
                    GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                    break;
                }
                case 3: {
                    GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                    break;
                }
                case 4: {
                    GL11.glRotatef(90.0f, 0.0f, 0.0f, 1.0f);
                    break;
                }
                case 5: {
                    GL11.glRotatef(90.0f, 0.0f, 0.0f, 1.0f);
                    break;
                }
            }
            if (bl7) {
                Class917.a(this.field_3.K());
            }
        }
        this.S();
        GL11.glDisable(2848);
        if (bl3) {
            GL11.glEnable(2929);
        }
        if (bl4) {
            GL11.glEnable(3553);
        }
        if (!bl5) {
            GL11.glDisable(3042);
        }
        Class336.M().b(0.0);
        GL11.glPopMatrix();
    }

    public boolean a(Class433 class433, Class301 class301) {
        int n = Class193.c(class433.f());
        int n6 = Class193.c(class433.h() + 1.0);
        int n10 = Class193.c(class433.l());
        int n11 = Class193.c(class433.g() + 1.0);
        int n12 = Class193.c(class433.j());
        int n13 = Class193.c(class433.i() + 1.0);
        if (!Class336.t().b(n, n10, n12, n6, n11, n13)) {
            return false;
        }
        boolean bl = false;
        Class490.b(0.0, 0.0, 0.0);
        int n14 = n;
        while (n14 < n6) {
            for (int i = n10; i < n11; ++i) {
                for (int j = n12; j < n13; ++j) {
                    double d3;
                    Class341 class341 = Class336.t().b(n14, i, j);
                    if (!class341.d() || class341.h() != class301 || !((double)n11 >= (d3 = (double)((float)(i + 1) - Class294.a(Class336.t().c(n14, i, j)))))) continue;
                    bl = true;
                }
            }
            ++n14;
        }
        return bl;
    }

    public void S() {
        GL11.glBegin(1);
        GL11.glVertex3d(-0.25, 0.0, 0.0);
        GL11.glVertex3d(0.0, 0.0, 0.0);
        GL11.glVertex3d(0.0, 0.0, -0.25);
        GL11.glVertex3d(0.0, 0.0, 0.0);
        GL11.glVertex3d(0.25, 0.0, 0.0);
        GL11.glVertex3d(0.0, 0.0, 0.0);
        GL11.glVertex3d(0.0, 0.0, 0.25);
        GL11.glVertex3d(0.0, 0.0, 0.0);
        GL11.glEnd();
    }
}

