/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class106;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class193;
import manthe.Class282;
import manthe.Class309;
import manthe.Class315;
import manthe.Class336;
import manthe.Class363;
import manthe.Class917;
import manthe.Class998;
import org.lwjgl.opengl.GL11;

public class Class1480
extends Class1405 {
    private final Class998 field_0 = new Class998("#.#");

    public Class1480() {
        super("Health", -21075, Class106.field_3, "Displays your health in the center of your screen.");
    }

    @Override
    public void t() {
        Class363 class363 = Class336.k();
        if (class363.e()) {
            return;
        }
        Class315 class315 = Class336.x();
        int n = class315.a(Class15.field_131) ? 70 : (class315.a(Class15.field_29) ? 95 : -10);
        boolean bl = GL11.glIsEnabled(2896);
        if (bl) {
            GL11.glDisable(2896);
        }
        Class282 class282 = Class282.a(new Class336(), Class336.F(), Class336.H());
        int n6 = class282.g() / 2;
        int n10 = class282.h() / 2 + n;
        String string = this.field_0.b(class363.aD() / 2.0f).replace(".0", "") + "\u00a7c\u2764";
        if (class363.aR() > 0.0f) {
            string = string + " \u00a7e" + this.field_0.b(class363.aR() / 2.0f).replace(".0", "") + "\u00a76\u2764";
        }
        Class309 class309 = Class336.m();
        int n11 = class309.c(string);
        float f10 = class363.aD();
        Color color = Color.RED;
        if (f10 > 0.0f) {
            try {
                float f11 = f10 / class363.at();
                color = Class917.a(Class193.a(f11, 0.0f, 1.0f)).brighter();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        class309.d(string, (double)(-n11) / 2.0 + (double)n6, (double)(n10 + 25), color.getRGB());
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl) {
            GL11.glEnable(2896);
        }
    }
}

