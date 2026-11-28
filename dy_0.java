/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.util.Random;
import manthe.ds_0;
import manthe.sk_0;

/*
 * Renamed from manthe.Dy
 */
public class dy_0
extends ds_0<Double[], sk_0> {
    private final Random l = new Random();

    public dy_0(Object object, String string, sk_0 sk_02) {
        super(object, string, sk_02);
    }

    public static dy_0 a(Object object, String string, String string2, String string3, String string4, double d3, double d4, double d5, double d6, double d7) {
        sk_0 sk_02 = new sk_0(d6, d3, d7, string3, string4, string2);
        sk_02.b(7.0);
        sk_02.f(d5);
        sk_02.h(d4);
        dy_0 dy_02 = new dy_0(object, string, sk_02);
        dy_02.a(new Double[]{d4, d5});
        sk_02.a(dy_02);
        return dy_02;
    }

    public static dy_0 a(Object object, String string, String string2, String string3, double d3, double d4, double d5, double d6) {
        sk_0 sk_02 = new sk_0(d6, d3, 0.1, string2, " " + string3, string);
        sk_02.b(7.0);
        sk_02.f(d5);
        sk_02.h(d4);
        dy_0 dy_02 = new dy_0(object, string, sk_02);
        dy_02.a(new Double[]{d4, d5});
        sk_02.a(dy_02);
        return dy_02;
    }

    public static dy_0 a(Object object, String string, String string2, String string3, double d3, double d4, double d5, double d6, double d7) {
        sk_0 sk_02 = new sk_0(d6, d3, d7, string2, " " + string3, string);
        sk_02.b(7.0);
        sk_02.f(d5);
        sk_02.h(d4);
        dy_0 dy_02 = new dy_0(object, string, sk_02);
        dy_02.a(new Double[]{d4, d5});
        sk_02.a(dy_02);
        return dy_02;
    }

    public static dy_0 a(Object object, String string, String string2, String string3, double d3, double d4, double d5, double d6, double d7, String string4) {
        sk_0 sk_02 = new sk_0(d6, d3, d7, string2, " " + string3, string);
        sk_02.b(7.0);
        sk_02.f(d5);
        sk_02.h(d4);
        dy_0 dy_02 = new dy_0(object, string, sk_02);
        sk_02.a(dy_02);
        dy_02.a(new Double[]{d4, d5});
        sk_02.b(string4);
        return dy_02;
    }

    public Double[] v() {
        return new Double[]{((sk_0)this.c()).F(), ((sk_0)this.c()).z()};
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
            ((sk_0)this.c()).h(doubleArray[0]);
            ((sk_0)this.c()).f(doubleArray[1]);
        } else {
            ((sk_0)this.c()).g(doubleArray[0]);
            ((sk_0)this.c()).i(doubleArray[1]);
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
        this.a(new Double[]{d3, d4});
        return true;
    }

    public String r() {
        return ((sk_0)this.c()).B().b(this.v()[0]);
    }

    public String u() {
        return ((sk_0)this.c()).B().b(this.v()[1]);
    }

    public double t() {
        double d3 = this.v()[0];
        double d4 = this.v()[1];
        return d3 + (d4 - d3) * this.l.nextDouble();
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

