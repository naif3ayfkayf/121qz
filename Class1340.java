/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class970;

public class Class1340
extends Class1297 {
    private Color field_0;
    private double field_1;
    private static boolean field_2;

    public Class1340(Color color) {
        this(color, 0.5);
    }

    public Class1340(Color color, double d3) {
        this.field_0 = color;
        this.field_1 = 130.0;
    }

    @Override
    public void a() {
        Class970.c(this.d(), this.c(), this.e(), this.f(), this.field_0);
    }

    @Override
    public void k() {
        Class970.c(this.d(), this.c(), this.e(), this.f(), this.field_0);
    }

    @Override
    public void j() {
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    @Override
    public double f() {
        return this.h();
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return this.field_1;
    }

    public static void f(boolean bl) {
        field_2 = bl;
    }

    public static boolean l() {
        return field_2;
    }

    public static boolean m() {
        boolean bl = Class1340.l();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1340.m()) {
            Class1340.f(true);
        }
    }
}

