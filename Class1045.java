/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class1025;
import manthe.Class130;
import manthe.Class133;
import manthe.Class136;
import manthe.Class1405;
import manthe.Class1422;
import manthe.Class150;
import manthe.Class166;
import manthe.Class169;
import manthe.Class233;
import manthe.Class725;
import manthe.Class859;
import manthe.Class900;
import manthe.Class917;
import manthe.Class938;
import manthe.Class945;
import manthe.Class967;
import manthe.Class969;
import org.lwjgl.opengl.GL11;

public class Class1045
extends Class1025 {
    public final Class967 field_0 = new Class967("Alphabetical");
    public final Class967 field_1 = new Class967("Length");
    public final Class150 field_2 = Class150.a((Object)this, "Sort", this.field_0, this.field_0, this.field_1);
    public final Class133 field_3 = Class133.a((Object)this, "Shadow", true, "Renders shadowed text.");
    public final Class133 field_4 = Class133.a(this, "Use Category Color", false);
    public final Class133 field_5 = Class133.a((Object)this, "Watermark", false, "Renders a vape watermark");
    public final Class133 field_6 = Class133.a(this, "Render background", false);
    public final Class133 field_7 = Class133.a((Object)this, "Hide Modules", false, "Allows you to blacklist certain modules from being shown.");
    public final Class166 field_8 = Class166.a((Object)this, "module-show-blacklist", "Hidden Modules", "Name of module to hide.", Class166.field_2, Arrays.asList("ESP", "NameTags", "StorageESP"));
    public Class133 field_9 = Class133.a((Object)this, "Rescale", true, "Rescales text GUI");
    double field_10;
    double field_11;
    double field_12;
    private List<Class1405> field_13 = new CopyOnWriteArrayList<Class1405>();
    private static Class1045 field_14;

    public Class1045() {
        super("Text GUI", true);
        Class130 class130 = new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0));
        class130.g();
        this.aj().a(class130);
        this.g(false);
        this.aj().g(false);
        this.c(100.0);
        this.b(20.0);
        this.f(false);
        this.m(true);
        this.field_7.a(new Class169[]{this.field_8});
        this.ah().add((Class945)this.field_2.c());
        this.ah().add((Class945)this.field_3.c());
        this.ah().add((Class945)this.field_4.c());
        this.ah().add((Class945)this.field_7.c());
        this.ah().add((Class945)this.field_8.c());
        this.ah().add((Class945)this.field_5.c());
        this.ah().add((Class945)this.field_9.c());
        this.ah().add((Class945)this.field_6.c());
        this.n(true);
        this.l(false);
        this.field_13.addAll(Class938.field_6.H().e());
        this.field_2.a(new Class1422(this));
        field_14 = this;
    }

    public void an() {
        if (this.field_2.v() == this.field_0) {
            this.field_13.sort(new Class900());
        } else if (this.field_2.v() == this.field_1) {
            this.field_13.sort(new Class233(null));
        }
    }

    @Override
    public Class859 r() {
        return super.r();
    }

    @Override
    public void c(boolean bl) {
        Object object;
        super.c(bl);
        if (this.z() || !this.e() || !this.ai()) {
            return;
        }
        Class859 class859 = Class938.field_6.a(1.0);
        this.b(Class938.field_6.t().field_27.K());
        double d3 = this.aj().t();
        double d4 = this.aj().k() + (double)(bl ? -20 : 2);
        boolean bl2 = this.Y();
        float[] fArray = new float[3];
        Class136 class136 = Class938.field_6.t().field_27;
        fArray = Color.RGBtoHSB(class136.K().getRed(), class136.K().getGreen(), class136.K().getBlue(), fArray);
        float f10 = fArray[0];
        if (this.field_6.u().booleanValue() && this.field_12 != this.field_11) {
            GL11.glDisable(3553);
            GL11.glEnable(3042);
            Class917.a(new Color(20, 20, 20, 180), this.field_12 - 1.0, this.field_10 - 1.0, this.field_11 + 1.0, this.field_10 - 1.0, this.field_11 + 1.0, d4 - 2.0, this.field_12 - 1.0, d4 - 2.0);
            GL11.glDisable(3042);
            GL11.glEnable(3553);
        }
        double d5 = d3;
        double d6 = this.field_11;
        if (this.field_5.u().booleanValue()) {
            double d7 = bl2 ? d3 + 17.0 : d3 + 1.0;
            GL11.glPushMatrix();
            if (this.field_3.u().booleanValue()) {
                Class725.a(new Color(0, 0, 0, 90), (float)d7 + 0.5f, (float)d4 - 1.0f + 0.5f, "vapelogo", 15.0f, 15.0f, false);
                Class725.a(new Color(0, 0, 0, 90), (float)d7 + 50.0f + 0.5f, (float)d4 - 1.0f + 0.5f, "v4", 15.0f, 15.0f, false);
            }
            object = Color.WHITE;
            if (class136.J()) {
                object = new Color(Color.HSBtoRGB(f10, 1.0f, 1.0f));
                if ((f10 -= 0.05f) <= 0.0f) {
                    f10 = 1.0f;
                }
                fArray[0] = f10;
                Color color = new Color(Color.HSBtoRGB(f10, 1.0f, 1.0f));
                Class725.a((Color)object, color, (float)d7, (float)d4 - 1.0f, "vapelogo", 15.0f, 15.0f, false);
                Class725.a((Color)object, color, (float)d7 + 50.0f, (float)d4 - 1.0f, "v4", 15.0f, 15.0f, false);
            } else {
                Class725.a((Color)class136.K(), (float)d7, (float)d4 - 1.0f, "vapelogo", 15.0f, 15.0f, false);
                Class725.a(Color.WHITE, (float)d7 + 50.0f, (float)d4 - 1.0f, "v4", 15.0f, 15.0f, false);
            }
            GL11.glPopMatrix();
            d4 += 15.0;
            d5 = d3 + 73.0;
            if (d7 < d6) {
                d6 = d7;
            }
        }
        Iterator<Class1405> iterator = this.field_13.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.field_11 = d5;
                this.field_10 = d4;
                this.field_12 = d6;
                GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
                return;
            }
            Class1405 class1405 = iterator.next();
            if (!class1405.N() || class1405.y() == 0 || this.field_7.u().booleanValue() && this.field_8.d(class1405.H())) continue;
            object = class1405.H() + class1405.w();
            double d8 = class859.b((String)object);
            double d10 = bl2 ? d3 + 87.0 - d8 : d3 + 2.0;
            Color color = new Color(this.field_4.u() != false ? class1405.Q().c() : class1405.y());
            if (class136.J()) {
                if ((f10 -= 0.025f) <= 0.0f) {
                    f10 = 1.0f;
                }
                fArray[0] = f10;
                color = new Color(Color.HSBtoRGB(f10, 1.0f, 1.0f));
            }
            if (this.field_3.u().booleanValue()) {
                class859.c((String)object, d10, d4, color);
            } else {
                class859.a((String)object, d10, d4, color);
            }
            this.method_0(this.field_12 - 1.0, d4 - 1.5, this.field_11 - this.field_12 + 2.0);
            d4 += 10.0;
            if (d10 + d8 > d5) {
                d5 = d10 + d8 + 1.0;
            }
            if (!(d10 < d6)) continue;
            d6 = d10 - 1.0;
        }
    }

    private void method_0(double d3, double d4, double d5) {
        if (!this.field_6.u().booleanValue()) {
            return;
        }
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GL11.glColor4d(0.1, 0.1, 0.1, 0.25);
        GL11.glLineWidth(1.0f);
        GL11.glBegin(3);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)(d3 + d5), (double)d4);
        GL11.glEnd();
        GL11.glDisable(3042);
        GL11.glEnable(3553);
    }

    @Override
    public void c() {
        super.c();
        this.b(20.0);
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        Iterator<Class945> iterator = this.aj().v().iterator();
        while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            class945.c(d3 - 0.0);
        }
        return;
    }

    public String al() {
        CopyOnWriteArrayList<Class1405> copyOnWriteArrayList = new CopyOnWriteArrayList<Class1405>(Class938.field_6.H().e());
        if (this.field_2.v() == this.field_0) {
            copyOnWriteArrayList.sort(new Class900());
        } else if (this.field_2.v() == this.field_1) {
            copyOnWriteArrayList.sort(new Class233(null));
        }
        String string = "  ";
        for (Class1405 class1405 : copyOnWriteArrayList) {
            if (!class1405.N() || class1405.y() == 0) continue;
            string = string + class1405.H() + ", ";
        }
        if (string.length() > 2) {
            string = string.substring(0, string.length() - 2);
        }
        return string;
    }

    public static Class1045 am() {
        return field_14;
    }
}

