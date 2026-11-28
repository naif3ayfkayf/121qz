/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.LinkedList;
import java.util.Queue;
import manthe.Class1025;
import manthe.Class1041;
import manthe.Class1074;
import manthe.Class1516;
import manthe.Class917;
import manthe.Class938;
import org.lwjgl.opengl.GL11;

public class Class1048
extends Class1041 {
    private final Queue<Long> field_0 = new LinkedList<Long>();

    public Class1048() {
        super("CPS Mod", 62.0, 16.0);
    }

    @Override
    public void c(boolean bl) {
        long l = System.currentTimeMillis();
        while (!this.field_0.isEmpty() && this.field_0.peek() < l) {
            this.field_0.remove();
        }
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
        String string = this.field_0.size() + " CPS";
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

    public void a(long l) {
        this.field_0.add(l + 1000L);
    }
}

