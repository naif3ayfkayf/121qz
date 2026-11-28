/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1001;
import manthe.Class1030;
import manthe.Class1040;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1083;
import manthe.Class1090;
import manthe.Class1105;
import manthe.Class1210;
import manthe.Class1224;
import manthe.Class125;
import manthe.Class130;
import manthe.Class1416;
import manthe.Class1418;
import manthe.Class148;
import manthe.Class165;
import manthe.Class241;
import manthe.Class282;
import manthe.Class336;
import manthe.Class66;
import manthe.Class86;
import manthe.Class865;
import manthe.Class917;
import manthe.Class938;
import manthe.Class943;
import manthe.Class945;
import manthe.Class969;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class Class1025
extends Class1066
implements Class943,
Class1001,
Class66 {
    protected final static int field_0 = 0;
    private final boolean field_1;
    private final Class1066 field_2;
    private final Class1072 field_3;
    private final Class1066 field_4;
    private final Class1066 field_5;
    private final Class1066 field_6;
    private final Class1083 field_7;
    private final Class148 field_8 = new Class148(0.0, 0.0, 0.0, 0.0);
    private final List<Class945> field_9 = new ArrayList<Class945>();
    private final int field_10 = -1;
    private final Class1067 field_11;
    private final Class1067 field_12;
    private boolean field_13 = true;
    private boolean field_14 = false;
    private boolean field_15 = false;
    private boolean field_16 = true;
    private boolean field_17;
    private Class1090 field_18;
    private Class1040 field_19;
    private boolean field_20;
    private static String[] field_21;

    public Class1025(String string, boolean bl) {
        super(false);
        this.field_1 = bl;
        Color color = new Color(30, 30, 30, 240);
        this.a(new Class130(0.0, 0.0, 2, 1, new Class969(0, 0, 0, 0)));
        this.field_2 = new Class1066(true);
        this.field_2.b(color);
        this.field_2.a(new Class130(0.0, 0.0, 1, 3, new Class969(0, 0, 0, 0)));
        this.field_3 = new Class1072(string, Class865.field_1, 1.0);
        this.field_3.d(this.field_2);
        String string2 = this.field_3.E();
        this.field_7 = new Class1083(string2, 0.4f, true);
        this.field_2.b(this.field_7);
        this.field_7.a(3.0f);
        this.field_7.c(3.0f);
        this.field_2.b(this.field_3);
        this.field_4 = new Class1066(false);
        this.field_4.a(new Class130(1.0, 0.0, 1, 2, new Class969(5, 0, 0, 2)));
        this.field_2.b(this.field_4);
        if (this.field_1) {
            this.field_19 = new Class1040("pin", 10.0f, 10.0f, 0.9f, false);
            this.field_19.a(new Class125(this));
            this.field_19.b(10.0);
            this.field_19.c(10.0);
            this.field_4.b(this.field_19);
            this.field_4.c();
        }
        this.field_12 = new Class1067("+", false);
        this.field_12.a(new Class165(this));
        this.field_12.b(10.0);
        this.field_12.c(10.0);
        this.field_4.b(this.field_12);
        this.field_4.c();
        this.field_2.a(null, new Class1210(this));
        this.field_6 = new Class1066(false);
        this.field_6.a(new Class130(0.0, 0.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.field_5 = new Class1066(true);
        this.field_5.b(color);
        this.field_5.a(this.field_5.m(), null);
        this.field_6.b(this.field_5);
        this.b(this.field_2);
        this.b(this.field_6);
        this.f(true);
        this.field_11 = new Class1067(this.H(), true);
        this.field_11.a(new Class241(this));
    }

    public boolean ag() {
        this.field_18 = new Class1090(this);
        return true;
    }

    public Class1090 ac() {
        return this.field_18;
    }

    private void method_0() {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glColor4f(0.15f, 0.15f, 0.15f, 0.3f);
        GL11.glLineWidth(1.0f);
        GL11.glEnable(2848);
        GL11.glBegin(2);
        GL11.glVertex2d((double)this.field_2.t(), (double)this.field_2.k());
        GL11.glVertex2d((double)(this.field_2.t() + this.field_2.q()), (double)this.field_2.k());
        GL11.glVertex2d((double)(this.field_2.t() + this.field_2.q()), (double)(this.field_2.k() + this.field_2.b()));
        GL11.glVertex2d((double)this.field_2.t(), (double)(this.field_2.k() + this.field_2.b()));
        GL11.glEnd();
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
    }

    @Override
    public void c(boolean bl) {
        if (this.e()) {
            for (Class945 class945 : this.v()) {
                if (class945.equals(this.field_6)) {
                    if (this.field_16) {
                        Class917.a(0.0, this.k(), 999999.0, this.field_6.b() + this.field_2.b());
                    }
                    IntBuffer intBuffer = BufferUtils.createIntBuffer(16);
                    GL11.glGetInteger(3088, (IntBuffer)intBuffer);
                    this.field_8.a(intBuffer.get());
                    this.field_8.b(intBuffer.get());
                    this.field_8.c(intBuffer.get());
                    this.field_8.d(intBuffer.get());
                    this.field_6.c(bl);
                    GL11.glDisable(3089);
                    continue;
                }
                class945.c(bl);
            }
        }
        if (this.e()) {
            if (this.field_2.e()) {
                Class86 class86 = Class917.b();
            }
            this.field_2.a(!bl);
        }
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        if (this.field_6.q() != 0.0) {
            d3 = this.field_6.q();
        }
        this.field_3.c(d3 - this.field_4.q());
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_2.b(d3);
        this.field_7.b(d3);
        this.field_3.b(d3);
        this.field_4.a(new Class130(0.0, 0.0, 1, 2, new Class969((int)(d3 - 10.0) / 2, 0, 0, 2)));
    }

    @Override
    public void c() {
        super.c();
        if (this.x()) {
            double d3 = this.t() + (double)this.O();
            double d4 = this.k() + (double)this.M();
            if (Keyboard.isKeyDown(42)) {
                for (Class1025 class1025 : Class938.field_6.F().d()) {
                    if (!class1025.e() || class1025.equals(this) || !(d3 + this.q() >= class1025.t()) || !(d3 <= class1025.t() + class1025.q()) || !(d4 + this.b() >= class1025.k()) || !(d4 <= class1025.k() + class1025.b())) continue;
                    return;
                }
            }
            this.a(d3);
            this.d(d4);
        }
    }

    @Override
    public boolean x() {
        return this.field_14;
    }

    @Override
    public void d(boolean bl) {
        this.field_14 = bl;
    }

    @Override
    public boolean z() {
        return !this.field_5.e();
    }

    @Override
    public void f(boolean bl) {
        if (!this.field_13) {
            bl = false;
        }
        this.field_5.a(!bl);
        this.field_6.a(this.field_5.e());
        Iterator<Class945> iterator = this.aj().v().iterator();
        block0: while (true) {
            if (!iterator.hasNext()) {
                this.field_12.z().a(this.z() ? "+" : "-");
                return;
            }
            Class945 class945 = iterator.next();
            Iterator<Class1224> iterator2 = class945.h().iterator();
            while (true) {
                if (!iterator2.hasNext()) continue block0;
                Class1224 class1224 = iterator2.next();
                class1224.a(!bl);
            }
            break;
        }
    }

    public boolean ai() {
        return this.field_15 && this.field_1;
    }

    public void m(boolean bl) {
        this.field_15 = bl;
        this.field_19.d(bl ? Color.WHITE : Color.GRAY);
    }

    public Class1072 X() {
        return this.field_3;
    }

    public Class945 d(Class945 class945) {
        this.field_5.b(class945);
        return class945;
    }

    public Class945[] b(Class945[] class945Array) {
        Class945[] class945Array2 = class945Array;
        int n = class945Array2.length;
        int n6 = 0;
        while (n6 < n) {
            Class945 class945 = class945Array2[n6];
            this.field_5.b(class945);
            ++n6;
        }
        return class945Array;
    }

    public Class1066 aj() {
        return this.field_5;
    }

    public List<Class945> ah() {
        return this.field_9;
    }

    public Class1066 Z() {
        return this.field_2;
    }

    public Color a(Color color, Class945 class945, boolean bl, float f10) {
        float[] fArray;
        ArrayList<Class945> arrayList = new ArrayList<Class945>();
        if (class945 instanceof Class1105) {
            arrayList.addAll(((Class1105)class945).ab().v());
        } else if (class945 instanceof Class1025) {
            arrayList.addAll(((Class1025)class945).aj().v());
        } else if (class945 instanceof Class1030) {
            arrayList.addAll(((Class1030)class945).A().v());
        } else if (class945 instanceof Class1416) {
            arrayList.addAll(((Class1416)class945).v());
        }
        if (class945 instanceof Class1105) {
            if (bl) {
                fArray = new float[3];
                fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);
                class945.b(Class1418.a(f10, fArray[1], fArray[2]));
            } else {
                class945.b(color);
            }
            if (bl && ((Class1105)class945).z()) {
                return color;
            }
        }
        if (arrayList.isEmpty()) {
            return color;
        }
        if (!class945.i() && !(class945 instanceof Class1030)) {
            return color;
        }
        fArray = new float[3];
        fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);
        Color color2 = color;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Class945 class9452 = (Class945)iterator.next();
            if (class9452.i()) {
                if (bl) {
                    if ((f10 -= 0.025f) <= 0.0f) {
                        f10 = 1.0f + f10;
                    }
                    fArray[0] = f10;
                    color2 = Color.getHSBColor(f10, fArray[1], fArray[2]);
                }
                class9452.b(color2);
            }
            color2 = this.a(color2, class9452, bl, f10);
        }
        return color2;
    }

    public Color a(Color color, boolean bl) {
        if (this.v().size() <= 0) {
            return color;
        }
        float[] fArray = new float[3];
        fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);
        return this.a(color, this, bl, fArray[0]);
    }

    public void a(JsonObject jsonObject) {
        if (jsonObject.get("x") != null && !jsonObject.get("x").isJsonNull()) {
            this.a(jsonObject.get("x").getAsDouble());
        }
        if (jsonObject.get("y") != null && !jsonObject.get("y").isJsonNull()) {
            this.d(jsonObject.get("y").getAsDouble());
        }
        if (jsonObject.get("minimized") != null && !jsonObject.get("minimized").isJsonNull()) {
            this.f(jsonObject.get("minimized").getAsBoolean());
        }
        if (jsonObject.get("visible") != null && !jsonObject.get("visible").isJsonNull() && this.ac() != null) {
            this.ac().g(jsonObject.get("visible").getAsBoolean());
        }
        if (jsonObject.get("pinned") != null && !jsonObject.get("pinned").isJsonNull()) {
            this.m(jsonObject.get("pinned").getAsBoolean());
        }
        if (jsonObject.get("hidden2") != null && !jsonObject.get("hidden2").isJsonNull() && this.field_18 != null) {
            this.field_18.Y().g(!jsonObject.get("hidden2").getAsBoolean());
        }
    }

    public JsonObject ak() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("title", this.X().E());
        jsonObject.addProperty("x", (Number)this.t());
        jsonObject.addProperty("y", (Number)this.k());
        jsonObject.addProperty("minimized", Boolean.valueOf(this.z()));
        jsonObject.addProperty("visible", Boolean.valueOf(this.e()));
        if (this.field_1) {
            jsonObject.addProperty("pinned", Boolean.valueOf(this.ai()));
        }
        if (this.field_18 != null) {
            jsonObject.addProperty("hidden2", Boolean.valueOf(!this.field_18.Y().G()));
        }
        return jsonObject;
    }

    @Override
    public String H() {
        return this.X().E();
    }

    @Override
    public void a(boolean bl) {
        super.a(bl);
        Iterator<Class945> iterator = this.aj().v().iterator();
        block0: while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            Iterator<Class1224> iterator2 = class945.h().iterator();
            while (true) {
                if (!iterator2.hasNext()) continue block0;
                Class1224 class1224 = iterator2.next();
                class1224.a(bl);
            }
            break;
        }
        return;
    }

    public void o(boolean bl) {
        this.field_16 = bl;
    }

    public boolean ad() {
        return this.field_17;
    }

    public void k(boolean bl) {
        this.field_17 = bl;
    }

    public double j(Class282 class282) {
        return (double)class282.g() - this.q() * 0.25;
    }

    public double c(Class282 class282) {
        return -(this.q() * 0.75);
    }

    public boolean h(Class282 class282) {
        double d3 = this.j(class282);
        return this.t() > 130.0;
    }

    public double f(Class282 class282) {
        double d3 = this.j(class282);
        double d4 = this.c(class282);
        if (this.t() < d4) {
            return d4;
        }
        if (this.t() > 130.0) {
            return 130.0;
        }
        return this.t();
    }

    public void i(Class282 class282) {
        if (this.h(class282)) {
            this.a(this.f(class282));
        }
    }

    public double e(Class282 class282) {
        return -(this.X().b() * 0.75);
    }

    public double b(Class282 class282) {
        return (double)class282.h() - this.X().b() * 0.5;
    }

    public boolean d(Class282 class282) {
        double d3 = this.e(class282);
        double d4 = this.b(class282);
        return this.k() < 130.0 || this.k() > d4;
    }

    public double g(Class282 class282) {
        double d3 = this.e(class282);
        double d4 = this.b(class282);
        if (this.k() < 130.0) {
            return 130.0;
        }
        if (this.k() > d4) {
            return d4;
        }
        return this.k();
    }

    public void k(Class282 class282) {
        if (this.d(class282)) {
            this.d(this.g(class282));
        }
    }

    public Class1067 ab() {
        return this.field_11;
    }

    public void b(int n, int n6, int n10) {
    }

    @Override
    public boolean a(int n, int n6, int n10) {
        this.field_11.a(n, n6, n10);
        return super.a(n, n6, n10);
    }

    public boolean ae() {
        return this.field_20;
    }

    public void n(boolean bl) {
        this.field_20 = bl;
    }

    protected boolean method_1() {
        return this.t() >= (double)Class336.p().g() / 2.0;
    }

    public void l(boolean bl) {
        if (!bl) {
            if (this.field_4.c(this.field_12)) {
                this.field_4.a((Class945)this.field_12);
                this.field_4.c();
            }
        } else if (!this.field_4.c(this.field_12)) {
            this.field_4.b(this.field_12);
            this.field_4.c();
        }
        this.field_13 = bl;
    }

    public void W() {
    }

    public boolean a(Class282 class282) {
        boolean bl = this.h(class282);
        boolean bl2 = this.d(class282);
        return bl || bl2;
    }

    public static void a(String[] stringArray) {
        field_21 = stringArray;
    }

    public static String[] aa() {
        return field_21;
    }

    static {
        if (Class1025.aa() != null) {
            Class1025.a(new String[1]);
        }
    }
}

