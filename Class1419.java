/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import manthe.Class1405;
import manthe.Class1438;
import manthe.Class1461;
import manthe.Class15;
import manthe.Class1515;
import manthe.Class204;
import manthe.Class281;
import manthe.Class282;
import manthe.Class336;
import manthe.Class347;
import manthe.Class356;
import manthe.Class390;
import manthe.Class404;
import manthe.Class433;
import manthe.Class505;
import manthe.Class726;
import manthe.Class850;
import manthe.Class859;
import manthe.Class917;
import manthe.Class938;
import org.lwjgl.opengl.GL11;

public class Class1419
extends Class1438 {
    private final Class1461 field_0 = (Class1461)this.S();
    private final List<Class850> field_1 = new ArrayList<Class850>();
    private static Class281[] field_2;

    public Class1419(Class1405 class1405, String string) {
        super(class1405, string);
    }

    @Override
    public void a(Class726 class726) {
        if (Class336.t().e()) {
            return;
        }
        Class404 class404 = class726.getEntity();
        double d3 = class726.getX();
        double d4 = class726.getY();
        double d5 = class726.getZ();
        Color color = this.field_0.a(class404.a());
        if (color == null) {
            return;
        }
        float f10 = class404.r();
        Class433 class433 = class404.s().d(f10, f10, f10);
        Class433 class4332 = Class433.a(class433.f() - class404.z(), class433.l() - class404.l(), class433.j() - class404.g(), class433.h() - class404.z(), class433.g() - class404.l(), class433.i() - class404.g());
        Class850 class850 = new Class850(this, d3, d4, d5, class4332, class404, color);
        if (Class850.method_0(class850)) {
            this.field_1.add(class850);
            if (this.field_0.field_18.u().booleanValue()) {
                class726.a(true);
            }
        }
    }

    @Override
    public void t() {
        Class859 class859 = Class938.field_6.a(0.9, true);
        GL11.glPushMatrix();
        Class282 class282 = Class282.a(new Class336(), Class336.F(), Class336.H());
        int n = class282.f();
        float f10 = (float)(n == 5 ? 0.4 : (n == 4 ? 0.5 : (n == 3 ? 0.66666 : (n == 2 ? 1.0 : (n == 1 ? 2.0 : (n == 0 ? 0.5 : 1.0))))));
        GL11.glScalef((float)f10, (float)f10, (float)f10);
        float f11 = Class505.f();
        boolean bl = GL11.glIsEnabled(3042);
        for (Class850 class850 : this.field_1) {
            boolean bl2;
            float f12 = Class336.H();
            double d3 = Class850.method_1(class850) / (double)class282.f() / (double)f10 / (double)f11;
            double d4 = Class850.method_2(class850) / (double)class282.f() / (double)f10 / (double)f11;
            double d5 = ((double)f12 - Class850.method_3(class850) / (double)f11) / (double)class282.f() / (double)f10;
            double d6 = ((double)f12 - Class850.method_4(class850) / (double)f11) / (double)class282.f() / (double)f10;
            Class347.j();
            GL11.glLineWidth(1.0f);
            Class347.r();
            String string = Class850.method_5(class850).S();
            boolean bl3 = Class938.field_6.N().c(string);
            boolean bl4 = Class938.field_6.b().a(string);
            boolean bl5 = bl2 = bl4 || bl3;
            if (this.field_0.field_16.u().booleanValue() && (!this.field_0.field_11.u().booleanValue() || bl2)) {
                GL11.glColor4d(0.0, 0.0, 0.0, 0.4);
                GL11.glBegin(2);
                GL11.glVertex2d((double)d3, (double)d5);
                GL11.glVertex2d((double)d4, (double)d5);
                GL11.glVertex2d((double)d4, (double)d6);
                GL11.glVertex2d((double)d3, (double)d6);
                GL11.glEnd();
                GL11.glBegin(2);
                GL11.glVertex2d((double)(d3 + 1.0), (double)(d5 + 1.0));
                GL11.glVertex2d((double)(d4 - 1.0), (double)(d5 + 1.0));
                GL11.glVertex2d((double)(d4 - 1.0), (double)(d6 - 1.0));
                GL11.glVertex2d((double)(d3 + 1.0), (double)(d6 - 1.0));
                GL11.glEnd();
                Class347.f();
                Class917.a(Class850.method_6(class850));
                GL11.glBegin(2);
                GL11.glVertex2d((double)(d3 + 0.5), (double)(d5 + 0.5));
                GL11.glVertex2d((double)(d4 - 0.5), (double)(d5 + 0.5));
                GL11.glVertex2d((double)(d4 - 0.5), (double)(d6 - 0.5));
                GL11.glVertex2d((double)(d3 + 0.5), (double)(d6 - 0.5));
                GL11.glEnd();
            }
            if (Class850.method_5(class850).a(Class15.field_15)) {
                float f13;
                Class390 class390 = new Class390(Class850.method_5(class850).a());
                float f14 = f13 = class390.a(Class15.field_3) ? Class938.field_6.H().b(Class1515.class).b(new Class356(class390.a())) : class390.aD();
                if (this.field_0.field_17.u().booleanValue() && f13 >= 0.0f && class390.at() >= 0.0f) {
                    double d7 = Math.min(1.0f, f13 / class390.at());
                    Class347.r();
                    GL11.glColor4d(0.0, 0.0, 0.0, 0.4);
                    GL11.glBegin(7);
                    GL11.glVertex2d((double)(d3 - 2.0), (double)(d6 - 0.5));
                    GL11.glVertex2d((double)(d3 - 2.0), (double)(d5 + 0.5));
                    GL11.glVertex2d((double)(d3 - 4.0), (double)(d5 + 0.5));
                    GL11.glVertex2d((double)(d3 - 4.0), (double)(d6 - 0.5));
                    GL11.glEnd();
                    double d8 = d6 - d5 - 1.0;
                    double d10 = d5 + d8 * d7;
                    if (d7 >= 0.9) {
                        GL11.glColor4d(0.0, 1.0, 0.0, 1.0);
                    } else if (d7 >= 0.75) {
                        GL11.glColor4d(0.9, 1.0, 0.0, 1.0);
                    } else if (d7 >= 0.5) {
                        GL11.glColor4d(1.0, 1.0, 0.0, 1.0);
                    } else if (d7 >= 0.25) {
                        GL11.glColor4d(1.0, 0.5, 0.0, 1.0);
                    } else if (d7 >= 0.0) {
                        GL11.glColor4d(1.0, 0.0, 0.0, 1.0);
                    }
                    GL11.glBegin(7);
                    GL11.glVertex2d((double)(d3 - 2.5), (double)d10);
                    GL11.glVertex2d((double)(d3 - 2.5), (double)(d5 + 1.0));
                    GL11.glVertex2d((double)(d3 - 3.5), (double)(d5 + 1.0));
                    GL11.glVertex2d((double)(d3 - 3.5), (double)d10);
                    GL11.glEnd();
                }
                if (this.field_0.field_18.u().booleanValue()) {
                    Object object;
                    String string2;
                    String string3 = string2 = this.field_0.field_19.u() == false || bl2 ? class390.S() : class390.h().f();
                    if (this.field_0.field_19.u().booleanValue()) {
                        string2 = string2.replaceAll("[^\u00a7^\\x00-\\x7F]", "");
                    }
                    if (bl3 && (object = Class938.field_6.N().b(class390.S())) != null) {
                        string2 = ((Class204)object).b();
                    }
                    if (this.field_0.field_20.u().booleanValue()) {
                        object = bl2 ? Class850.method_6(class850) : new Color(0, 0, 0, 95);
                        Class347.j();
                        Class917.a(d4 + (d3 - d4) / 2.0 - class859.b(string2, false) / 2.0 - 1.5, d5 - 10.0, d4 + (d3 - d4) / 2.0 + class859.b(string2, false) / 2.0 + 1.5, d5 - 1.0, 0.5, (Color)object, new Color(0, 0, 0, 102));
                        Class347.p();
                    }
                    class859.b(string2, d4 + (d3 - d4) / 2.0 - class859.b(string2, false) / 2.0, d5 - 8.0, bl2 ? -1 : Class850.method_6(class850).getRGB(), false);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                }
            }
            GL11.glDisable(2848);
            Class347.p();
        }
        if (bl) {
            Class347.r();
        } else {
            Class347.f();
        }
        GL11.glPopMatrix();
        this.field_1.clear();
    }

    public static void a(Class281[] class281Array) {
        field_2 = class281Array;
    }

    public static Class281[] T() {
        return field_2;
    }

    static {
        if (Class1419.T() == null) {
            Class1419.a(new Class281[5]);
        }
    }
}

