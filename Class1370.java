/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class4;
import java.awt.Color;
import manthe.Class1078;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1462;
import manthe.Class15;
import manthe.Class1501;
import manthe.Class1515;
import manthe.Class193;
import manthe.Class28;
import manthe.Class281;
import manthe.Class311;
import manthe.Class336;
import manthe.Class347;
import manthe.Class356;
import manthe.Class390;
import manthe.Class424;
import manthe.Class494;
import manthe.Class507;
import manthe.Class859;
import manthe.Class917;
import manthe.Class938;
import manthe.Class970;
import manthe.Class998;
import org.lwjgl.opengl.GL11;

public class Class1370
extends Class1297 {
    private final Color field_0 = new Color(-2130728448);
    private Object field_1;
    private Class390 field_2;
    private final Class28 field_3 = new Class28();

    public Class1370() {
        this.a(Class1370.b.field_15);
    }

    @Override
    public void a() {
        this.method_1();
    }

    @Override
    public void k() {
        this.method_1();
    }

    private void method_0(Class390 class390, String string, float f10, float f11, float f12) {
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8 = this.d();
        double d10 = this.c();
        double d11 = 31.0;
        Class859 class859 = Class938.field_6.a(0.9);
        Class970.a(this.d(), this.c(), this.e(), this.f(), this.I());
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPushMatrix();
        GL11.glTranslated((double)(d8 + 3.0 + 16.0), (double)(d10 + 3.0 + 30.0), 0.0);
        Class347.f();
        Class917.a(d8 + 3.0, d10 + 4.0, d11, d11);
        Class347.f();
        Class347.g();
        if (class390 != null) {
            Class311.a(0, 0, 14, -50.0f, 20.0f, class390);
        }
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(3089);
        Class347.r();
        GL11.glPopMatrix();
        double d12 = d8 + d11 + 5.0;
        Class917.a(d12, d10 + 5.0, this.e() - d11 - 5.0 - 2.0, class859.a(string) + 3.0);
        class859.c(string, d12, d10 + 5.0, Class1370.b.field_19);
        GL11.glDisable(3089);
        double d13 = d10 + 10.0 + class859.a(string);
        double d14 = this.e() - (d12 - this.d()) - 5.0;
        Class970.a(d12, d13, d14, 1.5, Class1370.b.field_16, false, 1.0f, 1.0f);
        float f13 = f10 / Math.max(f11, 1.0f);
        float f14 = (f10 + f12) / Math.max(f11, 1.0f);
        if (class390 == null) {
            f14 = 1.0f;
        }
        Color color = f10 > 0.0f ? Class917.a(f14, true) : Color.RED;
        Class970.a(d12, d13, d14 * (double)f13, 1.5, color, false, 1.0f, 1.0f);
        String string2 = new Class998(1).b(f10 + f12);
        string2 = string2.replace(".0", "") + " hp";
        if (f12 > 0.0f) {
            f12 = Math.min(10.0f, f12);
            d7 = Math.max(d12, d12 + d14 * (double)f13 - 2.0);
            d6 = d12 + d14;
            d5 = d12 + d14 * (double)f13;
            d4 = 10.0f * (f12 / 2.0f);
            d3 = d6 - (d5 - 2.0 + d4);
            if (d3 < 0.0) {
                d7 -= Math.abs(d3);
            }
            Class970.a(d7 - 0.5, d13, d4 + 1.0, 1.5, new Color(80, 80, 80, 100), true, 1.0f, 1.0f, 8.0f, new Color(50, 50, 50, 200));
            Class970.a(d7, d13, d4, 1.5, this.field_0, true, 1.0f, 1.0f);
        }
        d7 = class859.a(string2);
        d6 = this.d() + this.e() - 5.0 - class859.b(string2) - 1.0;
        d5 = d6 - 20.0;
        d4 = d10 + 5.0 + d7 + 4.0;
        Class917.a(new Color(this.I().getRed(), this.I().getGreen(), this.I().getBlue(), 0), this.I(), d6, d4, d6, this.c(), d5, this.c(), d5, d4);
        d3 = this.d() + this.e() - d6;
        Class970.c(d6, this.c(), d3 - 2.0, 5.0 + d7 + 4.0, this.I());
        class859.a(string2, this.d() + this.e() - 5.0 - class859.b(string2), d10 + 5.0, Class1370.b.field_20);
        Object[] objectArray = null;
        Class424 class424 = null;
        if (class390 != null && class390.a(Class15.field_3)) {
            Class356 class356 = new Class356(class390.a());
            objectArray = class356.aU().g();
            class424 = class356.a_();
        }
        int n = 0;
        Class424[] class424Array = new Class424[5];
        double d15 = 0.0;
        double d16 = (this.e() - (d12 - this.d()) - 5.0 - 5.0) / 5.0;
        Class970.a(d12 + d15, d10 + 22.0, d16, d16, Class1370.b.field_14);
        if (class424 != null && class424.d()) {
            class424Array[n++] = class424;
        }
        d15 += d16 + 1.0;
        for (int i = 3; i >= 0; --i) {
            Object object;
            if (objectArray != null && (object = objectArray[i]) != null) {
                class424Array[n] = new Class424(object);
            }
            ++n;
            Class970.a(d12 + d15, d10 + 22.0, d16, d16, Class1370.b.field_14);
            d15 += d16 + 1.0;
        }
        d15 = 0.0;
        Class424[] class424Array2 = class424Array;
        int n6 = class424Array2.length;
        int n10 = 0;
        while (n10 < n6) {
            Class424 class4242 = class424Array2[n10];
            if (class4242 != null) {
                Class970.a(class4242, 0.7, d12 + d15 + 1.0, d10 + 23.0, true);
            }
            d15 += d16 + 1.0;
            ++n10;
        }
        return;
    }

    private void method_1() {
        Object object;
        Object object2;
        Class390 class390;
        if (Class336.k().e() || Class336.t().e()) {
            this.field_2 = null;
            return;
        }
        if (this.field_2 != null && !Class336.t().k().contains(this.field_2.a())) {
            this.field_2 = null;
        }
        if ((class390 = this.field_2) == null && Class1078.al().field_0.u().booleanValue() && ((Class281)(object2 = Class336.I())).d() && ((Class507)object2).h().d() && ((Class281)(object = ((Class507)object2).h())).a(Class15.field_15)) {
            class390 = new Class390(((Class281)object).a());
        }
        if ((object2 = Class336.x().a()) != null && object2.equals(Class4.getGuiObject())) {
            class390 = null;
        } else if (class390 == null) {
            return;
        }
        object = "Target name";
        float f10 = 14.0f;
        float f11 = 20.0f;
        float f12 = 2.0f;
        if (class390 != null) {
            object = class390.S();
            f10 = class390.a(Class15.field_3) ? Class938.field_6.H().b(Class1515.class).b(new Class356(class390.a())) : class390.aD();
            f11 = class390.at();
            f12 = class390.aR();
        }
        this.method_0(class390, (String)object, f10, f11, f12);
    }

    @Override
    public void j() {
        Class1501 class1501;
        Class1462 class1462;
        Class494 class494 = Class336.t();
        if (this.field_1 == null || class494.d() && !class494.a().equals(this.field_1)) {
            this.field_2 = null;
            this.field_1 = Class336.t().a();
        }
        if (Class336.k().e() || class494.e()) {
            this.field_2 = null;
            return;
        }
        if (this.field_2 != null && !Class336.t().k().contains(this.field_2.a())) {
            this.field_2 = null;
        }
        if (this.field_2 != null) {
            double d3 = this.field_2.z() - this.field_2.T();
            double d4 = this.field_2.l() - this.field_2.R();
            double d5 = this.field_2.g() - this.field_2.X();
            double d6 = Math.max(Class193.e(16900.0 + d4 * d4 + d5 * d5), Class336.k().a(this.field_2));
            if (!Class336.t().k().contains(this.field_2.a()) || d6 > 10.0 || this.field_3.a(3000L)) {
                this.field_2 = null;
            }
        }
        if ((class1462 = Class938.field_6.H().b(Class1462.class)).S() != null) {
            this.field_2 = class1462.S();
            this.field_3.d();
        }
        if (this.field_2 == null && (class1501 = Class938.field_6.H().b(Class1501.class)).S() != null) {
            this.field_2 = class1501.S();
            this.field_3.d();
        }
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 40.0;
    }
}

