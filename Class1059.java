/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1025;
import manthe.Class1041;
import manthe.Class1074;
import manthe.Class1516;
import manthe.Class336;
import manthe.Class917;
import manthe.Class938;
import org.lwjgl.opengl.GL11;

public class Class1059
extends Class1041 {
    public Class1059() {
        super("FPS Hud", 62.0, 16.0);
    }

    @Override
    public void c(boolean bl) {
        Class1074 class1074 = null;
        for (Class1025 object2 : Class938.field_6.F().d()) {
            if (!(object2 instanceof Class1074)) continue;
            class1074 = (Class1074)object2;
            break;
        }
        if (class1074 == null) {
            return;
        }
        Color color = class1074.ap();
        GL11.glPushMatrix();
        Class917.a(this.t(), this.k(), this.t() + this.q(), this.k() + this.b(), new Color(0, 0, 0, class1074.aq()));
        String string = Class336.q() + " FPS";
        double d3 = this.r().a(string);
        if (!Class1516.ag()) {
            Class917.a(0.0, 0.0, 0.0, 0.0, color);
        }
        this.r().b(string, this.t() + this.q() / 2.0, this.k() + this.b() / 2.0 - d3 / 2.0, color);
        if (!Class1516.ag()) {
            this.r().a("", 0.0, 0.0, -1);
        }
        this.b(16.0);
        GL11.glPopMatrix();
        super.c(bl);
    }
}

