/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.util.Random;
import manthe.Class1131;
import manthe.Class169;

public class Class175
extends Class169<Double[], Class1131> {
    private final Random field_0 = new Random();

    public Class175(Object object, String string, Class1131 class1131) {
        super(object, string, class1131);
    }

    public static Class175 a(Object object, String string, String string2, String string3, String string4, double d3, double d4, double d5, double d6, double d7) {
        Class1131 class1131 = new Class1131(d6, d3, d7, string3, string4, string2);
        class1131.b(7.0);
        class1131.f(d5);
        class1131.h(d4);
        Class175 class175 = new Class175(object, string, class1131);
        class175.a(new Double[]{d4, d5});
        class1131.a(class175);
        return class175;
    }

    public static Class175 a(Object object, String string, String string2, String string3, double d3, double d4, double d5, double d6) {
        Class1131 class1131 = new Class1131(d6, d3, 0.1, string2, " " + string3, string);
        class1131.b(7.0);
        class1131.f(d5);
        class1131.h(d4);
        Class175 class175 = new Class175(object, string, class1131);
        class175.a(new Double[]{d4, d5});
        class1131.a(class175);
        return class175;
    }

    public static Class175 a(Object object, String string, String string2, String string3, double d3, double d4, double d5, double d6, double d7) {
        Class1131 class1131 = new Class1131(d6, d3, d7, string2, " " + string3, string);
        class1131.b(7.0);
        class1131.f(d5);
        class1131.h(d4);
        Class175 class175 = new Class175(object, string, class1131);
        class175.a(new Double[]{d4, d5});
        class1131.a(class175);
        return class175;
    }

    public static Class175 a(Object object, String string, String string2, String string3, double d3, double d4, double d5, double d6, double d7, String string4) {
        Class1131 class1131 = new Class1131(d6, d3, d7, string2, " " + string3, string);
        class1131.b(7.0);
        class1131.f(d5);
        class1131.h(d4);
        Class175 class175 = new Class175(object, string, class1131);
        class1131.a(class175);
        class175.a(new Double[]{d4, d5});
        class1131.b(string4);
        return class175;
    }

    public Double[] v() {
        return new Double[]{((Class1131)this.c()).F(), ((Class1131)this.c()).z()};
    }

    @Override
    public void a(Double[] doubleArray) {
        if (this.b() == null) {
            this.a(doubleArray);
        }
        boolean bl = true;
        if (this.s() == ((Double[])this.b())[0].doubleValue() && this.w() == ((Double[])this.b())[1].doubleValue()) {
            bl = false;
        }
        if (bl) {
            ((Class1131)this.c()).h(doubleArray[0]);
            ((Class1131)this.c()).f(doubleArray[1]);
        } else {
            ((Class1131)this.c()).g(doubleArray[0]);
            ((Class1131)this.c()).i(doubleArray[1]);
        }
        this.d();
    }

    @Override
    public void a(String string) {
    }

    @Override
    public JsonObject m() {
        JsonObject jsonObject = super.m();
        jsonObject.remove("value");
        jsonObject.addProperty("minimum", (Number)this.v()[0]);
        jsonObject.addProperty("maximum", (Number)this.v()[1]);
        return jsonObject;
    }

    @Override
    public boolean a(JsonObject jsonObject) {
        if (!jsonObject.get("id").getAsString().equalsIgnoreCase(this.e())) {
            return false;
        }
        if (!jsonObject.has("minimum")) {
            return false;
        }
        double d3 = jsonObject.get("minimum").getAsDouble();
        double d4 = jsonObject.get("maximum").getAsDouble();
        this.a(new Double[]{130.0, d4});
        return true;
    }

    public String r() {
        return ((Class1131)this.c()).B().b(this.v()[0]);
    }

    public String u() {
        return ((Class1131)this.c()).B().b(this.v()[1]);
    }

    public double t() {
        double d3 = this.v()[0];
        double d4 = this.v()[1];
        return d3 + (d4 - d3) * this.field_0.nextDouble();
    }

    public double s() {
        return this.v()[0];
    }

    public double w() {
        return this.v()[1];
    }

    @Override
    public void b(Object object) {
        this.a((Double[])object);
    }

    @Override
    public Object n() {
        return this.v();
    }
}

