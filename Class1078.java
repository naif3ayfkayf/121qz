/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import manthe.Class1025;
import manthe.Class133;
import manthe.Class1462;
import manthe.Class15;
import manthe.Class1515;
import manthe.Class1516;
import manthe.Class193;
import manthe.Class28;
import manthe.Class311;
import manthe.Class336;
import manthe.Class347;
import manthe.Class349;
import manthe.Class356;
import manthe.Class364;
import manthe.Class390;
import manthe.Class397;
import manthe.Class404;
import manthe.Class424;
import manthe.Class494;
import manthe.Class507;
import manthe.Class735;
import manthe.Class859;
import manthe.Class917;
import manthe.Class938;
import manthe.Class945;
import manthe.Class998;
import org.lwjgl.opengl.GL11;

public class Class1078
extends Class1025 {
    public final Class133 field_0 = Class133.a((Object)this, "Show Hovered", false, "Show information on a hovered entity if not attacking.");
    private Object field_1;
    private Class390 field_2;
    private final Class28 field_3 = new Class28();
    private static Class1078 field_4;

    public Class1078() {
        super("Target Info", true);
        this.ah().add((Class945)this.field_0.c());
        this.c(123.0);
        this.b(21.0);
        this.o(false);
        this.l(false);
        this.f(false);
        field_4 = this;
    }

    @Override
    public void W() {
        Class1462 class1462;
        super.W();
        Class494 class494 = Class336.t();
        if (this.field_1 == null || class494.d() && !class494.a().equals(this.field_1)) {
            this.field_2 = null;
            this.field_1 = Class336.t().a();
        }
        if (!this.ai() || this.z() || !this.e()) {
            this.field_2 = null;
            return;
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
    }

    @Override
    public void c() {
        super.c();
        this.c(123.0);
        this.b(20.0);
    }

    @Override
    public void c(boolean bl) {
        Class404 class404;
        Class507 class507;
        Class390 class390;
        super.c(bl);
        this.b(Class938.field_6.t().field_27.K());
        if (this.z() || !this.e()) {
            return;
        }
        if (Class336.k().e() || Class336.t().e()) {
            this.field_2 = null;
            return;
        }
        if (this.field_2 != null && !Class336.t().k().contains(this.field_2.a())) {
            this.field_2 = null;
        }
        if ((class390 = this.field_2) == null && this.field_0.u().booleanValue() && (class507 = Class336.I()).d() && class507.h().d() && (class404 = class507.h()).a(Class15.field_15)) {
            class390 = new Class390(class404.a());
        }
        if (bl && class390 == null) {
            return;
        }
        double d3 = this.aj().t();
        double d4 = this.aj().k();
        Class859 class859 = Class938.field_6.a(1.0);
        Class859 class8592 = Class938.field_6.a(0.7);
        Class917.a(d3, d4, d3 + this.q(), d4 + 37.0, bl ? new Color(30, 30, 30, 191) : new Color(30, 30, 30, 240));
        Class917.a(d3 + 2.5, d4 + 2.5, d3 + 34.5, d4 + 34.5, 0.5, new Color(60, 60, 60, 127), new Color(180, 180, 180, 127));
        if (class390 != null) {
            GL11.glPushMatrix();
            GL11.glTranslated((double)(d3 + 3.0 + 16.0), (double)(d4 + 3.0 + 30.0), 0.0);
            Class347.f();
            Class917.a(d3 + 3.0, d4 + 4.0, 31.0, 31.0);
            Class311.a(0, 0, 14, -100.0f, 0.0f, class390);
            GL11.glDisable(3089);
            Class347.r();
            GL11.glPopMatrix();
        }
        String string = class390 == null ? "Target Name" : class390.S();
        class859.a(string, d3 + 36.5, d4 + 2.5, -1);
        Class917.a(d3 + 36.5, d4 + 12.0, d3 + 36.5 + 50.0, d4 + 16.0, 0.5, new Color(60, 60, 60, 127), new Color(180, 180, 180, 127));
        float f10 = 0.0f;
        if (class390 != null) {
            f10 = class390.a(Class15.field_3) ? Class938.field_6.H().b(Class1515.class).b(new Class356(class390.a())) : class390.aD();
        }
        float f11 = class390 == null ? 12.0f : f10;
        float f12 = class390 == null ? 20.0f : class390.at();
        float f13 = class390 == null ? 4.0f : class390.aR();
        float f14 = f11 / Math.max(f12 + f13, 1.0f);
        float f15 = f11 / Math.max(f12, 1.0f);
        Color color = f11 > 0.0f ? Class917.a(f15, true) : Color.RED;
        Class917.a(d3 + 37.0, d4 + 12.6, d3 + 37.0 + (double)(49.0f * f14), d4 + 15.5, color);
        if (f13 > 0.0f) {
            double d5 = 49.0f * (f13 / (f12 + f13));
            Class917.a(d3 + 37.0 + (double)(49.0f * f14), d4 + 12.6, d3 + 37.0 + (double)(49.0f * f14) + d5, d4 + 15.5, -2130728448);
        }
        String string2 = new Class998(1).b(f11 + f13);
        string2 = string2.replace(".0", "");
        GL11.glPushMatrix();
        GL11.glTranslated((double)(d3 + 88.0), (double)(d4 + 12.0), 0.0);
        if (!Class1516.ag()) {
            GL11.glScalef(0.5f, 0.5f, 0.5f);
        }
        class8592.a(string2 + " hp", 0.0, 0.0, -1);
        if (!Class1516.ag()) {
            GL11.glScalef(2.0f, 2.0f, 2.0f);
        }
        GL11.glPopMatrix();
        if (class390 == null) {
            int n = 0;
            for (int i = 0; i < 5; ++i) {
                Class917.a(d3 + 36.5 + (double)n, d4 + 18.5, d3 + 52.5 + (double)n, d4 + 34.5, 0.5, new Color(60, 60, 60, 127), new Color(180, 180, 180, 127));
                n += 17;
            }
        }
        if (class390 != null && class390.a(Class15.field_3)) {
            int n;
            Class356 class356 = new Class356(class390.a());
            ArrayList<Class424> arrayList = new ArrayList<Class424>();
            for (n = 3; n >= 0; --n) {
                Iterator iterator = class356.aU().g()[n];
                if (iterator == null) continue;
                arrayList.add(new Class424(iterator));
            }
            if (class356.a_().d()) {
                arrayList.add(class356.a_());
            }
            if (arrayList.size() < 1) {
                return;
            }
            n = 0;
            for (Class424 class424 : arrayList) {
                Class917.a(d3 + 36.5 + (double)n, d4 + 18.5, d3 + 52.5 + (double)n, d4 + 34.5, 0.5, new Color(60, 60, 60, 127), new Color(180, 180, 180, 127));
                this.method_0(d3 + 36.5 + (double)n, d4 + 18.5, class424);
                n += 17;
            }
        }
    }

    public void a(Class735 class735) {
        if (this.z() || !this.e() || !this.ai()) {
            this.field_2 = null;
            return;
        }
        if (class735.getTarget().a(Class15.field_15) && !class735.getTarget().a(Class15.field_176)) {
            this.field_2 = new Class390(class735.getTarget().a());
            this.field_3.d();
        }
    }

    private void method_0(double d3, double d4, Class424 class424) {
        GL11.glPushMatrix();
        Class364 class364 = Class336.J();
        float f10 = class364.g();
        class364.a(0.0f);
        GL11.glTranslated((double)d3, (double)d4, 0.0);
        class364.a(Class336.m(), Class336.l(), class424, 0, 0);
        class364.b(Class336.m(), Class336.l(), class424, 0, 0);
        class364.a(f10);
        double d5 = 0.0;
        if (class424.k().a(Class15.field_43)) {
            int n = Class397.a(Class349.f().l(), class424);
            int n6 = Class397.a(Class349.g().l(), class424);
            int n10 = Class397.a(Class349.v().l(), class424);
            int n11 = Class397.a(Class349.r().l(), class424);
            if (n > 0) {
                Class1078.a("Sh" + Class1078.a(n) + n, 0.0, d5);
                d5 += 4.5;
            }
            if (n6 > 0) {
                Class1078.a("Fir" + Class1078.a(n6) + n6, 0.0, d5);
                d5 += 4.5;
            }
            if (n10 > 0) {
                Class1078.a("Kb" + Class1078.a(n10) + n10, 0.0, d5);
                d5 += 4.5;
            }
            if (n11 > 0) {
                Class1078.a("Unb" + Class1078.a(n11) + n11, 0.0, d5);
            }
        } else if (class424.k().a(Class15.field_104)) {
            int n = Class397.a(Class349.m().l(), class424);
            int n12 = Class397.a(Class349.h().l(), class424);
            int n13 = Class397.a(Class349.r().l(), class424);
            if (n > 0) {
                Class1078.a("P" + Class1078.a(n) + n, 0.0, d5);
                d5 += 4.5;
            }
            if (n12 > 0) {
                Class1078.a("Th" + Class1078.a(n12) + n12, 0.0, d5);
                d5 += 4.5;
            }
            if (n13 > 0) {
                Class1078.a("Unb" + Class1078.a(n13) + n13, 0.0, d5);
            }
        } else if (class424.k().a(Class15.field_115)) {
            int n = Class397.a(Class349.t().l(), class424);
            int n14 = Class397.a(Class349.p().l(), class424);
            int n15 = Class397.a(Class349.u().l(), class424);
            if (n > 0) {
                Class1078.a("Pow" + Class1078.a(n) + n, 0.0, d5);
                d5 += 4.5;
            }
            if (n14 > 0) {
                Class1078.a("Pun" + Class1078.a(n14) + n14, 0.0, d5);
                d5 += 4.5;
            }
            if (n15 > 0) {
                Class1078.a("Fir" + Class1078.a(n15) + n15, 0.0, d5);
            }
        }
        Class347.l();
        GL11.glPopMatrix();
    }

    public static void a(String string, double d3, double d4) {
        Class859 class859 = Class938.field_6.a(1.3);
        GL11.glPushMatrix();
        GL11.glTranslated((double)d3, (double)d4, 150.0);
        GL11.glScalef(0.5f, 0.5f, 0.5f);
        class859.c(string, -1.0, 0.0, -16777216, false);
        class859.c(string, 1.0, 0.0, -16777216, false);
        class859.c(string, 0.0, -1.0, -16777216, false);
        class859.c(string, 0.0, 1.0, -16777216, false);
        class859.c(string, 0.0, 0.0, -1);
        if (Class1516.ag()) {
            class859.c(string, 0.0, 0.0, -1);
        }
        GL11.glScalef(2.0f, 2.0f, 2.0f);
        GL11.glPopMatrix();
    }

    public static String a(int n) {
        switch (n) {
            case 1: {
                return "\u00a7f";
            }
            case 2: {
                return "\u00a7a";
            }
            case 3: {
                return "\u00a73";
            }
            case 4: {
                return "\u00a74";
            }
            case 5: {
                return "\u00a76";
            }
        }
        return "\u00a7f";
    }

    private Color method_1(float[] fArray, Color[] colorArray, float f10) {
        Color color = Color.RED;
        if (fArray != null && colorArray != null && fArray.length == colorArray.length) {
            int[] nArray = this.method_2(fArray, f10);
            float[] fArray2 = new float[]{fArray[nArray[0]], fArray[nArray[1]]};
            Color[] colorArray2 = new Color[]{colorArray[nArray[0]], colorArray[nArray[1]]};
            float f11 = fArray2[1] - fArray2[0];
            float f12 = f10 - fArray2[0];
            float f13 = f12 / f11;
            color = this.method_3(colorArray2[0], colorArray2[1], 1.0f - f13);
        }
        return color;
    }

    private int[] method_2(float[] fArray, float f10) {
        int n;
        int[] nArray = new int[2];
        for (n = 0; n < fArray.length && fArray[n] <= f10; ++n) {
        }
        if (n >= fArray.length) {
            n = fArray.length - 1;
        }
        nArray[0] = n - 1;
        nArray[1] = n;
        return nArray;
    }

    private Color method_3(Color color, Color color2, double d3) {
        Color color3;
        float f10 = (float)d3;
        float f11 = 1.0f - f10;
        float[] fArray = new float[3];
        float[] fArray2 = new float[3];
        color.getColorComponents(fArray);
        color2.getColorComponents(fArray2);
        float f12 = fArray[0] * f10 + fArray2[0] * f11;
        float f13 = fArray[1] * f10 + fArray2[1] * f11;
        float f14 = fArray[2] * f10 + fArray2[2] * f11;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        } else if (f12 > 255.0f) {
            f12 = 255.0f;
        }
        if (f13 < 0.0f) {
            f13 = 0.0f;
        } else if (f13 > 255.0f) {
            f13 = 255.0f;
        }
        if (f14 < 0.0f) {
            f14 = 0.0f;
        } else if (f14 > 255.0f) {
            f14 = 255.0f;
        }
        try {
            color3 = new Color(f12, f13, f14);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return Color.RED;
        }
        return color3;
    }

    public static Class1078 al() {
        return field_4;
    }
}

