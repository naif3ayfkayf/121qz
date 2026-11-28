/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1028;
import manthe.Class1418;
import manthe.Class28;
import manthe.Class725;
import org.lwjgl.opengl.GL11;

public class Class1033
extends Class1028 {
    private final static double field_0 = 1.0;
    private final Class28 field_1 = new Class28();
    private int field_2 = 15;
    private int field_3 = 55;
    private int field_4 = 15;

    public Class1033() {
        super("", false);
        this.e(0.4);
        this.b(f);
        this.a(new Color(55, 55, 55, 70));
    }

    @Override
    public void c(boolean bl) {
        if (this.e()) {
            int n;
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            double d3 = this.t();
            int n6 = n = this.G() ? this.field_3 : this.field_2;
            if (this.field_1.a(50L)) {
                if (this.field_1.c() > 1000L) {
                    this.field_4 = n;
                }
                this.field_1.d();
                int n10 = 20;
                if (this.field_4 < n) {
                    this.field_4 += n10;
                    if (this.field_4 > n) {
                        this.field_4 = n;
                    }
                } else if (this.field_4 > n) {
                    this.field_4 -= n10;
                    if (this.field_4 < n) {
                        this.field_4 = n;
                    }
                }
            }
            Color color = this.G() ? this.f() : Color.gray.darker();
            Class725.a(color, 129.0f, (float)(this.k() - 2.1), "toggleback2", 14.0f, 15.0f, false);
            this.field_2 = 20;
            this.field_3 = 48;
            Class725.a(Class1418.a(this.f(), 45, 240), (float)(130.0 + (double)((float)this.field_4 / 10.0f)) - 0.5f, (float)(this.k() + 2.0), "circle2", 6.65f, 6.65f, false);
            GL11.glEnable(3553);
            GL11.glDisable(3042);
        }
    }
}

