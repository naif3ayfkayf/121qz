/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import manthe.Class1001;
import manthe.Class1014;
import manthe.Class1028;
import manthe.Class1033;
import manthe.Class1040;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1224;
import manthe.Class130;
import manthe.Class1407;
import manthe.Class1516;
import manthe.Class862;
import manthe.Class88;
import manthe.Class888;
import manthe.Class914;
import manthe.Class917;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;
import org.lwjgl.opengl.GL11;

public abstract class Class1105
extends Class1014
implements Class1001,
Class914 {
    public final static double field_0 = 12.0;
    public final static int field_1 = 5;
    protected final Class1040 field_2;
    private final Class1066 field_3;
    private final Class1066 field_4 = new Class1066(false);
    private final Class1028 field_5;
    private final Class1067 field_6;
    private final Class1033 field_7 = new Class1033();
    private final Class1516 field_8;
    private final Class1066 field_9 = new Class1066(false);
    boolean field_10;
    private boolean field_11;
    private double field_12;
    private double field_13;
    private boolean field_14;
    private Color field_15;

    public Class1105(String string, List<Class945> list) {
        this.a(b);
        this.a(new Class130(0.0, 0.0, 2, 1, new Class969(0, 0, 0, 0)));
        this.field_8 = Class938.field_6.H().b(Class1516.class);
        this.field_2 = new Class1040("favorite", 10.0f, 10.0f, 0.8f, false);
        this.field_2.b(12.0);
        this.field_2.a(false);
        this.field_5 = new Class1028(string, false);
        this.field_5.a(new Class862(this));
        this.field_6 = new Class1040("dots", 10.0f, 10.0f, 1.1f, true);
        ((Class1040)this.field_6).d(Color.WHITE);
        this.field_6.a(new Color(0, 0, 0, 0));
        this.field_6.a(new Class1407(this));
        this.a(new Class88(this));
        this.field_7.a(true);
        this.field_7.g(true);
        this.field_7.c(12.0);
        this.field_7.b(10.0);
        this.field_3 = new Class1066(false);
        this.field_3.a(new Class130(0.0, 0.0, 1, 4, new Class969(0, 0, 0, 0)));
        this.field_9.a(new Class130(0.0, 0.0, 1, 1, new Class969(0, 1, 0, 1)));
        this.field_9.b(this.field_7);
        this.field_3.b(this.field_9);
        this.field_3.b(this.field_2);
        this.field_3.b(this.field_5);
        this.field_3.b(this.field_6);
        this.field_4.a(false);
        this.field_4.a(new Class130(0.0, 2.0, 5000, 1, new Class969(2, 5, 2, 5)));
        this.b(this.field_3);
        this.b(this.field_4);
        this.a(new Class888(this));
        if (list != null) {
            for (Class945 class945 : list) {
                this.d(class945);
            }
        }
        this.c(this.field_5.z().H() + 20.0);
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        this.method_0();
        this.field_12 = d3;
    }

    public void a() {
        this.a((Class945)this.field_4);
    }

    public void X() {
        this.b(this.field_4);
    }

    private void method_0() {
        this.field_6.c(this.field_12 * 0.1);
        if (this.field_4.s().equals(this)) {
            this.field_4.c(this.q() - 10.0);
        }
        for (Class945 class945 : this.field_4.v()) {
            class945.c(this.q() - 10.0);
        }
        double d3 = this.field_12;
        d3 -= this.field_6.q();
        if (!this.field_14 && this.ab().v().size() > 0) {
            d3 -= this.field_6.q();
        }
        if (this.Z()) {
            if (this.field_8.Z()) {
                this.field_9.a(true);
                this.field_5.c(d3 - this.field_7.q());
                this.field_3.a(true);
            } else {
                this.field_9.a(false);
                this.field_5.c(d3);
            }
        } else {
            this.field_5.c(d3);
            this.field_9.a(false);
        }
    }

    @Override
    public void F() {
        this.n(!this.G());
    }

    public void n(boolean bl) {
        this.field_10 = bl;
        this.field_5.g(this.G());
        this.d(this.field_15);
    }

    public void d(Color color) {
        if (color == null) {
            color = Class938.field_6.t().field_27.K();
        }
        this.W().d(null);
        if (this.G()) {
            this.W().b(color);
        } else {
            this.W().b(new Color(128, 128, 128, 32));
        }
        this.Y().b(color);
    }

    private void method_1(boolean bl) {
        Iterator<Class945> iterator = this.field_4.v().iterator();
        block0: while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            Iterator<Class1224> iterator2 = class945.h().iterator();
            while (true) {
                if (!iterator2.hasNext()) continue block0;
                Class1224 class1224 = iterator2.next();
                class1224.a(bl);
            }
            break;
        }
        return;
    }

    @Override
    public void b(Color color) {
        super.b(color);
        this.field_15 = color;
        this.d(this.field_15);
    }

    @Override
    public void c(boolean bl) {
        if (this.e()) {
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            if (this.field_4.e()) {
                Class917.a(c, this.field_4.t() + 2.0, this.k() + this.b(), this.field_4.t() + this.field_4.q() - 2.0, this.k() + this.b(), this.field_4.t() + this.field_4.q() - 2.0, this.k() + this.W().b(), this.field_4.t() + 2.0, this.k() + this.W().b());
            }
            GL11.glEnable(3553);
            GL11.glDisable(3042);
        }
        super.c(bl);
    }

    @Override
    public boolean z() {
        return !this.field_4.e();
    }

    @Override
    public void f(boolean bl) {
        this.field_4.a(!bl);
        if (bl) {
            this.field_6.a(new Color(0, 0, 0, 0));
        } else {
            this.field_6.a(new Color(0, 0, 0, 100));
        }
    }

    @Override
    public boolean g() {
        Class945 class945;
        Iterator<Class945> iterator = this.field_4.v().iterator();
        do {
            if (iterator.hasNext()) continue;
            return super.g();
        } while (!(class945 = iterator.next()).g());
        return false;
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_13 = d3;
        this.field_5.b(d3);
        this.field_6.b(d3);
        int n = (int)(d3 - 10.0);
        int n6 = n / 2;
        this.field_9.a(new Class130(0.0, 0.0, 1, 1, new Class969(n6, 1, 0, 1)));
    }

    public void d(Class945 class945) {
        if (this.field_4.v().contains(class945)) {
            return;
        }
        this.field_4.b(class945);
    }

    public Class1066 ab() {
        return this.field_4;
    }

    public Class1028 W() {
        return this.field_5;
    }

    public Class1067 V() {
        return this.field_6;
    }

    public Class1066 aa() {
        return this.field_3;
    }

    public Class1033 Y() {
        return this.field_7;
    }

    public void m(boolean bl) {
        this.field_7.g(bl);
    }

    public void k(boolean bl) {
        this.field_11 = bl;
    }

    public boolean Z() {
        return this.field_11;
    }

    public void l(boolean bl) {
        this.field_14 = bl;
    }

    public double H() {
        return this.field_12;
    }

    @Override
    public boolean G() {
        return this.field_10;
    }

    @Override
    public void g(boolean bl) {
        if (this.G() != bl) {
            this.F();
        }
    }

    static Class1067 method_2(Class1105 class1105) {
        return class1105.field_6;
    }

    static void method_3(Class1105 class1105, boolean bl) {
        class1105.method_1(bl);
    }

    static Class1066 method_4(Class1105 class1105) {
        return class1105.field_4;
    }

    static void method_5(Class1105 class1105) {
        class1105.method_0();
    }
}

