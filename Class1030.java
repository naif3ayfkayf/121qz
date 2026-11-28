/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.IntBuffer;
import java.util.Iterator;
import manthe.Class1058;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class109;
import manthe.Class130;
import manthe.Class148;
import manthe.Class917;
import manthe.Class943;
import manthe.Class945;
import manthe.Class969;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class Class1030
extends Class1066
implements Class943 {
    public final static double field_0 = 5.0;
    private final Class1067 field_1 = new Class1067("", true);
    private final Class148 field_2 = new Class148(0.0, 0.0, 0.0, 0.0);
    private double field_3 = 0.0;
    private double field_4 = 0.0;
    private double field_5 = 0.0;
    private final Class1066 field_6 = new Class1058(this, false);
    private boolean field_7 = false;

    public Class1030(boolean bl) {
        super(bl);
        this.a(new Class130(0.0, 0.0, 1, 2, new Class969(0, 0, 0, 0)));
        this.field_1.a(c);
        this.field_1.c(5.0);
        this.field_1.a(new Class109(this));
        Class130 class130 = new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0));
        class130.g();
        this.field_6.a(class130);
        this.b(this.field_6);
        this.b(this.field_1);
    }

    @Override
    public void c(boolean bl) {
        Class917.a(this.t(), this.k(), this.q(), this.b());
        IntBuffer intBuffer = BufferUtils.createIntBuffer(16);
        GL11.glGetInteger(3088, (IntBuffer)intBuffer);
        this.field_2.a(intBuffer.get());
        this.field_2.b(intBuffer.get());
        this.field_2.c(intBuffer.get());
        this.field_2.d(intBuffer.get());
        this.a(this.field_2);
        super.c(bl);
        GL11.glDisable(3089);
    }

    @Override
    public void c() {
        int n;
        super.c();
        if (this.g() && (n = Mouse.getDWheel()) != 0) {
            this.a(n > 0 ? -2 : 2);
        }
        double d3 = this.y();
        double d4 = this.b() / d3;
        if (d3 > this.field_5) {
            double d5 = this.field_3;
            double d6 = d3 - this.field_6.b();
            this.field_3 = d5;
            if (this.field_3 > d6) {
                this.field_3 = d6;
            } else if (this.field_3 < 0.0) {
                this.field_3 = 0.0;
            }
        }
        if (d3 > this.field_5) {
            this.b(this.field_5);
            this.field_1.b(d4 * this.b());
            this.field_1.a(true);
            this.field_6.b(this.b());
        } else {
            this.field_3 = 0.0;
            this.field_4 = 0.0;
            this.field_1.b(0.0);
            this.field_1.a(false);
            this.field_6.b(d3);
        }
        this.field_6.d(this.field_6.k() + this.field_3);
        this.field_1.d(this.field_1.k() + this.field_4);
        if (this.x()) {
            this.a(this.M());
        }
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        Iterator<Class945> iterator = this.field_6.v().iterator();
        while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            class945.c(this.q() - 5.0);
        }
        return;
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_5 = d3;
        this.field_6.b(d3);
    }

    @Override
    public boolean x() {
        return this.field_7;
    }

    @Override
    public void d(boolean bl) {
        this.field_7 = bl;
    }

    @Override
    public boolean a(int n, int n6, int n10) {
        return super.a(n, n6, n10);
    }

    public void d(Class945 class945) {
        this.field_6.b(class945);
        this.c();
    }

    public Class1066 A() {
        return this.field_6;
    }

    public double y() {
        double d3 = 0.0;
        Iterator<Class945> iterator = this.field_6.v().iterator();
        while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            if (!class945.e()) continue;
            d3 += class945.b() + this.field_6.u().c();
        }
        return d3;
    }

    public void a(int n) {
        double d3 = this.y();
        double d4 = this.b() / 130.0;
        if (130.0 > this.field_5) {
            double d5 = (double)n / d4 + this.field_3;
            double d6 = 130.0 - this.field_6.b();
            this.field_3 = d5;
            if (this.field_3 > d6) {
                this.field_3 = d6;
            } else if (this.field_3 < 0.0) {
                this.field_3 = 0.0;
            }
            double d7 = this.field_4 + (double)n;
            double d8 = this.b() - this.field_1.b();
            this.field_4 = d7;
            if (this.field_4 > d8) {
                this.field_4 = d8;
            } else if (this.field_4 < 0.0) {
                this.field_4 = 0.0;
            }
        }
    }

    public boolean z() {
        return this.field_1.e();
    }

    static double method_0(Class1030 class1030) {
        return class1030.field_3;
    }
}

