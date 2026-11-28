/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class1045;
import manthe.Class1217;
import manthe.Class1258;
import manthe.Class1296;
import manthe.Class1297;
import manthe.Class1405;
import manthe.Class336;
import manthe.Class725;
import manthe.Class859;
import manthe.Class900;
import manthe.Class938;
import manthe.Class970;
import org.lwjgl.opengl.GL11;

public class Class1351
extends Class1297 {
    private Class1296 field_0;

    public Class1351(Class1296 class1296) {
        this.field_0 = class1296;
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
        double d3;
        Class859 class859 = this.e(1.0);
        double d4 = class859.a("e");
        float f10 = (float)(this.d() + 5.0);
        float f11 = (float)((double)((float)this.c()) - (bl ? this.field_0.Y().f() : -5.0));
        boolean bl2 = this.d() + this.e() / 2.0 >= (double)((float)Class336.p().g() / 2.0f);
        boolean bl3 = Class938.field_6.t().field_27.J();
        if (bl2) {
            f10 += 30.0f;
        }
        double d5 = 10.0;
        Class1045 class1045 = Class1045.am();
        CopyOnWriteArrayList<Class1405> copyOnWriteArrayList = new CopyOnWriteArrayList<Class1405>(Class938.field_6.H().e());
        this.method_1(copyOnWriteArrayList);
        ArrayList<Class1405> arrayList = new ArrayList<Class1405>();
        for (Class1405 class1405 : copyOnWriteArrayList) {
            if (!class1405.N() || class1405.y() == 0 || class1045.field_7.u().booleanValue() && class1045.field_8.d(class1405.H())) continue;
            arrayList.add(class1405);
            d3 = class859.b(class1405.H() + class1405.w()) + 6.0;
            d5 = Math.max(d5, d3);
        }
        if (class1045.field_5.u().booleanValue()) {
            d5 = Math.max(d5, 75.0);
        }
        double d6 = bl2 ? this.d() + this.e() - d5 : this.d();
        d3 = (double)arrayList.size() * (d4 + 4.0);
        if (class1045.field_6.u().booleanValue()) {
            if (class1045.field_5.u().booleanValue()) {
                d3 += 17.0;
            }
            Class970.c(d6, f11 - 2.0f, d5, d3, new Color(0, 0, 0, 100));
        }
        if (class1045.field_5.u().booleanValue()) {
            Class725.a(b.e(), (float)d6, f11, "vapelogo", 15.0f, 15.0f, (boolean)class1045.field_3.u());
            Class725.a(Color.WHITE, (float)(d6 + 50.0), f11, "v4", 15.0f, 15.0f, (boolean)class1045.field_3.u());
            f11 += 17.0f;
        }
        Color color = b.e();
        float[] fArray = new float[3];
        fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);
        float f12 = fArray[0];
        Iterator iterator = arrayList.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
            Class1405 class1405 = (Class1405)iterator.next();
            String string = class1405.H() + class1405.w();
            Color color2 = new Color(class1045.field_4.u() != false ? class1405.Q().c() : class1405.y());
            if (bl3) {
                if ((f12 -= 0.025f) <= 0.0f) {
                    f12 = 1.0f;
                }
                fArray[0] = f12;
                color2 = new Color(Color.HSBtoRGB(f12, fArray[1], fArray[2]));
            }
            double d7 = class859.b(string);
            float f13 = f10 = bl2 ? (float)(this.d() + this.e() - 3.0 - d7) : (float)(this.d() + 3.0);
            if (class1045.field_3.u().booleanValue()) {
                class859.c(string, (double)f10, (double)f11, color2);
            } else {
                class859.a(string, (double)f10, (double)f11, color2);
            }
            if (class1045.field_6.u().booleanValue()) {
                Class970.b(d6, (double)f11 + d4 + 2.0, d5, 1.0f, new Color(30, 30, 30, 50));
            }
            f11 = (float)((double)f11 + (d4 + 4.0));
        }
    }

    private void method_1(List<Class1405> list) {
        Class859 class859 = this.e(1.0);
        switch (Class1045.am().field_2.v().H()) {
            case "Alphabetical": {
                list.sort(new Class900());
                break;
            }
            case "Length": {
                list.sort(new Class1258(this, class859));
                break;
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
        return 110.0;
    }

    @Override
    public double h() {
        return 0.0;
    }
}

