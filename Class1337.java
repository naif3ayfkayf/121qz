/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import manthe.Class1010;
import manthe.Class1213;
import manthe.Class1214;
import manthe.Class1275;
import manthe.Class1276;
import manthe.Class1278;
import manthe.Class1279;
import manthe.Class1280;
import manthe.Class1293;
import manthe.Class1295;
import manthe.Class1297;
import manthe.Class1301;
import manthe.Class1306;
import manthe.Class1319;
import manthe.Class1326;
import manthe.Class133;
import manthe.Class1336;
import manthe.Class1348;
import manthe.Class136;
import manthe.Class137;
import manthe.Class1376;
import manthe.Class1397;
import manthe.Class1398;
import manthe.Class1405;
import manthe.Class144;
import manthe.Class1473;
import manthe.Class148;
import manthe.Class150;
import manthe.Class151;
import manthe.Class1516;
import manthe.Class156;
import manthe.Class169;
import manthe.Class172;
import manthe.Class175;
import manthe.Class250;
import manthe.Class257;
import manthe.Class590;
import manthe.Class725;
import manthe.Class859;
import manthe.Class86;
import manthe.Class904;
import manthe.Class917;
import manthe.Class938;
import manthe.Class970;
import manthe.Class994;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class Class1337
extends Class1293 {
    private Class1336 field_0;
    private double field_1;
    private Class1405 field_2;
    private boolean field_3;
    private boolean field_4;
    private boolean field_5;
    private boolean field_6;
    private double field_7;
    private double field_8;
    private int field_9 = -1;
    private String field_10 = null;
    private int field_11 = 0;
    private final long field_12 = 2000L;
    private long field_13 = 0L;
    private List<Class1297> field_14 = new ArrayList<Class1297>();
    private Class1319 field_15 = new Class1319("newclose", 1.5);
    private Class1319 field_16 = new Class1319("newrearrange", 1.5);
    private Class590 field_17 = new Class590(0.15, 0.0, 1.0);
    private Class1306 field_18 = new Class1306("settingdots");
    private Class1306 field_19 = new Class1306("newstar");
    private Class148 field_20;
    private Class1295 field_21;
    private Class1279 field_22;

    public Class1337(Class1336 wy2, Class1405 y52, double d3) {
        this.field_0 = wy2;
        this.field_2 = y52;
        this.field_1 = d3;
        this.field_22 = new Class1279(y52);
        this.field_21 = new Class1276(this, "NOT WORKING !", 0.75);
        this.field_21.a(Class1337.b.field_21);
        this.field_21.a(false);
        this.field_21.c(new Class994(this));
        this.a(Class1337.b.field_14);
        if (y52.M() != null) {
            this.a(y52.M());
        }
        Class1337 wz2 = this;
        if (wy2 instanceof Class1275) {
            this.field_5 = true;
        }
        this.field_15.c(new Class1010(this, y52, wy2));
        this.field_15.a("Remove module from favorites");
        this.field_16.c(new Class156(this, wz2));
        this.field_18.c(new Class1214(this, wy2));
        this.field_19.c(new Class257(this, y52));
        this.field_19.a("Add module to favorites");
        this.c(new Class904(this, y52));
        this.a(this.field_21, this.field_22, this.field_15, this.field_16, this.field_18, this.field_19);
    }

    public Class1337(Class1336 wy2, Class1405 y52) {
        this(wy2, y52, 0.9);
    }

    private void method_0(double d3, double d22, Color color) {
        Class917.a(this.d(), this.c(), this.e(), this.f());
        Class859 mq2 = this.e(0.75);
        Class970.c(this.d(), this.c(), mq2.b(this.field_10) + 10.0, this.f(), Class1337.b.field_13);
        int n = 7;
        double d32 = this.d() + mq2.b(this.field_10) + 10.0 - 1.0;
        double d4 = this.c() + this.f();
        double d5 = d32;
        double d6 = this.c() - 4.0;
        double d7 = d32 + (double)n;
        double d8 = d4;
        Class970.a(d32 + 1.0, d4, d5 + 1.0, d6 - 20.0, d7 + 1.0, d8, new Color(16, 16, 16, 255));
        Class970.a(d32, d4, d5, d6, d7, d8, Class1337.b.field_13);
        mq2.a(this.field_10, d3, d22, color);
        GL11.glDisable(3089);
    }

    @Override
    public void a() {
        if (this.field_6) {
            this.method_1();
            this.method_2();
        }
        if (this.field_21.b()) {
            this.field_21.c(this.d());
            this.field_21.a(this.c());
            this.field_21.b(this.e() - this.field_18.e() + 2.5);
            this.field_21.d(this.f());
            this.field_22.a(false);
            this.field_18.a(false);
            this.method_0(0.0, 0.0, Class1337.b.field_21);
            return;
        }
        Class859 mq2 = this.e(this.field_1);
        double d3 = mq2.a(this.field_2.H());
        double d22 = this.c() + this.f() / 2.0 - d3 / 2.0;
        double d32 = this.c() + this.f() / 2.0 - 4.0;
        double d4 = this.d() + 5.0;
        Color color = this.I();
        Color color2 = Class1337.b.field_19;
        if (this.field_2.N()) {
            color = b.e();
            color2 = b.c();
        } else if (this.field_3 || this.field_4 || this.field_10 != null) {
            color = Class1337.b.field_15;
            color2 = Class1337.b.field_18;
        }
        double d5 = this.d() + this.e() - 10.0 - 8.0;
        if ((this.field_10 != null && this.field_10.startsWith("MUST") || this.field_2.f() || this.field_3 || this.field_22.O().c() || this.field_4) && !Class1516.field_40) {
            this.field_22.c(d5 -= this.field_22.e());
            this.field_22.a(this.c() + 5.0);
            this.field_22.a(true);
            d5 -= 5.0;
        } else {
            this.field_22.a(false);
        }
        if (this.field_4 && !this.field_5) {
            this.field_19.a(true);
            this.field_19.d(this.field_2.L() ? Class1337.b.field_6 : (this.field_2.N() ? color2 : null));
            this.field_19.c(d5 -= this.field_19.e());
            this.field_19.a(this.c());
            this.field_19.d(this.f());
            d5 -= 5.0;
        } else {
            this.field_19.a(false);
        }
        Class970.c(this.d(), this.c(), this.e(), this.f(), color);
        if (Class1516.field_40) {
            if (this.field_4) {
                this.field_4 = false;
                this.field_0.a((Class1405)null);
                this.N();
                return;
            }
            double d6 = this.field_5 ? 38.0 : 20.0;
            d4 += d6;
            Class970.c(this.d(), this.c(), d6, this.f(), Class1337.b.field_13);
            this.field_19.a(false);
            this.field_18.a(false);
            if (this.field_5) {
                this.field_15.a(true);
                this.field_15.c(this.d() + 5.0);
                this.field_15.a(this.c());
                this.field_15.d(this.f());
                this.field_16.a(true);
                this.field_16.c(this.d() + 10.0 + 8.0 * this.field_15.H);
                this.field_16.a(this.c());
                this.field_16.d(this.f());
            } else {
                this.field_20 = new Class148(this.d(), this.c(), d6, this.f());
                double d7 = 7.0;
                double d8 = 0.5;
                double d92 = d8 + 0.5;
                if (this.field_2.x()) {
                    Class970.c(this.d() + d7, this.c() + d7, d6 - d7 * 2.0, this.f() - d7 * 2.0, b.e());
                    Class970.c(this.d() + d7 + d8, this.c() + d7 + d8, d6 - (d7 + d8) * 2.0, this.f() - (d7 + d8) * 2.0, Class1337.b.field_13);
                    Class970.c(this.d() + d7 + d92, this.c() + d7 + d92, d6 - (d7 + d92) * 2.0, this.f() - (d7 + d92) * 2.0, b.e());
                } else {
                    Class970.c(this.d() + d7, this.c() + d7, d6 - d7 * 2.0, this.f() - d7 * 2.0, Class1337.b.field_16);
                    Class970.c(this.d() + d7 + d8, this.c() + d7 + d8, d6 - (d7 + d8) * 2.0, this.f() - (d7 + d8) * 2.0, Class1337.b.field_13);
                }
            }
        } else {
            this.field_15.a(false);
            this.field_16.a(false);
            this.field_18.a(true);
            this.field_18.d(this.field_2.N() ? color2 : null);
            this.field_18.c(this.d() + this.e() - 5.0 - 8.0);
            this.field_18.a(this.c());
            this.field_18.d(this.f());
        }
        boolean bl = !Class938.field_4 && this.field_2.n() && !this.field_2.N() && !this.field_4 && !Class1516.field_40 && !this.field_22.N();
        boolean bl2 = bl;
        if (bl) {
            float f22 = 0.87f;
            Class725.a(Class1337.b.field_20.darker(), (float)(d5 -= (double)(8.0f * f22)), (float)d32, "newblatant", 8.0f * f22, 8.0f * f22, false);
        }
        if (this.field_10 != null) {
            this.field_18.a(false);
            this.method_0(d4, d22, color2);
        } else {
            mq2.a(this.field_2.H(), d4, d22, this.field_2.x() ? color2 : Class1337.b.field_20);
        }
        if (this.field_2.N()) {
            double d10 = Class1516.field_40 ? 20.0 : 0.0;
            Class970.c(this.d() + d10, this.c() + this.f() - 0.5, this.e() - d10, 0.5, Class1337.b.field_16);
        }
    }

    private void method_1() {
        Class86 bo = Class917.b();
        double d3 = (double)bo.field_1 - this.field_7;
        this.a(this.c() + d3);
        if (this.c() < this.field_0.c() + this.field_0.Y().f()) {
            if (this.field_0.U()) {
                this.field_0.f(this.field_0.P() + 1.0);
            }
            this.a(this.field_0.c() + this.field_0.Y().f());
        } else if (this.field_0.U() && this.c() > this.field_0.c() + this.field_0.L() - this.f()) {
            this.field_0.f(this.field_0.P() - 1.0);
            this.a(this.field_0.c() + this.field_0.L() - this.f());
        } else if (this.c() > this.field_0.c() + this.field_0.f() - this.f()) {
            this.a(this.field_0.c() + this.field_0.f() - this.f());
        } else {
            this.field_7 = bo.field_1;
        }
    }

    public void R() {
        for (Class169 ds : this.field_2.r()) {
            Class1297 wM2 = null;
            if (ds instanceof Class133) {
                wM2 = new Class1295((Class133)ds);
            } else if (ds instanceof Class150) {
                wM2 = new Class1280((Class150)ds);
            } else if (ds instanceof Class137) {
                wM2 = new Class1397((Class137)ds);
            } else if (ds instanceof Class175) {
                wM2 = new Class1376((Class175)ds);
            } else if (ds instanceof Class136) {
                wM2 = new Class1348((Class136)ds);
            } else if (ds instanceof Class144) {
                wM2 = new Class1278((Class144)ds);
            } else if (ds instanceof Class172) {
                wM2 = new Class1398((Class172)ds);
            } else if (ds instanceof Class151) {
                wM2 = new Class1326((Class151)ds);
            } else {
                Class938.a(" - Unknown value type: " + ds.getClass().getSimpleName());
            }
            if (wM2 == null) continue;
            if (ds.o() != null) {
                wM2.a(Class1337.b.field_13);
            } else {
                wM2.a(Class1337.b.field_14);
            }
            wM2.a(false);
            this.field_0.a(wM2, new Object[0]);
            this.field_14.add(wM2);
        }
        if (this.field_2 instanceof Class1473) {
            Class1301 wQ2 = new Class1301();
            wQ2.a(Class1337.b.field_14);
            wQ2.a(false);
            this.field_0.a((Class1297)wQ2, new Object[0]);
            this.field_14.add(wQ2);
        }
    }

    public void Q() {
        this.field_4 = true;
        for (Class1297 wM2 : this.field_0.w()) {
            if (!(wM2 instanceof Class1337) || wM2.equals(this)) continue;
            wM2.a(false);
        }
        Iterator<Class1297> iterator = this.field_14.iterator();
        while (iterator.hasNext()) {
            Class1297 wM2;
            wM2 = iterator.next();
            this.field_0.w().get(this.field_0.w().indexOf(wM2)).a(true);
        }
        return;
    }

    public void N() {
        this.field_4 = false;
        Class1516.a(this.field_0.an());
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_22.N() && (this.field_10 == null || !this.field_10.toLowerCase(Locale.ROOT).startsWith("press"))) {
            this.b("press a key to bind");
        }
        if (this.field_11 != 0 && System.currentTimeMillis() > this.field_13 + 2000L) {
            this.field_10 = null;
            this.field_21.a(false);
            this.field_22.f(false);
            this.field_11 = 0;
        } else if (this.field_10 != null && this.field_10.toLowerCase(Locale.ROOT).startsWith("press") && !this.field_22.N()) {
            this.b(1);
            if (this.field_2.a().length() > 0) {
                this.b("bound to " + this.field_2.a());
            } else {
                this.b("bind removed");
            }
        }
        if (this.field_3 && !this.x()) {
            this.field_3 = false;
            if (this.field_21.b()) {
                this.b(2);
            } else if (this.field_11 == 0 && this.field_10 != null && !this.field_10.toLowerCase(Locale.ROOT).startsWith("press") && System.currentTimeMillis() > this.field_13 + 2000L) {
                this.b((String)null);
            }
        }
    }

    private void method_2() {
        if (!Mouse.isButtonDown((int)Class250.LEFT_CLICK.ordinal())) {
            this.field_6 = false;
            Class1516.field_38 = null;
            if (this.field_9 != -1) {
                Class938.field_6.A().b().remove(this.field_2);
                Class938.field_6.A().b().add(this.field_9, this.field_2);
            }
            Class1275.ar();
            this.field_9 = -1;
            return;
        }
        int n = -1;
        int n22 = -1;
        double d3 = this.f() * this.e();
        ArrayList<Class1337> arrayList = new ArrayList<Class1337>();
        for (Class1297 wM2 : this.field_0.w()) {
            if (!(wM2 instanceof Class1337)) continue;
            arrayList.add((Class1337)wM2);
        }
        arrayList.sort(new Class1213(this));
        for (Class1337 wz2 : arrayList) {
            double d22;
            ++n22;
            if (wz2.equals(this) || !((d22 = wz2.q().b(this.q())) >= d3 / 2.0)) continue;
            n = n22;
            break;
        }
        if (n == -1) {
            return;
        }
        if (this.field_9 != n) {
            this.method_3(n);
        }
        this.field_9 = n;
    }

    private void method_3(int n) {
        double d3 = this.field_0.Y().c() + this.field_0.Y().f();
        ArrayList<Class1337> arrayList = new ArrayList<Class1337>();
        for (Class1297 wM2 : this.field_0.w()) {
            if (!(wM2 instanceof Class1337)) continue;
            arrayList.add((Class1337)wM2);
        }
        arrayList.remove(this);
        arrayList.add(n, this);
        double d22 = 0.0;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Class1337 wz2 = (Class1337)iterator.next();
            if (wz2.c() < d3) continue;
            if (wz2.S().equals(this.S())) {
                d22 += wz2.f();
                continue;
            }
            wz2.a(d3 + d22);
            d22 += wz2.f();
        }
        return;
    }

    public void b(String string) {
        if (string == null) {
            this.b(1);
            return;
        }
        this.field_10 = string.toUpperCase();
    }

    public void b(int n) {
        this.field_11 = n;
        this.field_13 = System.currentTimeMillis();
    }

    public Class1405 S() {
        return this.field_2;
    }

    @Override
    public void i() {
        if (!Class1516.field_40) {
            this.field_3 = true;
        }
    }

    public void f(boolean bl) {
        this.field_4 = bl;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }

    static double method_4(Class1337 wz2, double d3) {
        wz2.field_7 = d3;
        return wz2.field_7;
    }

    static double method_5(Class1337 wz2, double d3) {
        wz2.field_8 = d3;
        return wz2.field_8;
    }

    static boolean method_6(Class1337 wz2, boolean bl) {
        wz2.field_6 = bl;
        return wz2.field_6;
    }

    static boolean method_7(Class1337 wz2, boolean bl) {
        wz2.field_4 = bl;
        return wz2.field_4;
    }

    static boolean method_8(Class1337 wz2) {
        return wz2.field_4;
    }

    static boolean method_9(Class1337 wz2) {
        return wz2.field_5;
    }

    static Class148 method_10(Class1337 wz2) {
        return wz2.field_20;
    }

    static Class1279 method_11(Class1337 wz2) {
        return wz2.field_22;
    }

    static Class1295 method_12(Class1337 wz2) {
        return wz2.field_21;
    }

    static Class1306 method_13(Class1337 wz2) {
        return wz2.field_18;
    }
}

