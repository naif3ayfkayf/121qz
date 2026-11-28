/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1070;
import manthe.Class1217;
import manthe.Class1277;
import manthe.Class1297;
import manthe.Class15;
import manthe.Class184;
import manthe.Class193;
import manthe.Class31;
import manthe.Class336;
import manthe.Class356;
import manthe.Class363;
import manthe.Class404;
import manthe.Class494;
import manthe.Class859;
import manthe.Class917;
import manthe.Class938;
import manthe.Class970;
import org.lwjgl.opengl.GL11;

public class Class1392
extends Class1297 {
    private Class1277 field_0;

    public Class1392(Class1277 class1277) {
        this.field_0 = class1277;
    }

    @Override
    public void a() {
        this.method_0(false);
    }

    @Override
    public void k() {
        this.method_0(true);
    }

    private void method_0(boolean bl) {
        block29: {
            Iterator iterator;
            int n;
            ArrayList arrayList;
            List<Class356> list;
            Class1070 class1070;
            Class363 class363;
            double d3;
            double d4;
            Class859 class859;
            block28: {
                boolean bl2;
                List list2;
                block27: {
                    class859 = Class938.field_6.a(1.0);
                    d4 = this.d();
                    d3 = (float)((double)((float)this.c()) - (bl ? this.field_0.Y().f() : -2.0));
                    class363 = Class336.k();
                    Class494 class494 = Class336.t();
                    if (class494.e() || class363.e()) {
                        return;
                    }
                    list2 = class494.j();
                    class1070 = Class1070.al();
                    if (class1070.field_2.v() == class1070.field_0) break block27;
                    list = new ArrayList<Class356>();
                    arrayList = new ArrayList();
                    n = class1070.field_6.a().intValue();
                    iterator = list2.iterator();
                    break block28;
                }
                boolean bl3 = GL11.glIsEnabled(3042);
                double d5 = class1070.field_3.a();
                double d6 = d5 / 2.0;
                double d7 = class1070.field_5.a();
                double d8 = class1070.field_4.a();
                boolean bl4 = bl2 = class1070.field_17.v() == class1070.field_15;
                if (class1070.field_22.u().booleanValue()) {
                    if (bl2) {
                        Class970.a(d4, d3, d5, d5, new Color(-1877995504, true), false, 3.0f, 1.0f);
                    } else {
                        Class917.a(d4, d3, 0.0, d5, 0.0, 0.0, 0.0, 0.5);
                    }
                }
                if (class1070.field_21.u().booleanValue()) {
                    Class917.a((d4 -= 0.5) + d5 / 2.0 - 0.5, (d3 -= 0.5) + 0.5, d4 + d5 / 2.0 + 0.5, d3 + d5 - 0.5, new Color(-10132123, true));
                    Class917.a(d4 + 0.5, d3 + d5 / 2.0 - 0.5, d4 + d5 - 0.5, d3 + d5 / 2.0 + 0.5, new Color(-10132123, true));
                }
                if (class1070.field_22.u().booleanValue() && bl2) {
                    Class970.a(d4 + 1.0, d3 + 0.5, d5 - 2.0, 1.5, (Color)Class938.field_6.t().field_27.K(), false, 1.0f, 1.0f);
                    Class184 class184 = new Class184(Class1392.b.field_13);
                    class184.d(100);
                    Class970.a(d4, d3, d5, d5, (Color)class184, 3.0f, 1.0f, 1.0f);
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
                        d11 = d18 + (class1070.field_23.u() == false ? d20 : Class193.a(d20, -d6 + d8 / 2.0, d6 - d8 / 2.0));
                        d10 = d19 + (class1070.field_23.u() == false ? d21 : Class193.a(d21, -d6 + d8 / 2.0, d6 - d8 / 2.0));
                        d10 = Math.max(d10, d3 + 4.0);
                    } else {
                        if (class1070.field_23.u().booleanValue() && Math.sqrt(d20 * d20 + d21 * d21) > d6) {
                            float f12 = (float)Math.atan2(d21, d20);
                            d20 = (float)((d6 - 0.5) * Math.cos(f12));
                            d21 = (float)((d6 - 0.5) * Math.sin(f12));
                        }
                        d11 = d18 + d20;
                        d10 = d19 + d21;
                    }
                    Color color = Color.WHITE;
                    if (class1070.field_11.v() == class1070.field_9) {
                        color = class1070.field_18.K();
                    } else if (class1070.field_11.v() == class1070.field_8) {
                        Class184 class184 = Class938.field_6.t().a(class356, true);
                        if (class184 != null) {
                            color = class184;
                        }
                    } else if (class1070.field_11.v() == class1070.field_10) {
                        Color color2 = color = Class938.field_6.t().a((Class404)class356) ? class1070.field_19.K() : class1070.field_20.K();
                    }
                    if (Class938.field_6.N().c(class356.S()) && Class938.field_6.N().field_4.u().booleanValue()) {
                        color = Class938.field_6.N().field_5.K();
                    }
                    if (Class938.field_6.b().a(class356.S()) && Class938.field_6.b().field_4.u().booleanValue()) {
                        color = Class938.field_6.b().field_5.K();
                    }
                    if (class1070.field_14.v() == class1070.field_13) {
                        Class917.a(d11 - d8 / 2.0, d10 - d8 / 2.0, d11 + d8 / 2.0, d10 + d8 / 2.0, 0.5, color, new Color(0x50000000, true));
                        continue;
                    }
                    double d22 = d8 / 2.0;
                    Class970.b(d11 - d22, d10 - d22, d8, 0.5, color);
                    Class970.a((float)(d11 - d22), (float)(d10 - d22), (float)d8, 1.0f, 0.75f, new Color(-16777216, true));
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
            list.sort(new Class31(this, class363));
            int n6 = class1070.field_7.a().intValue();
            int n10 = 0;
            if (class1070.field_7.a() != 0.0 && list.size() > n6) {
                n10 = list.size() - n6;
                list = list.subList(0, n6);
            }
            int n11 = 0;
            for (Class356 class356 : list) {
                int n12 = (int)class363.a(class356);
                String string = n12 > 100 ? "a" : (n12 > 50 ? "e" : "c");
                String string2 = String.format("\u00a7%s%dm", string, n12);
                if (class1070.field_22.u().booleanValue()) {
                    Class917.a(d4, d3 + (double)n11, d4 + this.e(), d3 + (double)n11 + 10.0, new Color(20, 20, 20, 180));
                    Class917.a(d4, d3 + (double)n11 + 9.5, d4 + this.e(), d3 + (double)n11 + 10.0, new Color(25, 25, 25, 65));
                }
                int n13 = Class938.field_6.N().a(class356) ? Class938.field_6.N().field_5.s() : (Class938.field_6.b().a(class356) ? Class938.field_6.b().field_5.s() : -1);
                class859.a(class356.S(), d4 + 1.0, d3 + 2.0 + (double)n11, n13);
                class859.a(string2, d4 + this.e() - class859.b(string2) - 1.0, d3 + 2.0 + (double)n11, -1);
                n11 += 10;
            }
            if (n10 > 0) {
                if (class1070.field_22.u().booleanValue()) {
                    Class917.a(d4, d3 + (double)n11, d4 + this.e(), d3 + (double)n11 + 10.0, new Color(20, 20, 20, 180));
                    Class917.a(d4, d3 + (double)n11 + 9.5, d4 + this.e(), d3 + (double)n11 + 10.0, new Color(25, 25, 25, 65));
                }
                class859.a(n10 + " more...", d4 + 1.0, d3 + 2.0 + (double)n11, -1);
            }
        }
    }

    @Override
    public void j() {
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 0.0;
    }

    @Override
    public double h() {
        return 0.0;
    }
}

