/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1041;
import manthe.Class133;
import manthe.Class136;
import manthe.Class137;
import manthe.Class1516;
import manthe.Class184;
import manthe.Class193;
import manthe.Class336;
import manthe.Class389;
import manthe.Class394;
import manthe.Class859;
import manthe.Class917;
import manthe.Class945;
import manthe.Class99;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class Class1074
extends Class1041 {
    private final Class99 field_0;
    private final Class99 field_1;
    private final Class99 field_2;
    private final Class99 field_3;
    private final Class99 field_4;
    private final Class99 field_5;
    private final Class99 field_6;
    private final Class133 field_7 = Class133.a(this, "Custom Colors", false);
    private final Class136 field_8 = Class136.a((Object)this, "Text Color", new Color(0xDCDCDC));
    private final Class136 field_9 = Class136.a((Object)this, "Background Color", new Color(0xDCDCDC));
    private final Class137 field_10 = Class137.a((Object)this, "Fade Time", "#", "ms", 1.0, 45.0, 250.0, 1.0);
    private final Class137 field_11 = Class137.a((Object)this, "Background Opacity", "#", "", 0.0, 110.0, 255.0, 1.0);
    private static String[] field_12;

    public Class1074() {
        super("Key Strokes", 62.0, 79.0);
        Class394 class394 = Class336.s();
        this.field_0 = new Class99(this, class394.j());
        this.field_1 = new Class99(this, class394.A());
        this.field_2 = new Class99(this, class394.g());
        this.field_3 = new Class99(this, class394.n());
        this.field_4 = new Class99(this, class394.m());
        this.field_5 = new Class99(this, class394.s());
        this.field_6 = new Class99(this, class394.l());
        this.field_7.a(this.field_8, this.field_9);
        this.ah().add((Class945)this.field_11.c());
        this.ah().add((Class945)this.field_10.c());
        this.ah().add((Class945)this.field_7.c());
        this.ah().add((Class945)this.field_8.c());
        this.ah().add((Class945)this.field_9.c());
    }

    public Color ap() {
        return this.field_7.u() != false ? this.field_8.K() : new Color(0xDCDCDC);
    }

    public int aq() {
        return this.field_11.a().intValue();
    }

    @Override
    public void c(boolean bl) {
        this.b(79.0);
        int n = 20;
        this.method_0(this.field_0, this.t() + 31.0, this.k(), 20.0, 20.0, 0.0, bl);
        this.method_0(this.field_1, this.t() + 31.0, this.k() + 21.0, 20.0, 20.0, 0.0, bl);
        this.method_0(this.field_2, this.t() + 10.0, this.k() + 21.0, 20.0, 20.0, 0.0, bl);
        this.method_0(this.field_3, this.t() + 52.0, this.k() + 21.0, 20.0, 20.0, 0.0, bl);
        this.method_0(this.field_4, this.t() + 10.0, this.k() + 42.0, 20.0, 20.0, 11.5, bl);
        this.method_0(this.field_5, this.t() + 42.5, this.k() + 42.0, 20.0, 20.0, 9.5, bl);
        this.method_0(this.field_6, this.t() + 10.0, this.k() + 63.0, 20.0, 16.0, 42.0, bl);
        super.c(bl);
    }

    private void method_0(Class99 class99, double d3, double d4, double d5, double d6, double d7, boolean bl) {
        Color color;
        String string;
        Class389 class389 = class99.field_0;
        Class859 class859 = this.r();
        double d8 = Class1516.ag() ? 0.0 : 0.5;
        double d10 = Class1516.ag() ? 0.0 : -1.0;
        GL11.glPushMatrix();
        if (!bl) {
            if (System.currentTimeMillis() % 1000L > 500L != class99.field_2) {
                class99.field_2 = !class99.field_2;
                class99.field_1 = System.currentTimeMillis();
            }
        } else {
            if (class99.field_2 != class389.h()) {
                class99.field_1 = System.currentTimeMillis();
            }
            class99.field_2 = class389.h();
        }
        double d11 = !class99.field_2 ? 1.0 - Math.min(1.0, (double)(System.currentTimeMillis() - class99.field_1) / this.field_10.a()) : Math.min(1.0, (double)(System.currentTimeMillis() - class99.field_1) / this.field_10.a());
        d11 = Class193.a(d11, 0.0, 1.0);
        Class184 class184 = this.field_9.K();
        Color color2 = this.field_7.u() != false ? new Color((int)((double)((Color)class184).getRed() * d11), (int)((double)((Color)class184).getGreen() * d11), (int)((double)((Color)class184).getBlue() * d11), this.field_11.a().intValue()) : new Color((int)(255.0 * d11), (int)(255.0 * d11), (int)(255.0 * d11), this.field_11.a().intValue());
        GL11.glTranslated(130.0, (double)d4, 0.0);
        Class917.a(-d5 / 2.0, 0.0, d5 / 2.0 + d7, d6, color2);
        String string2 = class99 == this.field_4 ? "LMB" : (class99 == this.field_5 ? "RMB" : (string = class99 == this.field_6 ? "" : Keyboard.getKeyName((int)class389.i())));
        Color color3 = this.field_7.u().booleanValue() ? (this.field_8.J() ? this.field_8.K() : new Color((int)((double)this.field_8.K().getRed() * (1.0 - d11)), (int)((double)this.field_8.K().getGreen() * (1.0 - d11)), (int)((double)this.field_8.K().getBlue() * (1.0 - d11)), 255)) : (color = new Color((int)(220.0 * (1.0 - d11)), (int)(220.0 * (1.0 - d11)), (int)(220.0 * (1.0 - d11)), 255));
        if (class99 == this.field_6) {
            Class917.a(0.0, d6 / 2.0 - 0.5, d7, d6 / 2.0 + 0.5, color);
        } else {
            GL11.glTranslated((double)(d8 + (double)(class99 == this.field_4 ? 6 : (class99 == this.field_5 ? 5 : (class99 == this.field_6 ? 10 : 0)))), (double)(d10 + d6 / 2.0 - class859.a(string) / 2.0), 0.0);
            if (!Class1516.ag()) {
                Class917.a(0.0, 0.0, 0.0, 0.0, new Color(255, 255, 255, 255));
            }
            class859.b(string, 0.0, 0.0, color);
            if (!Class1516.ag()) {
                class859.a("", 0.0, 0.0, -1);
            }
        }
        GL11.glPopMatrix();
    }

    public static void b(String[] stringArray) {
        field_12 = stringArray;
    }

    public static String[] ar() {
        return field_12;
    }

    static {
        if (Class1074.ar() == null) {
            Class1074.b(new String[2]);
        }
    }
}

