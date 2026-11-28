/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1293;
import manthe.Class970;

public class Class1306
extends Class1293 {
    private String field_0;
    protected double field_1;
    protected boolean field_2;
    private Color field_3;
    private static boolean field_4;

    public Class1306(String string, double d3) {
        this.field_0 = string;
        this.field_1 = 130.0;
        this.b(Class1306.b.field_9);
        this.c(Class1306.b.field_10);
        this.b(13.0);
    }

    public Class1306(String string) {
        this(string, 1.0);
    }

    @Override
    public void a() {
        float f10 = 8.0f * (float)this.field_1;
        if (this.field_3 != null) {
            Class970.a(this.field_0, this.d() + this.e() / 2.0, this.c() + this.f() / 2.0, (double)f10, (double)f10, this.field_3);
        } else {
            Class970.a(this.field_0, this.d() + this.e() / 2.0, this.c() + this.f() / 2.0, (double)f10, (double)f10, this.field_2 ? this.K() : this.M());
        }
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_2 && !this.x()) {
            this.g(false);
        }
    }

    @Override
    public void i() {
        this.g(true);
    }

    @Override
    public double g() {
        return 0.0;
    }

    @Override
    public double h() {
        return 0.0;
    }

    public String O() {
        return this.field_0;
    }

    public void g(boolean bl) {
        this.field_2 = bl;
    }

    public void b(String string) {
        this.field_0 = string;
    }

    public void d(Color color) {
        this.field_3 = color;
    }

    public static void f(boolean bl) {
        field_4 = bl;
    }

    public static boolean N() {
        return field_4;
    }

    public static boolean P() {
        boolean bl = Class1306.N();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1306.P()) {
            Class1306.f(true);
        }
    }
}

