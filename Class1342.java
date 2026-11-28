/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import manthe.Class1217;
import manthe.Class1228;
import manthe.Class1297;
import manthe.Class1306;
import manthe.Class1516;
import manthe.Class19;
import manthe.Class250;
import manthe.Class28;
import manthe.Class471;
import manthe.Class75;
import manthe.Class859;
import manthe.Class970;
import org.lwjgl.input.Keyboard;

public abstract class Class1342
extends Class1297 {
    private String field_0 = "";
    private String field_1;
    private boolean field_2;
    private boolean field_3 = true;
    protected int field_4 = 0;
    protected Class471 field_5;
    private Color field_6;
    protected Class1306 field_7;
    protected Color field_8;
    private final Class28 field_9;
    private final Class28 field_10;
    private List<Class19> field_11;
    private static int[] field_12;

    public Class1342(String string) {
        this.field_5 = new Class471(0.15, Class1342.b.field_15, Class1342.b.field_16);
        this.field_6 = Class1342.b.field_13;
        this.field_7 = new Class1306("newadd");
        this.field_8 = null;
        this.field_9 = new Class28();
        this.field_10 = new Class28();
        this.field_11 = new ArrayList<Class19>();
        this.field_1 = string;
        this.field_7.c(new Class1228(this));
        this.a(new Class75(this));
        this.a(this.field_7);
    }

    public abstract void Q();

    public void K() {
        boolean bl;
        Class859 class859 = this.e(0.9);
        double d3 = class859.a(this.O());
        double d4 = this.c() + this.f() / 2.0 - 65.0;
        String string = this.N();
        boolean bl2 = bl = this.J() && this.field_3;
        if (!(this.N() != null && this.N().length() >= 1 || bl)) {
            string = this.O();
        }
        if (string == null) {
            string = "";
        }
        class859.a(string, this.d() + 10.0, d4, Class1342.b.field_18);
        if (bl) {
            if (this.field_4 > string.length()) {
                this.field_4 = string.length();
            }
            if (this.field_4 < 0) {
                this.field_4 = 0;
            }
            double d5 = class859.b(string.substring(0, this.field_4));
            this.a(this.e(1.2), this.d() + 10.0 + d5, this.c() + this.f() / 2.0 - class859.a(this.O()) / 2.0);
        }
        if (bl && Keyboard.isKeyDown(14) && this.M().a(100L)) {
            this.M().d();
        }
    }

    public void a(Class859 class859, double d3, double d4) {
        if (!this.P().a(500L)) {
            class859.a("|", 130.0, d4, Class1342.b.field_19);
        }
        if (this.P().a(1000L)) {
            this.P().d();
        }
    }

    public boolean L() {
        return this.N().replaceAll(" ", "").length() > 0;
    }

    @Override
    public void a() {
        this.o();
        this.field_7.d(this.field_8 != null ? this.field_8 : b.e());
        this.field_7.c(this.d() + this.n() - 10.0 - 8.0);
        this.field_7.a(this.c());
        this.field_7.d(this.f());
        this.field_7.b(8.0);
        Class970.a(this.d() + 5.0, this.c() + 2.5, this.n() - 10.0, this.f() - 5.0, this.field_5.q());
        Class970.a(this.d() + 5.0 + 0.5, this.c() + 2.5 + 0.5, this.n() - 10.0 - 1.0, this.f() - 5.0 - 1.0, this.field_6);
        this.K();
    }

    @Override
    public void j() {
        if (this.field_2 && !this.x() && !this.J()) {
            this.field_5.c();
            this.field_2 = false;
        }
    }

    @Override
    public void i() {
        if (!this.field_2) {
            this.field_5.c();
        }
        this.field_2 = true;
    }

    @Override
    public void a(Class1217 class1217) {
        if (class1217.c().equals((Object)Class250.RIGHT_CLICK)) {
            this.c("");
        }
        Class1516.field_38 = Class1516.field_38 != null && !this.q().b(class1217.a(), class1217.b()) ? null : this;
    }

    @Override
    public void k() {
    }

    public double l() {
        return this.n() - 25.0;
    }

    public double n() {
        return this.e();
    }

    public Class28 M() {
        return this.field_10;
    }

    public Class28 P() {
        return this.field_9;
    }

    public boolean J() {
        return Class1516.field_38 != null && Class1516.field_38.equals(this);
    }

    public String N() {
        return this.field_0;
    }

    public String O() {
        return this.field_1;
    }

    public void c(String string) {
        this.field_0 = string;
    }

    public void b(String string) {
        this.field_1 = string;
    }

    public void b(Color color) {
        this.field_6 = color;
    }

    public void f(boolean bl) {
        this.field_3 = bl;
    }

    public static void b(int[] nArray) {
        field_12 = nArray;
    }

    public static int[] m() {
        return field_12;
    }

    static {
        if (Class1342.m() == null) {
            Class1342.b(new int[1]);
        }
    }
}

