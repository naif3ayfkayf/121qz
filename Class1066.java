/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1014;
import manthe.Class253;
import manthe.Class917;
import org.lwjgl.opengl.GL11;

public class Class1066
extends Class1014
implements Class253 {
    private boolean field_0;
    private double field_1 = 0.0;
    private static String field_2;

    public Class1066(boolean bl) {
        this.field_0 = bl;
    }

    @Override
    public void c(boolean bl) {
        if (this.e() && this.field_0) {
            GL11.glPushMatrix();
            boolean bl2 = GL11.glIsEnabled(3042);
            if (!bl2) {
                GL11.glEnable(3042);
            }
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            Class917.a(this.f(), this);
            if (this.field_1 > 0.0) {
                Class917.a(this.P() != null ? this.P() : this.n(), this.field_1, this, 4);
            }
            GL11.glEnable(3553);
            if (!bl2) {
                GL11.glDisable(3042);
            }
            GL11.glPopMatrix();
        }
        super.c(bl);
    }

    public void g(boolean bl) {
        this.field_0 = bl;
    }

    public void e(double d3) {
        this.field_1 = d3;
    }

    public static void c(String string) {
        field_2 = string;
    }

    public static String V() {
        return field_2;
    }

    static {
        if (Class1066.V() == null) {
            Class1066.c("Abrl7");
        }
    }
}

