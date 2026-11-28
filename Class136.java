/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.Random;
import manthe.Class1116;
import manthe.Class1117;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1418;
import manthe.Class1516;
import manthe.Class169;
import manthe.Class184;
import manthe.Class193;

public class Class136
extends Class169<Double, Class1117> {
    public final static int field_0 = 96;
    private final Class137 field_1;
    private final Class137 field_2;
    private final Class137 field_3;
    private final Class133 field_4;
    private final Random field_5 = new Random();
    private Color field_6;
    private boolean field_7 = false;

    public Class136(Object object, String string, Class1117 class1117) {
        super(object, string, class1117);
        ((Class1117)this.c()).b("Double click for rainbow\nShift click to switch between hue, brightness, and saturation");
        this.field_1 = Class137.a(object, string + " hue", string + " hue", class1117.E(), class1117.D(), 255.0, class1117.C());
        this.field_2 = Class137.a(object, string + " brightness", string + " brightness", class1117.E(), class1117.D(), 87.0, class1117.C());
        this.field_3 = Class137.a(object, string + " saturation", string + " saturation", class1117.E(), class1117.D(), 255.0, class1117.C());
        this.field_4 = Class133.a(object, string + " rainbow", string + " rainbow", false);
    }

    public static Class136 a(Object object, String string, double d3) {
        Class1117 class1117 = new Class1117(96.0, 0.0, "", "", string);
        class1117.c(92.0);
        class1117.b(7.0);
        Class136 class136 = new Class136(object, string, class1117);
        class136.a(130.0);
        class1117.a(class136);
        class1117.f(130.0);
        double d4 = class1117.B() / 96.0;
        class136.u().a(d4 * 100.0);
        return class136;
    }

    public static Class136 a(Object object, String string, Color color) {
        float[] fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        float f10 = fArray[0];
        float f11 = fArray[1];
        float f12 = fArray[2];
        Class136 class136 = Class136.a(object, string, f10 * 96.0f);
        class136.I().b((double)f11 * 96.0);
        class136.z().b((double)f12 * 96.0);
        class136.I().a((double)(f11 * 96.0f) * 100.0);
        class136.z().a((double)(f12 * 96.0f) * 100.0);
        class136.field_6 = color;
        return class136;
    }

    @Override
    public void q() {
        super.q();
        if (this.field_6 != null) {
            float[] fArray = Color.RGBtoHSB(this.field_6.getRed(), this.field_6.getGreen(), this.field_6.getBlue(), null);
            float f10 = fArray[0];
            float f11 = fArray[1];
            float f12 = fArray[2];
            this.u().b((double)f10 * 96.0);
            this.I().b((double)f11 * 96.0);
            this.z().b((double)f12 * 96.0);
            this.field_7 = false;
        }
    }

    public Double x() {
        return ((Class1117)this.c()).B();
    }

    @Override
    public void b(Color color) {
        float[] fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        ((Class1117)this.c()).f(fArray[0] * 96.0f);
        this.field_3.b((double)fArray[1] * 96.0);
        this.field_2.b((double)fArray[2] * 96.0);
    }

    @Override
    public void b(boolean bl) {
        if (!((Class1117)this.c()).p().equals(this)) {
            ((Class1117)this.c()).p().b(bl);
        }
        super.b(bl);
        this.field_1.b(bl);
        this.field_2.b(bl);
        this.field_3.b(bl);
    }

    @Override
    public void a(Double d3) {
        if (this.b() == null) {
            this.a(d3);
        }
        ((Class1117)this.c()).f(d3);
        this.d();
    }

    public void t() {
        this.a(Class193.a(this.field_5, ((Class1117)this.c()).D(), ((Class1117)this.c()).C()));
    }

    @Override
    public void a(String string) {
        this.a(Double.parseDouble(string));
    }

    public Class184 K() {
        return ((Class1117)this.c()).X();
    }

    public int s() {
        return Color.HSBtoRGB(this.w(), this.v(), this.r());
    }

    public boolean J() {
        return this.field_4.u();
    }

    public void d(boolean bl) {
        this.field_4.a((Boolean)bl);
    }

    public void y() {
        this.a(this.x() + Class1516.field_2.field_14.a());
        if (this.x() >= ((Class1117)this.c()).C()) {
            this.a(((Class1117)this.c()).D());
        }
    }

    public void L() {
        if (this.field_7 && this.J()) {
            double d3 = this.field_1.a();
            this.b(Class1418.a(this.w(), this.r(), this.v()));
            this.field_1.b(d3);
        }
    }

    public float w() {
        return this.field_1.a().floatValue() / (float)((Class1116)this.field_1.c()).C();
    }

    public float v() {
        return this.field_3.a().floatValue() / (float)((Class1116)this.field_3.c()).C();
    }

    public float r() {
        return this.field_2.a().floatValue() / (float)((Class1116)this.field_2.c()).C();
    }

    public Class137 u() {
        return this.field_1;
    }

    public Class137 z() {
        return this.field_2;
    }

    public Class137 I() {
        return this.field_3;
    }

    @Override
    public JsonObject m() {
        JsonObject jsonObject = super.m();
        jsonObject.addProperty("hue", (Number)this.field_1.a());
        jsonObject.addProperty("saturation", (Number)this.field_3.a());
        jsonObject.addProperty("brightness", (Number)this.field_2.a());
        jsonObject.addProperty("rainbow", this.field_4.u());
        return jsonObject;
    }

    @Override
    public boolean a(JsonObject jsonObject) {
        if (!super.a(jsonObject)) {
            return false;
        }
        if (jsonObject.has("hue")) {
            this.field_1.b(jsonObject.get("hue").getAsDouble());
        }
        if (jsonObject.has("saturation")) {
            this.field_3.b(jsonObject.get("saturation").getAsDouble());
        }
        if (jsonObject.has("brightness")) {
            this.field_2.b(jsonObject.get("brightness").getAsDouble());
        }
        if (jsonObject.has("rainbow")) {
            this.field_4.a((Boolean)jsonObject.get("rainbow").getAsBoolean());
        }
        return true;
    }

    public boolean a(Color color) {
        return Math.abs(color.getRed() - this.K().getRed()) < 2 && Math.abs(color.getGreen() - this.K().getGreen()) < 2 && Math.abs(color.getBlue() - this.K().getBlue()) < 2;
    }

    public void e(boolean bl) {
        this.field_7 = bl;
    }

    public boolean a() {
        return this.field_7;
    }

    @Override
    public void b(Object object) {
        this.a((Double)object);
    }

    @Override
    public Object n() {
        return this.x();
    }
}

