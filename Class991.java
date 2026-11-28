/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1014;
import manthe.Class1033;
import manthe.Class1040;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1235;
import manthe.Class130;
import manthe.Class133;
import manthe.Class169;
import manthe.Class865;
import manthe.Class914;
import manthe.Class969;
import org.lwjgl.opengl.GL11;

public class Class991
extends Class1014
implements Class914 {
    private final Class1033 field_0;
    private final Class1067 field_1;
    private final Class1072 field_2;
    private double field_3;
    private double field_4 = 8.0;
    private static int[] field_5;

    public Class991(String string, double d3) {
        this(string, new Class1033());
        this.field_3 = 130.0;
        this.field_0.c(130.0);
    }

    public Class991(String string, Class1033 class1033) {
        this.field_3 = class1033.q();
        Class130 class130 = new Class130(1.0, 0.0, 1, 3, new Class969(0, 0, 0, 0));
        this.a(class130);
        this.field_2 = new Class1072(string, Class865.field_0, 0.75, false);
        this.field_0 = class1033;
        class1033.e(0.5);
        this.field_1 = new Class1040("dots", (float)this.field_4, 10.0f, 1.0f, false);
        this.field_1.a(new Class1235(this));
        this.b(class1033);
        this.b(this.field_2);
        this.b(this.field_1);
    }

    @Override
    public void b(Color color) {
        super.b(color);
        this.field_0.b(color);
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        this.field_2.c(d3 - this.field_3 - this.field_4 - this.u().a() * 2.0);
        this.field_0.c(this.field_3);
        this.field_1.c(this.field_4);
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_0.b(d3);
        this.field_2.b(d3);
        this.field_1.b(d3);
    }

    @Override
    public void c(boolean bl) {
        if (this.p() != null && this.e()) {
            Object c2;
            Class169 class169;
            Class133 class133 = (Class133)this.p();
            if (class133.t().size() == 0) {
                this.field_1.a(false);
            }
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            this.field_1.e(class133.y());
            if (class133.y() && !class133.t().isEmpty() && (class169 = class133.r()) != null && (c2 = class133.r().c()) != null) {
                GL11.glColor4d(0.25, 0.25, 0.25, 0.2);
                GL11.glBegin(7);
                GL11.glVertex2d((double)(this.t() - 1.0), (double)(c2.k() + c2.b()));
                GL11.glVertex2d((double)(this.t() + this.q() + 1.0), (double)(c2.k() + c2.b()));
                GL11.glVertex2d((double)(this.t() + this.q() + 1.0), (double)this.k());
                GL11.glVertex2d((double)(this.t() - 1.0), (double)this.k());
                GL11.glEnd();
            }
            GL11.glEnable(3553);
            GL11.glDisable(3042);
        }
        super.c(bl);
    }

    @Override
    public boolean a(int n, int n6, int n10) {
        if (this.d()) {
            return false;
        }
        if (this.g()) {
            if (!this.field_0.g() && !this.field_1.g()) {
                this.field_0.a().a(n, n6, n10);
            }
            this.R();
        }
        return super.a(n, n6, n10);
    }

    @Override
    public void F() {
        this.field_0.F();
    }

    @Override
    public boolean G() {
        return this.field_0.G();
    }

    @Override
    public void g(boolean bl) {
        this.field_0.g(bl);
    }

    public Class1033 a() {
        return this.field_0;
    }

    public Class1072 z() {
        return this.field_2;
    }

    public static void b(int[] nArray) {
        field_5 = nArray;
    }

    public static int[] y() {
        return field_5;
    }

    static {
        if (Class991.y() == null) {
            Class991.b(new int[1]);
        }
    }
}

