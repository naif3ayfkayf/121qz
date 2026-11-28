/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1014;
import manthe.Class1217;
import manthe.Class1314;
import manthe.Class1342;
import manthe.Class1372;
import manthe.Class1380;
import manthe.Class1387;
import manthe.Class143;
import manthe.Class145;
import manthe.Class148;
import manthe.Class1516;
import manthe.Class169;
import manthe.Class246;
import manthe.Class859;
import manthe.Class86;
import manthe.Class917;
import manthe.Class938;
import manthe.Class970;
import manthe.Class997;

public abstract class Class1297
implements Class997 {
    private double field_0;
    private double field_1;
    private double field_2;
    private double field_3;
    private boolean field_4;
    private boolean field_5;
    private Class1314 field_6;
    private boolean field_7 = true;
    private long field_8;
    private long field_9;
    private long field_10;
    private Class1387 field_11;
    private List<Class246> field_12 = new ArrayList<Class246>();
    private List<Class143> field_13 = new ArrayList<Class143>();
    private List<Class1297> field_14 = new ArrayList<Class1297>();
    public final float field_15 = 5.0f;
    public final float field_16 = 8.0f;
    public final double field_17 = 0.15;
    private Class169 field_18;
    private Color field_19;
    private boolean field_20 = true;
    private static boolean field_21;

    public void z() {
        this.j();
        Iterator<Class1297> iterator = this.w().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            class1297.z();
        }
        return;
    }

    public void C() {
        if (!(this.field_8 == 0L || this.field_10 != this.field_8 || this.x() && this.b())) {
            this.A();
        }
        if (this.field_11 != null) {
            this.field_11.f(true);
        }
        this.field_10 = this.field_8;
        this.a();
        Iterator<Class1297> iterator = this.w().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            if (!class1297.b()) continue;
            class1297.C();
        }
        return;
    }

    public void A() {
        this.field_8 = 0L;
        this.field_9 = 0L;
        this.field_11.a(false);
        Class1516.field_39 = null;
    }

    public void B() {
        this.k();
        Iterator<Class1297> iterator = this.w().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            if (!class1297.b()) continue;
            class1297.B();
        }
        return;
    }

    public void E() {
        if (Class1516.field_38 == null || Class1516.field_38 instanceof Class1342 || Class1516.field_38.equals(this)) {
            this.i();
        }
        boolean bl = true;
        for (Class1297 class1297 : this.w()) {
            if (!class1297.b() || !class1297.x() || Class1516.field_38 != null && !(Class1516.field_38 instanceof Class1342) && !Class1516.field_38.equals(class1297) || this instanceof Class1314 && ((Class1314)this).Y() != null && ((Class1314)this).Y().x() && !(class1297 instanceof Class1380)) continue;
            class1297.E();
            if (class1297.t() == null || !bl) continue;
            bl = false;
        }
        if (bl && this.field_11 != null) {
            this.method_0();
        }
    }

    public void b(Class1217 class1217) {
        Iterator<Class1297> iterator = this.w().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.a(class1217);
                return;
            }
            Class1297 class1297 = iterator.next();
            if (!class1297.b() || !class1297.x() || this instanceof Class1314 && ((Class1314)this).Y() != null && ((Class1314)this).Y().x() && !(class1297 instanceof Class1380)) continue;
            class1297.b(class1217);
            if (!(class1297 instanceof Class1380)) break;
        }
    }

    private void method_0() {
        if (this.field_9 == 0L) {
            this.field_9 = System.currentTimeMillis();
        }
        this.field_8 += System.currentTimeMillis() - this.field_9;
        if (this.field_8 >= 2000L) {
            Class86 class86 = Class917.b();
            this.field_11.c(class86.field_0);
            this.field_11.a(class86.field_1);
            this.field_11.a(true);
            Class1516.field_39 = this.field_11;
        }
    }

    public void v() {
        Class970.a((float)this.d(), (float)this.c(), 1.0f, (float)this.f(), Color.MAGENTA);
        Class970.a((float)this.d(), (float)this.c(), (float)this.e(), 1.0f, Color.MAGENTA);
        Class970.a((float)this.d() + (float)this.e(), (float)this.c(), 1.0f, (float)this.f(), Color.MAGENTA);
        Class970.a((float)this.d(), (float)this.c() + (float)this.f(), (float)this.e(), 1.0f, Color.MAGENTA);
    }

    public void o() {
        if (!this.y()) {
            return;
        }
        Class970.c(this.d(), this.c(), this.e(), this.f(), this.I());
    }

    public boolean x() {
        Class86 class86 = Class917.b();
        return this.q().a(class86);
    }

    public void a(Class1297 ... class1297Array) {
        Collections.addAll(this.w(), class1297Array);
    }

    public Class859 s() {
        return Class938.field_6.j();
    }

    public Class859 e(double d3) {
        return Class938.field_6.a(d3);
    }

    public Class148 q() {
        return new Class148(this.d(), this.c(), this.e(), this.f());
    }

    public Class1372 t() {
        return this.field_11;
    }

    public void a(Class143 class143) {
        this.field_13.add(class143);
    }

    public void b(Class246 class246) {
        this.field_12.add(class246);
    }

    public void b(Class143 class143) {
        this.field_13.remove(class143);
    }

    public void a(Class246 class246) {
        this.field_12.remove(class246);
    }

    public List<Class143> r() {
        return this.field_13;
    }

    public List<Class246> u() {
        return this.field_12;
    }

    public List<Class1297> w() {
        return this.field_14;
    }

    public Color I() {
        if (this.field_19 == null) {
            this.field_19 = Class1297.b.field_14;
        }
        return this.field_19;
    }

    public Class169 D() {
        return this.field_18;
    }

    @Override
    public double d() {
        return this.field_0;
    }

    @Override
    public double c() {
        return this.field_1;
    }

    @Override
    public double e() {
        return this.field_4 ? this.field_2 : Math.max(this.field_2, this.g());
    }

    @Override
    public double f() {
        return this.field_5 ? this.field_3 : Math.max(this.field_3, this.h());
    }

    @Override
    public boolean b() {
        boolean bl;
        Class169 class169;
        if (this.field_18 != null && this.field_18.o() != null && this.field_18.o() instanceof Class145) {
            class169 = this.D();
            bl = true;
        } else {
            return this.field_7;
        }
        for (Class145 class145 = (Class145)this.field_18.o(); class145 != null && (bl = class145.b(class169)) && class145.o() != null && class145.o() instanceof Class145; class145 = (Class145)class145.o()) {
            class169 = class145;
        }
        return this.field_7 && bl;
    }

    public boolean y() {
        return this.field_20;
    }

    public Class1314 F() {
        return this.field_6;
    }

    public Class1297 a(String string) {
        if (string.length() < 1) {
            return this;
        }
        this.field_11 = new Class1387(this, string);
        return this;
    }

    public Class1297 a(Class1387 class1387) {
        this.field_11 = class1387;
        return this;
    }

    public void a(Class169 class169) {
        this.field_18 = class169;
        class169.a(this);
        if (class169.c() != null && class169.c() instanceof Class1014) {
            this.a(((Class1014)class169.c()).L());
        }
    }

    public void a(Class1314 class1314) {
        this.field_6 = class1314;
    }

    public Class1297 a(Color color) {
        this.field_19 = color;
        return this;
    }

    @Override
    public void c(double d3) {
        this.field_0 = d3;
    }

    @Override
    public void a(double d3) {
        this.field_1 = d3;
    }

    @Override
    public void b(double d3) {
        this.field_2 = d3;
    }

    @Override
    public void d(double d3) {
        this.field_3 = d3;
    }

    public void a(boolean bl) {
        this.field_7 = bl;
    }

    public void e(boolean bl) {
        this.field_20 = bl;
    }

    public void b(boolean bl) {
        this.field_5 = bl;
    }

    public void c(boolean bl) {
        this.field_4 = bl;
    }

    public static void d(boolean bl) {
        field_21 = bl;
    }

    public static boolean G() {
        return field_21;
    }

    public static boolean H() {
        boolean bl = Class1297.G();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_1(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class1297.G()) {
            Class1297.d(true);
        }
    }
}

