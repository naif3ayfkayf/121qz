/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1001;
import manthe.Class1014;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1093;
import manthe.Class130;
import manthe.Class149;
import manthe.Class176;
import manthe.Class66;
import manthe.Class852;
import manthe.Class865;
import manthe.Class917;
import manthe.Class945;
import manthe.Class967;
import manthe.Class969;
import org.lwjgl.opengl.GL11;

public class Class1086<T extends Class967>
extends Class1014
implements Class1001,
Class1093 {
    private final static int field_0 = 2;
    private final Class1066 field_1 = new Class1066(false);
    private final Class1066 field_2 = new Class1066(false);
    private final Class1067 field_3;
    private final int field_4;
    private Class1072 field_5;
    private double field_6 = 0.5;
    private T field_7;

    public Class1086(String string, int n, T ... TArray) {
        this.field_4 = n;
        this.a((T)new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        if (string != null) {
            this.field_5 = new Class1072(string, Class865.field_1, 0.7);
            this.field_5.b(Color.WHITE);
            this.field_5.j(false);
        }
        this.field_3 = new Class1067("", true);
        this.field_3.j(false);
        this.field_3.z().b(Color.WHITE);
        this.field_3.z().j(false);
        this.field_3.a(new Class149(this));
        this.field_1.a(new Class130(0.0, 0.0, 1, 2, new Class969(0, 0, 0, 0)));
        this.field_1.b(this.field_3);
        this.field_1.b(new Color(120, 120, 120));
        this.field_1.j(false);
        this.field_1.g(true);
        this.field_2.a(false);
        this.field_2.a(new Class130(0.0, 0.0, TArray.length, n, new Class969(0, 2, 0, 2)));
        T[] TArray2 = TArray;
        int n6 = TArray2.length;
        int n10 = 0;
        while (true) {
            if (n10 >= n6) {
                this.b(this.field_5);
                this.b(this.field_1);
                this.b(this.field_2);
                return;
            }
            T t = TArray2[n10];
            Class1067 class1067 = ((Class967)t).a();
            class1067.a(new Class852(this, (Class967)t));
            if (n == 1) {
                class1067.a(new Class176(this, (Class967)t));
            }
            this.field_2.b(class1067);
            ++n10;
        }
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        this.field_3.c(d3);
        for (Class945 class945 : this.field_2.v()) {
            class945.c((d3 - 4.0) / (double)this.field_4);
        }
        if (this.field_5 != null) {
            this.field_5.c(d3);
        }
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_3.b(d3);
        this.field_1.b(d3);
        for (Class945 class945 : this.field_2.v()) {
            class945.b(d3);
        }
        if (this.field_5 != null) {
            this.field_5.b(d3 * 0.6);
        }
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        if (this.e()) {
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            if (this.z()) {
                Class917.a(new Color(45, 45, 45), this.A(), this.field_1, 4);
            } else {
                Class917.a(new Color(45, 45, 45), this.A(), this.field_1, 0, 2, 1);
                Class917.a(new Color(45, 45, 45), this.A(), this.field_2, 0, 2, 3);
            }
            GL11.glEnable(3553);
            GL11.glDisable(3042);
        }
    }

    @Override
    public boolean z() {
        return !this.field_2.e();
    }

    @Override
    public void f(boolean bl) {
        this.field_2.a(!bl);
    }

    public T a() {
        return this.field_7;
    }

    public void a(T t) {
        this.field_7 = t;
        this.field_3.z().a(this.method_0(t));
        ((Class967)this.field_7).e().d();
    }

    private String method_0(T t) {
        if (t instanceof Class66) {
            return t.H();
        }
        return ((Class967)t).toString();
    }

    @Override
    public double A() {
        return this.field_6;
    }

    @Override
    public void e(double d3) {
        this.field_6 = d3;
    }

    static Class967 method_1(Class1086 class1086) {
        return class1086.field_7;
    }
}

