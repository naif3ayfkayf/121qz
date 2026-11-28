/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import manthe.Class106;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1389;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class1514;
import manthe.Class1515;
import manthe.Class169;
import manthe.Class177;
import manthe.Class184;
import manthe.Class204;
import manthe.Class255;
import manthe.Class281;
import manthe.Class296;
import manthe.Class309;
import manthe.Class336;
import manthe.Class347;
import manthe.Class349;
import manthe.Class356;
import manthe.Class363;
import manthe.Class388;
import manthe.Class390;
import manthe.Class397;
import manthe.Class404;
import manthe.Class412;
import manthe.Class422;
import manthe.Class424;
import manthe.Class439;
import manthe.Class441;
import manthe.Class446;
import manthe.Class450;
import manthe.Class494;
import manthe.Class498;
import manthe.Class61;
import manthe.Class726;
import manthe.Class755;
import manthe.Class773;
import manthe.Class917;
import manthe.Class938;
import manthe.Class970;
import manthe.Class971;
import manthe.Class998;
import org.lwjgl.opengl.GL11;

public class Class1486
extends Class1405 {
    private final String field_0 = Class255.field_3 + "r";
    private final String field_1 = Class255.field_3 + "e=";
    private final String field_2 = Class255.field_3 + "c-";
    private final String field_3 = Class255.field_3 + "a+";
    private final Color field_4 = new Color(20, 20, 20, 128);
    private final Color field_5 = new Color(115, 0, 4, 128);
    private final Class133 field_6 = Class133.a((Object)this, "Ignore Invisibles", false, "Determines if we draw a nametag\nfor invisible entities");
    private final Class133 field_7 = Class133.a((Object)this, "Auto Scale", true, "Automatically scales up nametags\nthe further the distance.");
    private final Class133 field_8 = Class133.a((Object)this, "Hide bots", true, "Hides bots if you're using antibot");
    private final Class133 field_9 = Class133.a(this, "Render Players", true);
    private final Class133 field_10 = Class133.a(this, "Health", false);
    private final Class133 field_11 = Class133.a(this, "Distance", false);
    private final Class133 field_12 = Class133.a(this, "Equipment", false);
    private final Class133 field_13 = Class133.a(this, "Effects", false);
    private final Class137 field_14 = Class137.a(this, "Max Distance", "#", "m", 0.0, 0.0, 250.0, 1.0, "Maximum distance allowed to render.\nUse 0 to render at any distance.");
    private final Class133 field_15 = Class133.a((Object)this, "Strength Indicator", false, "Gives you an indicator of your enemies\npossible damage relative to yours.\n    " + Class255.field_3 + "a+ " + this.field_0 + "Enemy deals less damage than you\n    " + Class255.field_3 + "e= " + this.field_0 + "Enemy deals equal damage to you\n    " + Class255.field_3 + "c- " + this.field_0 + "Enemy deals more damage than you");
    private final Class133 field_16 = Class133.a((Object)this, "Calculate Effects", false, "Calculates potion effects to determine\ntotal possible damage. (Strength)");
    private final Class133 field_17 = Class133.a(this, "Render Animals", false);
    private final Class133 field_18 = Class133.a(this, "Health", false);
    private final Class133 field_19 = Class133.a(this, "Distance", false);
    private final Class133 field_20 = Class133.a(this, "Effects", false);
    private final Class137 field_21 = Class137.a(this, "Max Distance", "#", "m", 0.0, 0.0, 250.0, 1.0, "Maximum distance allowed to render.\nUse 0 to render at any distance.");
    private final Class133 field_22 = Class133.a(this, "Render Mobs", false);
    private final Class133 field_23 = Class133.a(this, "Health", false);
    private final Class133 field_24 = Class133.a(this, "Distance", false);
    private final Class133 field_25 = Class133.a(this, "Effects", false);
    private final Class137 field_26 = Class137.a(this, "Max Distance", "#", "m", 0.0, 0.0, 250.0, 1.0, "Maximum distance allowed to render.\nUse 0 to render at any distance.");
    private final Class137 field_27 = Class137.a((Object)this, "Scale", "#.#", "", 0.1, 1.0, 1.5, 0.1);
    private final Class137 field_28 = Class137.a(this, "Opacity", "#.#", "", 0.0, 1.0, 1.0);
    private final Class998 field_29 = new Class998(1);
    private final Class349[] field_30 = new Class349[]{Class349.m(), Class349.r(), Class349.f(), Class349.g(), Class349.s(), Class349.i(), Class349.t(), Class349.u(), Class349.p(), Class349.q(), Class349.o(), Class349.h(), Class349.v()};
    private final Class349[] field_31 = Class349.k();
    private final HashMap<Integer, Class424> field_32 = new HashMap();
    private Object field_33;

    public Class1486() {
        super("NameTags", -16711936, Class106.field_3, "Renders nametags on entities through walls.");
        this.field_9.a(this.field_10, this.field_11, this.field_13, this.field_14, this.field_12, this.field_15);
        this.field_17.a(this.field_18, this.field_19, this.field_20, this.field_21);
        this.field_22.a(this.field_23, this.field_24, this.field_25, this.field_26);
        this.field_15.a(new Class169[]{this.field_16});
        this.a(this.field_6, this.field_7, this.field_27, this.field_8, this.field_9, this.field_10, this.field_11, this.field_13, this.field_14, this.field_12, this.field_15, this.field_16, this.field_17, this.field_18, this.field_19, this.field_20, this.field_21, this.field_22, this.field_23, this.field_24, this.field_25, this.field_26);
    }

    @Override
    public void a(Class726 class726) {
        if (Class336.t().e()) {
            return;
        }
        Class363 class363 = Class336.k();
        Class404 class404 = class726.getEntity();
        if (!this.method_0(class404, Class336.t(), class363)) {
            return;
        }
        class726.a(true);
    }

    @Override
    public void a(Class755 class755) {
        block5: {
            Iterator iterator;
            Class494 class494;
            Class363 class363;
            block6: {
                block4: {
                    class363 = Class336.k();
                    class494 = Class336.t();
                    if (!class363.d() || !this.field_9.u().booleanValue() || !this.field_15.u().booleanValue()) break block4;
                    if (this.field_33 == null || class494.a() != this.field_33) {
                        this.field_32.clear();
                        this.field_33 = class494.a();
                    }
                    if (!class494.d()) break block5;
                    iterator = class494.l().iterator();
                    break block6;
                }
                if (this.field_32.isEmpty()) break block5;
                this.field_32.clear();
                break block5;
            }
            while (iterator.hasNext()) {
                Class424 class424;
                Class356 class356;
                Object e10 = iterator.next();
                Class404 class404 = new Class404(e10);
                if (!this.method_0(class404, class494, class363) || !class404.a(Class15.field_3) || !(class356 = new Class356(e10)).aG().d() || !(class424 = class356.aG()).k().a(Class15.field_43) && !class424.k().a(Class15.field_116)) continue;
                if (this.field_32.containsKey(class356.q())) {
                    if (this.method_7(class424) >= this.method_7(this.field_32.get(class356.q()))) {
                        this.field_32.put(class356.q(), class356.aG());
                    }
                    return;
                }
                this.field_32.put(class356.q(), class356.aG());
            }
        }
    }

    private boolean method_0(Class404 class404, Class498 class498, Class363 class363) {
        if (class498.e()) {
            return false;
        }
        if (Class15.field_176 != null && class404.a(Class15.field_176)) {
            return false;
        }
        if (class363.a().equals(class404.a())) {
            return false;
        }
        if (Class938.field_6.t().b(class404) && this.field_8.u().booleanValue()) {
            return false;
        }
        if (!class498.k().contains(class404.a())) {
            return false;
        }
        if (class404.e()) {
            return false;
        }
        if (!class404.a(Class15.field_15)) {
            return false;
        }
        if (this.field_6.u().booleanValue() && class404.ae()) {
            return false;
        }
        if (class404.a(Class15.field_3)) {
            if (!this.field_9.u().booleanValue()) {
                return false;
            }
            if (this.field_14.a() != 0.0 && (double)class363.a(class404) > this.field_14.a()) {
                return false;
            }
        }
        if (Class971.f(class404)) {
            if (!this.field_17.u().booleanValue()) {
                return false;
            }
            if (this.field_21.a() != 0.0 && (double)class363.a(class404) > this.field_21.a()) {
                return false;
            }
        }
        if (!Class971.d(class404)) {
            return true;
        }
        if (!this.field_22.u().booleanValue()) {
            return false;
        }
        return this.field_26.a() == 0.0 || !((double)class363.a(class404) > this.field_26.a());
    }

    void method_1(String string, int n, int n6, double d3, double d4) {
        int n10 = ((int)d4 & 0xFF) << 24 | 0xFFFFFF;
        double d5 = 1.0 / d3;
        GL11.glPushMatrix();
        boolean bl = GL11.glIsEnabled(2896);
        if (bl) {
            GL11.glDisable(2896);
        }
        GL11.glScaled((double)d3, (double)d3, (double)d3);
        Class336.m().d(string, (double)n, (double)n6, n10);
        GL11.glScaled((double)d5, (double)d5, (double)d5);
        if (bl) {
            GL11.glEnable(2896);
        }
        GL11.glPopMatrix();
    }

    private void method_2(Class424 class424, int n, int n6, double d3) {
        double d4;
        double d5;
        int n10;
        try {
            Class450 class450 = class424.l();
            if (class450.d()) {
                int n11 = 0;
                block2: for (int i = 0; i < class450.f(); ++i) {
                    Class349 class349;
                    short s = class450.a(i).a("id");
                    short s10 = class450.a(i).a("lvl");
                    if (s >= this.field_31.length - 1 || (class349 = this.field_31[s]).e()) continue;
                    for (Class349 class3492 : this.field_30) {
                        if (!class349.equals(class3492)) continue;
                        String string = class349.b(s10).substring(0, 1).toLowerCase();
                        string = s10 > 99 ? string + "99+" : string + s10;
                        double d6 = 0.7;
                        double d7 = 1.0 / d6;
                        this.method_1(string, (int)((double)n * d7), (int)((double)(-2 + (n6 + n11)) * d7), d6, d3);
                        n11 += 6;
                        continue block2;
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if ((n10 = class424.k().f()) > 0 && (d5 = 1.0 - (d4 = (double)class424.m() / (double)n10)) < 1.0) {
            int n12 = (int)Math.round(255.0 - d4 * 255.0);
            Class970.a(n + 2, n6 + 13, 13.0f, 2.0f, Color.BLACK);
            Class970.a(n + 2, n6 + 13, 12.0f, 1.0f, new Color((255 - n12) / 4, 64, 0, 255));
            Class970.c(n + 2, n6 + 13, 13.0 * d5, 1.0, Class917.a((float)d5));
        }
    }

    @Override
    public void a(Class773 class773) {
        Class404 class404;
        if (this.field_15.u().booleanValue() && (this.field_33 == null || Class336.t().a() != this.field_33)) {
            this.field_32.clear();
            this.field_33 = Class336.t().a();
        }
        Class363 class363 = Class336.k();
        Class494 class494 = Class336.t();
        double d3 = Class336.r().m();
        double d4 = Class336.r().n();
        double d5 = Class336.r().j();
        double d6 = class363.T() + (class363.z() - class363.T()) * (double)class773.getTicks() - d3;
        double d7 = class363.R() + (class363.l() - class363.R()) * (double)class773.getTicks() - d4;
        double d8 = class363.X() + (class363.g() - class363.X()) * (double)class773.getTicks() - d5;
        ArrayList<Class404> arrayList = new ArrayList<Class404>();
        for (Object object : class494.k()) {
            class404 = new Class404(object);
            if (!this.method_0(class404, class494, class363)) continue;
            arrayList.add(class404);
        }
        Collections.sort(arrayList, new Class61(this, class363));
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Object object;
            object = (Class404)iterator.next();
            if (!((Class281)object).a(Class15.field_15)) continue;
            GL11.glPushMatrix();
            class404 = new Class390(object);
            double d10 = class404.T() + (class404.z() - class404.T()) * (double)class773.getTicks() - d3;
            double d11 = class404.R() + (class404.l() - class404.R()) * (double)class773.getTicks() - d4;
            double d12 = class404.X() + (class404.g() - class404.X()) * (double)class773.getTicks() - d5;
            double d13 = Class971.a(d10, d11, d12, d6, d7, d8);
            try {
                if (((Class281)object).a(Class15.field_3) && this.field_9.u().booleanValue()) {
                    this.method_5(class363, (Class390)class404, d10, d11, d12, this.field_10.u(), this.field_11.u(), this.field_12.u(), this.field_15.u(), this.field_13.u(), d13);
                } else if (Class971.f((Class404)object) && this.field_17.u().booleanValue()) {
                    this.method_5(class363, (Class390)class404, d10, d11, d12, this.field_18.u(), this.field_19.u(), false, false, this.field_20.u(), d13);
                } else if (Class971.d((Class404)object) && this.field_22.u().booleanValue()) {
                    this.method_5(class363, (Class390)class404, d10, d11, d12, this.field_23.u(), this.field_24.u(), false, false, this.field_25.u(), d13);
                }
            }
            catch (Exception exception) {
                Class938.a(exception);
            }
            GL11.glPopMatrix();
        }
        return;
    }

    public void a(Class356 class356, double d3) {
        Object[] objectArray;
        Class336.M().a(1.0);
        double d4 = 1.1;
        double d5 = 1.0 / d4;
        GL11.glPushMatrix();
        GL11.glScaled((double)d4, (double)d4, (double)d4);
        int n = -5;
        int n6 = -26;
        for (Object object : objectArray = class356.aU().g()) {
            if (object == null) continue;
            n -= 10;
        }
        Class347.l();
        if (!class356.aG().e()) {
            n += 5;
            if (!class356.aG().k().e()) {
                Class177.a(class356.aG(), (float)n, (float)n6, 16, 16, 130.0f);
                this.method_2(class356.aG(), n, n6, 130.0);
            }
        }
        n += 5;
        int n10 = objectArray.length - 1;
        while (true) {
            if (n10 <= -1) {
                GL11.glScaled((double)d5, (double)d5, (double)d5);
                GL11.glPopMatrix();
                Class336.M().b(1.0);
                return;
            }
            Class424 class424 = new Class424(objectArray[n10]);
            if (!class424.e()) {
                Class424 class4242 = Class424.a(class424.k());
                Class177.a(class4242, (float)(n += 15), (float)n6, 16, 16, 130.0f);
                this.method_2(class424, n, n6, 130.0);
            }
            --n10;
        }
    }

    private void method_3(Class356 class356) {
        Object[] objectArray = class356.aU().g();
        if (!class356.aG().e()) {
            Class424 class424 = class356.aG();
            Class177.a(class424.k().h(), class424.m());
        }
        int n = objectArray.length - 1;
        while (n > -1) {
            Class424 class424 = new Class424(objectArray[n]);
            if (!class424.e()) {
                Class177.a(class424.k().h(), class424.m());
            }
            --n;
        }
        return;
    }

    private String method_4(Class363 class363, Class390 class390, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        String string = Class1389.a(class390);
        String string2 = Class255.field_3 + "a" + Class255.field_3 + "r" + string;
        Class336.M().a(1.0);
        boolean bl5 = class390.a(Class15.field_3);
        if (bl) {
            string2 = Class255.field_3 + "a[" + Class255.field_3 + "f" + (int)class363.a(class390) + Class255.field_3 + "a]" + Class255.field_3 + "r " + string2;
        }
        if (bl5) {
            double d3;
            float f10;
            double d4;
            double d5;
            Object object;
            Class204 class204 = Class938.field_6.N().b(class390.S());
            if (class204 != null) {
                string2 = class204.b();
                if (!Class938.field_6.N().field_4.u().booleanValue() && !Class938.field_6.N().field_4.u().booleanValue()) {
                    int n;
                    object = string.toCharArray();
                    for (int i = n = string.indexOf(string2); i > 0; --i) {
                        Object object2 = object[i];
                        if (object2 != 167) continue;
                        object2 = object[i + 1];
                        String string3 = new String(new char[]{(char)object2});
                        string2 = '\u00a7' + string3 + string2;
                        break;
                    }
                }
            }
            if (class390.a(Class15.field_3) && ((Class356)(object = new Class356(class390))).a8().g()) {
                string2 = Class255.field_3 + "a[C] " + Class255.field_3 + "r" + string2;
            }
            String string4 = (d5 = 100.0 * ((d4 = (double)((f10 = class390.a(Class15.field_3) ? Class938.field_6.H().b(Class1515.class).b(new Class356(class390.a())) : class390.aD()) / 2.0f)) / (d3 = (double)(class390.at() / 2.0f)))) > 75.0 ? "2" : (d5 > 50.0 ? "e" : (d5 > 25.0 ? "6" : "4"));
            String string5 = this.field_29.b(Math.floor((d4 + 0.25) / 0.5) * 0.5);
            if (bl2) {
                string2 = String.format("%s %s%s%s", string2, Class255.field_3, string4, string5);
            }
            if (bl4 && class390.aR() > 0.0f) {
                String string6 = this.field_29.b(Math.floor(((double)class390.aR() + 0.25) / 0.5) * 0.5);
                string2 = String.format("%s %s%s%s", string2, Class255.field_3, "6", string6);
            }
            if (bl3) {
                string2 = String.format("%s %s", string2, this.method_10(class363, class390));
            }
        }
        return string2;
    }

    private void method_5(Class363 class363, Class390 class390, double d3, double d4, double d5, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, double d6) {
        Object object;
        Object object2;
        Object object3;
        double d7 = this.field_28.a();
        if (class363.c(class390)) {
            d7 = 1.0;
        }
        Class309 class309 = Class336.m();
        boolean bl6 = class390.a(Class15.field_3);
        if (bl3 && class390.a(Class15.field_3)) {
            object3 = new Class356(class390);
            this.method_3((Class356)object3);
        }
        object3 = this.method_4(class363, class390, bl2, bl, bl4, bl5);
        Class184 class184 = new Class184(class390.af() ? this.field_5 : this.field_4);
        Class184 class1842 = new Class184(class184);
        int n = 0xFFFFFF;
        if ((Class938.field_6.t().a(class390) || Class938.field_6.N().a(class390)) && Class938.field_6.N().field_4.u().booleanValue()) {
            n = -12417292;
            class1842 = new Class184(36, 255, 255, (int)(64.0 * d7));
        }
        if (Class938.field_6.b().a(class390) && Class938.field_6.b().field_4.u().booleanValue()) {
            n = -12417292;
            class1842 = new Class184(255, 29, 29, (int)(128.0 * d7));
        }
        if (Class938.field_6.H().b(Class1514.class).a(class390)) {
            n = -59882;
        }
        if (class390.ae()) {
            n = 65530;
        }
        if (bl6 && (object2 = Class938.field_6.N().b(class390.S())) != null) {
            object3 = ((Class204)object2).b();
            if (Class938.field_6.N().field_4.u().booleanValue() && !Class938.field_6.N().field_4.u().booleanValue()) {
                n = Class938.field_6.N().field_5.s();
            }
        }
        class184.d((int)((double)class184.getAlpha() * d7));
        class1842.d((int)((double)class1842.getAlpha() * d7));
        object2 = new Class184(n);
        ((Class184)object2).d((int)((double)((Class184)object2).getAlpha() * d7));
        n = ((Class184)object2).a();
        float f10 = (float)(0.03333335 * this.field_27.a());
        if (this.field_7.u().booleanValue()) {
            float f11 = (float)d6;
            float f12 = (double)f11 / 5.0 <= 2.0 ? 2.0f : (float)((double)f11 / 5.0);
            f10 = (float)(0.01666666753590107 * ((double)f12 * this.field_27.a()));
        }
        int n6 = class309.c((String)object3) / 2;
        int n10 = -(class309.b((String)object3) - 1);
        GL11.glPushMatrix();
        Class388.f();
        GL11.glTranslated((double)(d3 + 0.0), (double)(d4 + (double)class390.n() + 0.5), (double)d5);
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
        Class917.a((double)(-n6) - 2.0, (double)n10, (double)n6 + 2.0, 2.0, 1.0, class184, class1842);
        Class347.p();
        class309.c((String)object3, (double)(-n6), (double)(n10 + 2), n);
        boolean bl7 = false;
        if (bl5) {
            object = class390.aJ();
            int n11 = -((int)object.stream().filter(Class1486::lambda$renderNametag$0).count() * 10) - 5;
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                Object e10 = iterator.next();
                Class422 class422 = new Class422(e10);
                if (class422.f() <= 0) continue;
                Class441 class441 = Class441.i()[class422.g()];
                Class347.a(1.0f, 1.0f, 1.0f, 1.0f);
                Class336.l().a(Class296.q());
                GL11.glScaled(0.5, 0.5, 0.5);
                if (class441.p()) {
                    int n12 = class441.j();
                    Class917.a(n11 + 6, n10 - 30, n12 % 8 * 18, 198 + n12 / 8 * 18, 18, 18);
                    class309.d(this.method_6(class422.h() + 1), (double)(n11 + 6), (double)(n10 - 30), -1);
                    n11 += 20;
                    bl7 = true;
                }
                GL11.glScaled(2.0, 2.0, 2.0);
            }
        }
        if (bl3) {
            GL11.glPushMatrix();
            if (class390.a(Class15.field_3)) {
                object = new Class356(class390);
                if (bl7) {
                    GL11.glTranslated(0.0, -8.0, 0.0);
                }
                this.a((Class356)object, d7);
            }
            GL11.glPopMatrix();
        }
        Class347.n();
        Class347.g();
        Class347.a(true);
        Class347.n();
        Class347.f();
        Class347.a(1.0f, 1.0f, 1.0f, 1.0f);
        Class388.h();
        GL11.glPopMatrix();
        Class336.M().b(1.0);
    }

    private String method_6(int n) {
        String[] stringArray = new String[]{"", "M", "MM", "MMM"};
        String[] stringArray2 = new String[]{"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
        String[] stringArray3 = new String[]{"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
        String[] stringArray4 = new String[]{"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
        String string = stringArray[n / 1000];
        String string2 = stringArray2[n % 1000 / 100];
        String string3 = stringArray3[n % 100 / 10];
        String string4 = stringArray4[n % 10];
        return string + string2 + string3 + string4;
    }

    private float method_7(Class424 class424) {
        float f10;
        if (class424 == null || !class424.k().a(Class15.field_43) && !class424.k().a(Class15.field_116)) {
            return 0.0f;
        }
        if (class424.k().a(Class15.field_43)) {
            Class446 class446 = new Class446(class424.k().a());
            f10 = class446.l();
        } else {
            Class412 class412 = new Class412(class424.k().a());
            f10 = class412.k();
        }
        return (float)Class397.a(Class349.f().l(), class424) * 1.25f + f10 + (float)Class397.a(Class349.g().l(), class424) * 0.01f;
    }

    private double method_8(Class424 class424) {
        if (class424.d() && class424.k().a(Class15.field_104)) {
            Class439 class439 = new Class439(class424.k());
            return (double)class439.m() + (double)((100 - class439.m()) * Class397.a(Class349.m().l(), class424)) * 0.0075;
        }
        return 0.0;
    }

    private float method_9(Class363 class363) {
        float f10 = 0.0f;
        int n = 0;
        while (n < 45) {
            Class424 class424;
            float f11;
            if (class363.aY().a(n).h() && (f11 = this.method_7(class424 = class363.aY().a(n).f())) > f10) {
                f10 = f11;
            }
            ++n;
        }
        return f10;
    }

    private String method_10(Class363 class363, Class390 class390) {
        String string = this.field_1;
        Class356 class356 = new Class356(class390.a());
        if (class363.d() && class356.d()) {
            Class422 class422;
            Class424 class424 = this.field_32.getOrDefault(class356.q(), null);
            float f10 = 0.0f;
            if (class424 != null && class424.d()) {
                Object object;
                f10 += this.method_7(class424);
                if (class356.a(Class441.o()) && ((Class422)(object = class356.b(Class441.o()))).f() > 0) {
                    f10 = (float)((double)f10 * (1.375 * (double)((Class422)object).h()));
                }
            }
            for (Object object : class356.aU().g()) {
                Object object2 = new Class424(object);
                f10 = (float)((double)f10 + this.method_8((Class424)object2));
            }
            float f11 = this.method_9(class363);
            if (this.field_16.u().booleanValue() && class363.a(Class441.o()) && (class422 = class363.b(Class441.o())).f() > 0) {
                f11 = (float)((double)f11 * (1.375 * (double)class422.h()));
            }
            for (Object object2 : class363.aU().g()) {
                Class424 class4242 = new Class424(object2);
                f11 = (float)((double)f11 + this.method_8(class4242));
            }
            if (f11 > f10) {
                string = this.field_3;
            } else if (f11 < f10) {
                string = this.field_2;
            }
        }
        return string;
    }

    private static boolean lambda$renderNametag$0(Object object) {
        return new Class422(object).f() > 0;
    }
}

