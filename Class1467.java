/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import manthe.Class106;
import manthe.Class1240;
import manthe.Class133;
import manthe.Class135;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class169;
import manthe.Class243;
import manthe.Class255;
import manthe.Class309;
import manthe.Class315;
import manthe.Class336;
import manthe.Class347;
import manthe.Class352;
import manthe.Class363;
import manthe.Class388;
import manthe.Class404;
import manthe.Class424;
import manthe.Class740;
import manthe.Class744;
import manthe.Class755;
import manthe.Class773;
import manthe.Class917;
import org.lwjgl.opengl.GL11;

public class Class1467
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Distance", false, "Shows the distance of the item.");
    private final Class133 field_1 = Class133.a((Object)this, "Group Items", false, "Groups items into easier to read tags.");
    private final Class133 field_2 = Class133.a((Object)this, "Auto Scale", true, "Automatically scales up tags\nthe further the distance.");
    private final Class133 field_3 = Class133.a((Object)this, "Whitelist Only", false, "Only renders whitelisted items.");
    private final Class135 field_4 = Class135.a((Object)this, "itemesp-alloweditems", "Allowed Items", Class135.field_0, Collections.emptyList());
    private final Class137 field_5 = Class137.a((Object)this, "Scale", "#.#", "", 0.1, 1.0, 1.5, 0.1);
    private final Color field_6 = new Color(20, 20, 20, 64);
    private final List<Class1240> field_7 = new ArrayList<Class1240>();

    public Class1467() {
        super("ItemESP", 48779, Class106.field_3, "Renders tags on dropped items.");
        this.field_1.a(new Class243(this));
        this.field_3.a(new Class169[]{this.field_4});
        this.a(this.field_0, this.field_1, this.field_2, this.field_5, this.field_3, this.field_4);
    }

    @Override
    public void a(Class740 class740) {
        Class315 class315 = class740.getGuiScreen();
        if (class315.a(Class15.field_261) || class315.a(Class15.field_259) || class315.a(Class15.field_260)) {
            for (Class1240 class1240 : this.field_7) {
                class1240.a();
            }
            this.field_7.clear();
        }
    }

    @Override
    public void a(Class744 class744) {
        super.a(class744);
    }

    @Override
    public void a(Class755 class755) {
        Class1240 class1240;
        if (class755.c()) {
            return;
        }
        if (Class336.k().e() || Class336.t().e()) {
            Iterator<Class1240> iterator = this.field_7.iterator();
            while (true) {
                if (!iterator.hasNext()) {
                    this.field_7.clear();
                    return;
                }
                Class1240 class12402 = iterator.next();
                class12402.a();
            }
        }
        List list = Class336.t().k();
        Iterator<Class1240> iterator = this.field_7.iterator();
        while (iterator.hasNext()) {
            class1240 = iterator.next();
            class1240.a(list);
            if (!class1240.d()) continue;
            iterator.remove();
        }
        iterator = list.iterator();
        while (iterator.hasNext()) {
            Object object;
            class1240 = iterator.next();
            Class404 class404 = new Class404(class1240);
            if (!class404.a(Class15.field_23)) continue;
            Class352 class352 = new Class352(class404);
            if (this.field_3.u().booleanValue() && !this.field_4.a(class352.at())) continue;
            Class1240 class12403 = null;
            Class1240 class12404 = null;
            for (Class1240 class12405 : this.field_7) {
                Class352 class3522;
                if (class12405.a(class1240)) {
                    class12404 = class12405;
                    continue;
                }
                if (!this.field_1.u().booleanValue() || !((double)class352.a(class3522 = new Class352(class12405.c())) <= 3.0) || class12403 != null && Class1240.method_1(class12405).size() < Class1240.method_1(class12403).size()) continue;
                class12403 = class12405;
            }
            if (class12403 != null) {
                if (class12404 == null) {
                    class12403.b(class352);
                    class12403.e();
                    return;
                }
                object = Class1240.method_2(class12404).iterator();
                while (true) {
                    if (!object.hasNext()) {
                        class12404.a();
                        this.field_7.remove(class12404);
                        return;
                    }
                    class12403.b(new Class352(object.next()));
                    object.remove();
                }
            }
            if (class12404 != null) continue;
            object = new Class1240(this, class352);
            this.field_7.add((Class1240)object);
        }
        return;
    }

    @Override
    public void a(Class773 class773) {
        if (Class336.t().e()) {
            return;
        }
        double d3 = Class336.r().m();
        double d4 = Class336.r().n();
        double d5 = Class336.r().j();
        Class363 class363 = Class336.k();
        Iterator<Class1240> iterator = this.field_7.iterator();
        while (iterator.hasNext()) {
            Class1240 class1240 = iterator.next();
            Object object = class1240.c();
            if (object == null) continue;
            Class352 class352 = new Class352(object);
            double d6 = class352.T() + (class352.z() - class352.T()) * (double)class773.getTicks() - 130.0;
            double d7 = class352.R() + (class352.l() - class352.R()) * (double)class773.getTicks() - d4;
            double d8 = class352.X() + (class352.g() - class352.X()) * (double)class773.getTicks() - d5;
            GL11.glPushMatrix();
            this.method_0(class363, class1240, d6, d7, d8);
            GL11.glPopMatrix();
        }
        return;
    }

    private void method_0(Class363 class363, Class1240 class1240, double d3, double d4, double d5) {
        Object object;
        int n;
        Class352 class352 = new Class352(class1240.c());
        List<Class424> list = class1240.b();
        int n6 = 0;
        String[] stringArray = new String[list.size()];
        Class309 class309 = Class336.m();
        for (n = 0; n < list.size(); ++n) {
            object = list.get(n);
            String string = ((Class424)object).j();
            if (this.field_0.u().booleanValue() && n == 0) {
                string = Class255.field_3 + "a[" + Class255.field_3 + "f" + (int)class363.a(class352) + Class255.field_3 + "a]" + Class255.field_3 + "r " + string;
            }
            if (((Class424)object).h() > 1 && ((Class424)object).n() > 1) {
                string = string + Class255.field_3 + "r x" + ((Class424)object).n();
            }
            n6 = Math.max(class309.c(string) / 2, n6);
            stringArray[n] = string;
        }
        Class336.M().a(1.0);
        n = 0xFFFFFF;
        object = this.field_6;
        float f10 = (float)(0.03333335 * this.field_5.a());
        if (this.field_2.u().booleanValue()) {
            float f11 = class363.a(class352);
            float f12 = f11 / 5.0f <= 2.0f ? 2.0f : f11 / 5.0f;
            f10 = (float)(0.01666666753590107 * ((double)f12 * this.field_5.a()));
        }
        GL11.glPushMatrix();
        Class388.f();
        GL11.glTranslated((double)(d3 + 0.0), (double)(d4 + 0.25 + 0.5), (double)d5);
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        if (Class336.s().i() == 2) {
            GL11.glRotatef((float)(-Class336.r().i()), 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)Class336.r().g(), -1.0f, 0.0f, 0.0f);
        } else {
            GL11.glRotatef((float)(-Class336.r().i()), 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)Class336.r().g(), 1.0f, 0.0f, 0.0f);
        }
        GL11.glScalef((float)(-f10), (float)(-f10), (float)f10);
        Class347.l();
        Class347.a(false);
        Class347.u();
        Class347.r();
        Class347.a(770, 771, 1, 0);
        int n10 = class309.f();
        int n11 = n6;
        int n12 = -(n10 * stringArray.length - 1);
        Class347.l();
        Class917.a((double)(-n11) - 2.0, (double)n12, (double)n11 + 2.0, 2.0, (Color)object);
        Class347.p();
        GL11.glColor3f(1.0f, 1.0f, 1.0f);
        int n13 = 0;
        while (true) {
            if (n13 >= stringArray.length) {
                Class347.n();
                Class347.g();
                Class347.a(true);
                Class347.n();
                Class347.f();
                Class347.a(1.0f, 1.0f, 1.0f, 1.0f);
                Class388.h();
                GL11.glPopMatrix();
                Class336.M().b(1.0);
                return;
            }
            int n14 = class309.c(stringArray[n13]) / 2;
            int n15 = -(class309.b(stringArray[n13]) - 1);
            class309.c(stringArray[n13], (double)(-n14), (double)(n15 + 2 - n10 * n13), n);
            ++n13;
        }
    }

    static List method_1(Class1467 class1467) {
        return class1467.field_7;
    }
}

