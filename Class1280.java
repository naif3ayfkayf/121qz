/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1164;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class148;
import manthe.Class150;
import manthe.Class1516;
import manthe.Class471;
import manthe.Class725;
import manthe.Class859;
import manthe.Class86;
import manthe.Class917;
import manthe.Class967;
import manthe.Class970;

public class Class1280<T>
extends Class1297 {
    private List<T> field_0 = new ArrayList<T>();
    private List<Class1164> field_1 = new ArrayList<Class1164>();
    private T field_2;
    private String field_3;
    private boolean field_4;
    private Class471 field_5;
    private boolean field_6;
    private float field_7;
    private Class150 field_8;
    private static int field_9;

    public Class1280(String string, T ... TArray) {
        this.field_5 = new Class471(0.15, Class1280.b.field_16, Class1280.b.field_17);
        this.field_6 = false;
        this.field_7 = 2.0f;
        this.field_3 = string;
        Collections.addAll(this.field_0, TArray);
    }

    public Class1280(Class150 class150) {
        this(class150.H(), (Object[])class150.u());
        this.field_8 = class150;
        this.a((Object)class150);
    }

    @Override
    public void a() {
        this.o();
        Class859 class859 = this.e(0.9);
        double d3 = class859.a(this.field_3);
        double d4 = this.c() + this.f() / 2.0 - 65.0;
        double d5 = this.c() + this.f() / 2.0 - (double)(this.field_7 / 2.0f);
        Color color = Class1280.b.field_14;
        if (this.field_6) {
            double d6 = this.f() - 5.0 + 135.0 * (double)this.field_0.size();
            Class970.a(this.d() + 5.0 + 0.5, this.c() + 2.5 + 0.5, this.e() - 10.0 - 1.0, d6 - 1.0, color, false, 3.0f, 1.0f);
            Class970.a(this.d() + 5.0, this.c() + 2.5, this.e() - 10.0, d6, this.field_5.q(), 3.0f, 0.75f, 1.0f);
            Class86 class86 = Class917.b();
            for (int i = 0; i < this.field_0.size(); ++i) {
                double d7 = d4 + 135.0 * (double)(i + 1);
                Class148 class148 = new Class148(this.d() + 5.0 + 0.5, d7 - 2.5, this.e() - 10.0 - 1.0, 135.0);
                if (class148.a(class86)) {
                    Class970.c(class148.a(), class148.b(), class148.d(), class148.c(), Class1280.b.field_15);
                }
                class859.a(this.field_0.get(i).toString(), this.d() + 10.0, d7, Class1280.b.field_19);
            }
        } else {
            Class970.a(this.d() + 5.0 + 0.5, this.c() + 2.5 + 0.5, this.e() - 10.0 - 1.0, this.f() - 5.0 - 1.0, color, false, 3.0f, 1.0f);
            Class970.a(this.d() + 5.0, this.c() + 2.5, this.e() - 10.0, this.f() - 5.0, this.field_5.q(), 3.0f, 0.75f, 1.0f);
        }
        if (this.field_6) {
            class859.a(this.field_8.v().toString(), this.d() + 10.0, d4, Class1280.b.field_19);
        } else {
            class859.a(this.field_3 + " - " + this.field_8.v().toString(), this.d() + 10.0, d4, Class1280.b.field_19);
        }
        Class725.a(Class1280.b.field_9, (float)(this.d() + this.e()) - 15.0f, (float)d5, this.field_6 ? "upcollapse" : "downexpand", this.field_7, this.field_7, false);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_4 && !this.x() && !this.field_6) {
            this.field_5.c();
            this.field_4 = false;
        }
    }

    @Override
    public void a(Class1217 class1217) {
        boolean bl = this.field_6 = !this.field_6;
        if (this.field_6) {
            Class1516.field_38 = this;
        } else {
            Class859 class859 = this.e(0.9);
            double d3 = class859.a(this.field_3);
            double d4 = this.c() + this.f() / 2.0 - d3 / 2.0;
            for (int i = 0; i < this.field_0.size(); ++i) {
                double d5 = d4 + (d3 + 5.0) * (double)(i + 1);
                Class148 class148 = new Class148(this.d() + 5.0 + 0.5, d5 - 2.5, this.e() - 10.0 - 1.0, d3 + 5.0);
                if (!class148.b(class1217.a(), class1217.b())) continue;
                this.field_2 = this.field_0.get(i);
                if (this.field_8 == null) continue;
                this.field_8.d();
                this.field_8.a(Class967.a(this.field_8, this.field_2.toString()));
                for (Class1164 class1164 : this.field_1) {
                    class1164.a();
                }
                if (this.field_8.t().size() <= 0) continue;
                this.F().M();
            }
            Class1516.field_38 = null;
        }
    }

    @Override
    public void i() {
        if (!this.field_4) {
            this.field_5.c();
        }
        this.field_4 = true;
    }

    public Class1280<T> a(Class1164 class1164) {
        this.field_1.add(class1164);
        return this;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }

    public void a(T t) {
        this.J().add(t);
    }

    public void a(T ... TArray) {
        Collections.addAll(this.J(), TArray);
    }

    public String K() {
        return this.field_3;
    }

    public T n() {
        return this.field_2;
    }

    public List<T> J() {
        return this.field_0;
    }

    public static void b(int n) {
        field_9 = n;
    }

    public static int l() {
        return field_9;
    }

    public static int m() {
        int n = Class1280.l();
        if (n == 0) {
            return 51;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1280.l() != 0) {
            Class1280.b(108);
        }
    }
}

