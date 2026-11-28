/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1025;
import manthe.Class133;
import manthe.Class136;
import manthe.Class137;
import manthe.Class15;
import manthe.Class150;
import manthe.Class184;
import manthe.Class193;
import manthe.Class336;
import manthe.Class356;
import manthe.Class363;
import manthe.Class404;
import manthe.Class494;
import manthe.Class839;
import manthe.Class859;
import manthe.Class917;
import manthe.Class938;
import manthe.Class945;
import manthe.Class967;
import org.lwjgl.opengl.GL11;

public class Class1070
extends Class1025 {
    public final Class967 field_0 = new Class967("2D Radar");
    public final Class967 field_1 = new Class967("Text Radar");
    public final Class150 field_2 = Class150.a((Object)this, "Mode", this.field_0, this.field_0, this.field_1);
    public final Class137 field_3 = Class137.a((Object)this, "Radar Size", "#.#", "", 25.0, 110.0, 500.0, "The size of the radar.");
    public final Class137 field_4 = Class137.a(this, "Dot Size", "#.#", "", 0.5, 3.0, 10.0, 0.1, "The size of the radar.");
    public final Class137 field_5 = Class137.a(this, "Radar Scale", "#.##", "", 0.1, 0.5, 5.0, 0.01, "The size of the radar.");
    public final Class137 field_6 = Class137.a(this, "Max Distance", "#", "m", 0.0, 0.0, 100.0, 5.0, "Maximum distance to show.\nUse 0 to ignore distance requirement.");
    public final Class137 field_7 = Class137.a(this, "Max Shown", "#", "", 0.0, 25.0, 50.0, 1.0, "Maximum players to show at once.\nUse 0 to show all players.");
    public final Class967 field_8 = new Class967("Team");
    public final Class967 field_9 = new Class967("Custom");
    public final Class967 field_10 = new Class967("Relationship");
    public final Class150 field_11 = Class150.a((Object)this, "ColorMode1", "Color Mode", "", this.field_8, this.field_8, this.field_9, this.field_10);
    public final Class967 field_12 = new Class967("Circles");
    public final Class967 field_13 = new Class967("Squares");
    public final Class150 field_14 = Class150.a((Object)this, "DotStyle1", "Dot Style", "", this.field_12, this.field_12, this.field_13);
    public final Class967 field_15 = new Class967("Square");
    public final Class967 field_16 = new Class967("Circle");
    public final Class150 field_17 = Class150.a((Object)this, "Radar Style", this.field_15, this.field_15, this.field_16);
    public final Class136 field_18 = Class136.a((Object)this, "Custom Color", Color.WHITE);
    public final Class136 field_19 = Class136.a((Object)this, "Friendly Color", Color.GREEN);
    public final Class136 field_20 = Class136.a((Object)this, "Enemy Color", Color.RED);
    public final Class133 field_21 = Class133.a((Object)this, "Show Cross", true, "Render a center cross on the radar.");
    public final Class133 field_22 = Class133.a((Object)this, "Show Background", true, "Render a background behind the radar.");
    public final Class133 field_23 = Class133.a((Object)this, "Clamp Radar", true, "Clamps dots to the given size and shape.");
    private static Class1070 field_24;

    public Class1070() {
        super("Radar", true);
        this.f(false);
        this.m(true);
        this.field_2.a(this.field_0, this.field_3, this.field_5, this.field_11, this.field_17, this.field_14, this.field_4, this.field_21, this.field_23);
        this.field_2.a(this.field_1, this.field_6, this.field_7);
        this.field_11.a(this.field_9, this.field_18);
        this.field_11.a(this.field_10, this.field_19, this.field_20);
        this.ah().add((Class945)this.field_2.c());
        this.ah().add((Class945)this.field_11.c());
        this.ah().add((Class945)this.field_18.c());
        this.ah().add((Class945)this.field_19.c());
        this.ah().add((Class945)this.field_20.c());
        this.ah().add((Class945)this.field_17.c());
        this.ah().add((Class945)this.field_14.c());
        this.ah().add((Class945)this.field_4.c());
        this.ah().add((Class945)this.field_3.c());
        this.ah().add((Class945)this.field_5.c());
        this.ah().add((Class945)this.field_22.c());
        this.ah().add((Class945)this.field_6.c());
        this.ah().add((Class945)this.field_7.c());
        this.ah().add((Class945)this.field_21.c());
        this.ah().add((Class945)this.field_23.c());
        this.c(130.0);
        this.b(20.0);
        this.n(true);
        this.l(false);
        field_24 = this;
    }

    @Override
    public void c() {
        super.c();
        if (this.field_2.v() == this.field_0) {
            this.c(130.0);
        } else {
            this.c(100.0);
        }
        this.b(20.0);
    }

    @Override
    public void c(boolean bl) {
        block29: {
            Iterator iterator;
            int n;
            ArrayList arrayList;
            List<Class356> list;
            Class363 class363;
            double d3;
            double d4;
            Class859 class859;
            block28: {
                boolean bl2;
                List list2;
                block27: {
                    super.c(bl);
                    if (this.z() || !this.e()) {
                        return;
                    }
                    class859 = Class938.field_6.a(1.0);
                    this.b(Class938.field_6.t().field_27.K());
                    d4 = this.aj().t();
                    d3 = this.aj().k() + (double)(bl ? -20 : 0);
                    class363 = Class336.k();
                    Class494 class494 = Class336.t();
                    if (class494.e() || class363.e()) {
                        return;
                    }
                    list2 = class494.j();
                    if (this.field_2.v() == this.field_0) break block27;
                    list = new ArrayList<Class356>();
                    arrayList = new ArrayList();
                    n = this.field_6.a().intValue();
                    iterator = list2.iterator();
                    break block28;
                }
                boolean bl3 = GL11.glIsEnabled(3042);
                double d5 = this.field_3.a();
                double d6 = d5 / 2.0;
                double d7 = this.field_5.a();
                double d8 = this.field_4.a();
                boolean bl4 = bl2 = this.field_17.v() == this.field_15;
                if (this.field_22.u().booleanValue()) {
                    if (bl2) {
                        Class917.a(d4, d3, d4 + d5, d3 + d5, 2.0, new Color(-2145509859, true), new Color(-1308622848, true));
                    } else {
                        Class917.a(d4, d3, 0.0, d5, 0.0, 0.0, 0.0, 0.5);
                    }
                }
                if (this.field_21.u().booleanValue()) {
                    Class917.a(d4 + d5 / 2.0 - 0.5, d3 + 0.5, d4 + d5 / 2.0 + 0.5, d3 + d5 - 0.5, new Color(-1077360440, true));
                    Class917.a(d4 + 0.5, d3 + d5 / 2.0 - 0.5, d4 + d5 - 0.5, d3 + d5 / 2.0 + 0.5, new Color(-1077360440, true));
                }
                for (Object e10 : list2) {
                    double d10;
                    double d11;
                    if (e10 == class363.a()) continue;
                    Class356 class356 = new Class356(e10);
                    double d12 = class363.T() + (class363.z() - class363.T()) * (double)Class336.O().g();
                    double d13 = class363.X() + (class363.g() - class363.X()) * (double)Class336.O().g();
                    double d14 = class356.T() + (class356.z() - class356.T()) * (double)Class336.O().g();
                    double d15 = class356.X() + (class356.g() - class356.X()) * (double)Class336.O().g();
                    double d16 = d14 - d12;
                    double d17 = d15 - d13;
                    double d18 = d4 + d6;
                    double d19 = d3 + d6;
                    float f10 = (float)Math.cos((double)class363.U() * (Math.PI / 180));
                    float f11 = (float)Math.sin((double)class363.U() * (Math.PI / 180));
                    double d20 = -(d16 * (double)f10 + d17 * (double)f11) * d7;
                    double d21 = -(d17 * (double)f10 - d16 * (double)f11) * d7;
                    if (bl2) {
                        d11 = d18 + (this.field_23.u() == false ? d20 : Class193.a(d20, -d6 + d8 / 2.0, d6 - d8 / 2.0));
                        d10 = d19 + (this.field_23.u() == false ? d21 : Class193.a(d21, -d6 + d8 / 2.0, d6 - d8 / 2.0));
                    } else {
                        if (this.field_23.u().booleanValue() && Math.sqrt(d20 * d20 + d21 * d21) > d6) {
                            float f12 = (float)Math.atan2(d21, d20);
                            d20 = (float)((d6 - 0.5) * Math.cos(f12));
                            d21 = (float)((d6 - 0.5) * Math.sin(f12));
                        }
                        d11 = d18 + d20;
                        d10 = d19 + d21;
                    }
                    Color color = Color.WHITE;
                    if (this.field_11.v() == this.field_9) {
                        color = this.field_18.K();
                    } else if (this.field_11.v() == this.field_8) {
                        Class184 class184 = Class938.field_6.t().b(class356);
                        if (class184 != null) {
                            color = class184;
                        }
                    } else if (this.field_11.v() == this.field_10) {
                        Color color2 = color = Class938.field_6.t().a((Class404)class356) ? this.field_19.K() : this.field_20.K();
                    }
                    if (Class938.field_6.N().c(class356.S()) && Class938.field_6.N().field_4.u().booleanValue()) {
                        color = Class938.field_6.N().field_5.K();
                    }
                    if (Class938.field_6.b().a(class356.S()) && Class938.field_6.b().field_4.u().booleanValue()) {
                        color = Class938.field_6.b().field_5.K();
                    }
                    if (this.field_14.v() == this.field_13) {
                        Class917.a(d11 - d8 / 2.0, d10 - d8 / 2.0, d11 + d8 / 2.0, d10 + d8 / 2.0, 0.5, color, new Color(-16777216, true));
                        continue;
                    }
                    double d22 = d8 / 2.0;
                    Class917.a(d11 - d22 / 2.0, d10 - d22 / 2.0, 0.0, d22, (double)((float)color.getRed() / 255.0f), (double)((float)color.getGreen() / 255.0f), (double)((float)color.getBlue() / 255.0f), (double)((float)color.getAlpha() / 255.0f));
                }
                if (bl3 && !GL11.glIsEnabled(3042)) {
                    GL11.glEnable(3042);
                }
                break block29;
            }
            while (iterator.hasNext()) {
                Object e11 = iterator.next();
                if (!Class15.field_3.isAssignableFrom(e11.getClass()) || e11 == class363.a() || arrayList.contains(e11)) continue;
                Class356 class356 = new Class356(e11);
                if (n != 0 && !(class363.a(class356) <= (float)n) || Class938.field_6.t().b((Class404)class356)) continue;
                list.add(class356);
                arrayList.add(e11);
            }
            if (list.isEmpty()) {
                return;
            }
            list.sort(new Class839(this, class363));
            int n6 = this.field_7.a().intValue();
            int n10 = 0;
            if (this.field_7.a() != 0.0 && list.size() > n6) {
                n10 = list.size() - n6;
                list = list.subList(0, n6);
            }
            int n11 = 0;
            for (Class356 class356 : list) {
                int n12 = (int)class363.a(class356);
                String string = n12 > 100 ? "a" : (n12 > 50 ? "e" : "c");
                String string2 = String.format("\u00a7%s%dm", string, n12);
                if (this.field_22.u().booleanValue()) {
                    Class917.a(d4, d3 + (double)n11, d4 + this.q(), d3 + (double)n11 + 10.0, new Color(20, 20, 20, 180));
                    Class917.a(d4, d3 + (double)n11 + 9.5, d4 + this.q(), d3 + (double)n11 + 10.0, new Color(25, 25, 25, 65));
                }
                int n13 = Class938.field_6.N().a(class356) ? Class938.field_6.N().field_5.s() : (Class938.field_6.b().a(class356) ? Class938.field_6.b().field_5.s() : -1);
                class859.a(class356.S(), d4 + 1.0, d3 + 2.0 + (double)n11, n13);
                class859.a(string2, d4 + this.q() - class859.b(string2) - 1.0, d3 + 2.0 + (double)n11, -1);
                n11 += 10;
            }
            if (n10 > 0) {
                if (this.field_22.u().booleanValue()) {
                    Class917.a(d4, d3 + (double)n11, d4 + this.q(), d3 + (double)n11 + 10.0, new Color(20, 20, 20, 180));
                    Class917.a(d4, d3 + (double)n11 + 9.5, d4 + this.q(), d3 + (double)n11 + 10.0, new Color(25, 25, 25, 65));
                }
                class859.a(n10 + " more...", d4 + 1.0, d3 + 2.0 + (double)n11, -1);
            }
        }
    }

    private Color method_0(float[] fArray, Color[] colorArray, float f10) {
        Color color = Color.RED;
        if (fArray != null && colorArray != null && fArray.length == colorArray.length) {
            int[] nArray = this.method_1(fArray, f10);
            float[] fArray2 = new float[]{fArray[nArray[0]], fArray[nArray[1]]};
            Color[] colorArray2 = new Color[]{colorArray[nArray[0]], colorArray[nArray[1]]};
            float f11 = fArray2[1] - fArray2[0];
            float f12 = f10 - fArray2[0];
            float f13 = f12 / f11;
            color = this.method_2(colorArray2[0], colorArray2[1], 1.0f - f13);
        }
        return color;
    }

    private int[] method_1(float[] fArray, float f10) {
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

    private Color method_2(Color color, Color color2, double d3) {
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

    public static Class1070 al() {
        return field_24;
    }
}

