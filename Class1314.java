/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.IntBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1340;
import manthe.Class1380;
import manthe.Class148;
import manthe.Class1516;
import manthe.Class250;
import manthe.Class86;
import manthe.Class91;
import manthe.Class917;
import manthe.Class970;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public abstract class Class1314
extends Class1297 {
    public double field_0 = 300.0;
    private Class1340 field_1;
    protected boolean field_2;
    private Class148 field_3;
    private Class91 field_4;
    private double field_5;
    protected Class148 field_6;
    private boolean field_7;
    private boolean field_8;
    private Class86 field_9;
    private boolean field_10;
    private Class1380 field_11;
    private static int field_12;

    public Class1314() {
        this.field_1 = new Class1340(Class1314.b.field_16);
        this.field_4 = new Class91(this);
        this.field_6 = new Class148(0.0, 0.0, 0.0, 0.0);
        this.field_8 = true;
    }

    public abstract void V();

    public abstract void K();

    public abstract void S();

    @Override
    public void a() {
        this.V();
    }

    @Override
    public void C() {
        int n;
        this.field_2 = this.f() > this.field_0;
        this.a();
        if (this.field_3 == null) {
            this.f(this.field_2);
        }
        int n6 = n = this.field_2 && this.field_11 != null ? 3 : 0;
        if (this.field_2) {
            if (this.field_3 != null) {
                Class917.a(this.field_3.a(), this.field_3.b(), this.field_3.d(), this.field_3.c());
            } else {
                Class917.a(this.d(), this.c() + (double)n, this.e(), this.field_0 - (double)n);
            }
            IntBuffer intBuffer = BufferUtils.createIntBuffer(16);
            GL11.glGetInteger(3088, (IntBuffer)intBuffer);
        }
        if (!this.b()) {
            return;
        }
        if (this.field_3 != null) {
            this.f(this.field_2);
        }
        for (Class1297 class1297 : this.w()) {
            if (!class1297.b()) continue;
            class1297.C();
        }
        if (this.P() != 0.0 && this.field_2 && this.field_11 != null) {
            Class970.a(this.field_11.d(), this.field_11.c() + (double)n, this.field_11.e(), this.field_11.f() - (double)n, this.I());
            Class970.c(this.field_11.d(), this.field_11.c(), this.field_11.e(), this.field_11.f(), this.I());
            this.field_11.C();
            this.field_1.c(this.d());
            this.field_1.a(this.field_11.c() + this.field_11.f());
            this.field_1.C();
        }
        if (this.field_2) {
            GL11.glDisable(3089);
            this.method_0();
            double d3 = this.field_11 != null ? this.field_11.f() : 0.0;
            double d4 = this.c() + d3 - this.field_5 / this.f() * (this.field_0 - d3);
            double d5 = (this.field_0 - d3) / this.f() * this.field_0;
            this.field_6 = new Class148(this.d() + this.e() - 3.0, d4, 2.0, d5);
            if (Class1516.field_38 != null) {
                for (Class1297 class1297 : this.w()) {
                    if (!Class1516.field_38.equals(class1297)) continue;
                    return;
                }
            }
            this.Z();
        }
    }

    public void Z() {
        Class970.a(this.field_6.a(), this.field_6.b(), this.field_6.d(), this.field_6.c(), Class1314.b.field_16, false, 1.0f, 0.5f);
    }

    private void method_0() {
        if (!this.field_7) {
            return;
        }
        if (!Mouse.isButtonDown((int)Class250.LEFT_CLICK.ordinal())) {
            this.field_7 = false;
            return;
        }
        Class86 class86 = Class917.b();
        double d3 = class86.field_1 - this.field_9.field_1;
        this.field_9 = class86;
        this.h(this.field_5 - (d3 *= this.f() / this.field_0));
    }

    @Override
    public void k() {
        this.K();
    }

    public void f(boolean bl) {
        Class970.a(this.d(), this.c(), this.e(), bl ? this.field_0 + 2.0 : this.f() + 2.0, this.I(), this.Y() != null, 2.0f, 1.0f);
    }

    @Override
    public void j() {
        this.S();
    }

    @Override
    public void i() {
    }

    @Override
    public void E() {
        Class86 class86;
        int n = Mouse.getDWheel();
        if (n != 0) {
            this.h(this.P() + (double)(n / 24));
        }
        if (this.field_6.a(class86 = Class917.b())) {
            return;
        }
        super.E();
    }

    @Override
    public void b(Class1217 class1217) {
        if (this.field_6.b(class1217.a(), class1217.b())) {
            this.field_9 = Class917.b();
            this.field_7 = true;
            return;
        }
        super.b(class1217);
    }

    @Override
    public Class148 q() {
        if (this.field_2) {
            return new Class148(this.d(), this.c(), this.e(), this.L());
        }
        return new Class148(this.d(), this.c(), this.e(), this.f());
    }

    public void M() {
        this.W().k();
        this.W().a();
        this.h(this.P());
        Iterator<Class1297> iterator = this.w().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            if (!(class1297 instanceof Class1314)) continue;
            ((Class1314)class1297).M();
        }
        return;
    }

    public void a(Class1297 class1297, Object ... objectArray) {
        class1297.a(this);
        this.field_4.a(class1297, objectArray);
        this.M();
    }

    @Override
    public void a(Class1297 ... class1297Array) {
        Class1297[] class1297Array2 = class1297Array;
        int n = class1297Array2.length;
        int n6 = 0;
        while (n6 < n) {
            Class1297 class1297 = class1297Array2[n6];
            this.a(class1297, new Object[0]);
            ++n6;
        }
        return;
    }

    public void a(Class1297 class1297) {
        this.field_4.b(class1297);
        this.M();
    }

    public void J() {
        CopyOnWriteArrayList<Class1297> copyOnWriteArrayList = new CopyOnWriteArrayList<Class1297>(this.w());
        Iterator iterator = copyOnWriteArrayList.iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = (Class1297)iterator.next();
            if (class1297 instanceof Class1380) continue;
            this.a(class1297);
        }
        return;
    }

    public void R() {
        CopyOnWriteArrayList<Class1297> copyOnWriteArrayList = new CopyOnWriteArrayList<Class1297>(this.w());
        Iterator iterator = copyOnWriteArrayList.iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = (Class1297)iterator.next();
            this.a(class1297);
        }
        return;
    }

    public void a(Class1380 class1380) {
        this.field_11 = class1380;
        this.a((Class1297)class1380, "wrap");
    }

    public Class1380 Y() {
        return this.field_11;
    }

    public Class91 W() {
        return this.field_4;
    }

    @Override
    public List<Class1297> w() {
        return this.field_4.b();
    }

    public double P() {
        return this.field_5;
    }

    public void a(Class91 class91) {
        this.field_4 = class91;
    }

    public void i(boolean bl) {
        this.field_10 = bl;
    }

    public void g(boolean bl) {
        this.field_2 = bl;
    }

    public void a(Class148 class148) {
        this.field_3 = class148;
    }

    public void h(double d3) {
        if (Class1516.field_38 == null && !(this.f() < this.field_0) && this.field_8) {
            this.f(d3);
            return;
        }
    }

    public void f(double d3) {
        if (d3 > 0.0) {
            d3 = 0.0;
        }
        if (d3 < -(this.f() - this.field_0)) {
            d3 = -(this.f() - this.field_0);
        }
        this.field_5 = d3;
        Iterator<Class1297> iterator = this.w().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            if (class1297 instanceof Class1380) continue;
            class1297.a(this.W().i().get(class1297).b() + d3);
        }
        return;
    }

    public Class148 Q() {
        return this.field_6;
    }

    public double L() {
        return this.field_0;
    }

    public void g(double d3) {
        this.field_0 = d3;
    }

    public void h(boolean bl) {
        this.field_8 = bl;
    }

    public boolean U() {
        return this.field_2;
    }

    public boolean O() {
        return this.field_10;
    }

    public static void b(int n) {
        field_12 = n;
    }

    public static int X() {
        return field_12;
    }

    public static int T() {
        int n = Class1314.X();
        if (n == 0) {
            return 38;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_1(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1314.X() == 0) {
            Class1314.b(89);
        }
    }
}

