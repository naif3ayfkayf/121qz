/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.A5;
import manthe.CQ;
import manthe.Y;
import manthe.d0_0;
import manthe.dr_1;
import manthe.ds_2;
import manthe.dx_1;
import manthe.eJ;
import manthe.o7;
import manthe.qN;
import manthe.y5;
import org.lwjgl.opengl.GL11;

public class zL
extends y5 {
    private final qN u = new qN("#.#");

    public zL() {
        super("Health", -21075, CQ.d, "Displays your health in the center of your screen.");
    }

    @Override
    public void t() {
        eJ eJ2 = ds_2.k();
        if (eJ2.e()) {
            return;
        }
        dx_1 dx_12 = ds_2.x();
        int n = dx_12.a(A5.ag) ? 70 : (dx_12.a(A5.bt) ? 95 : -10);
        boolean bl = GL11.glIsEnabled(2896);
        if (bl) {
            GL11.glDisable(2896);
        }
        d0_0 d0_02 = d0_0.a(new ds_2(), ds_2.F(), ds_2.H());
        int n6 = d0_02.g() / 2;
        int n10 = d0_02.h() / 2 + n;
        String string = this.u.b(eJ2.aD() / 2.0f).replace(".0", "") + "\u00a7c\u2764";
        if (eJ2.aR() > 0.0f) {
            string = string + " \u00a7e" + this.u.b(eJ2.aR() / 2.0f).replace(".0", "") + "\u00a76\u2764";
        }
        dr_1 dr_12 = ds_2.m();
        int n11 = dr_12.c(string);
        float f10 = eJ2.aD();
        Color color = Color.RED;
        if (f10 > 0.0f) {
            try {
                float f11 = f10 / eJ2.at();
                color = o7.a(Y.a(f11, 0.0f, 1.0f)).brighter();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        dr_12.d(string, (double)(-n11) / 2.0 + (double)n6, (double)(n10 + 25), color.getRGB());
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl) {
            GL11.glEnable(2896);
        }
    }
}

