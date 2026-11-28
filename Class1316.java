/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1217;
import manthe.Class1262;
import manthe.Class1286;
import manthe.Class1297;
import manthe.Class1302;
import manthe.Class1314;
import manthe.Class1323;
import manthe.Class1330;
import manthe.Class1516;
import manthe.Class161;
import manthe.Class250;
import manthe.Class282;
import manthe.Class336;
import manthe.Class86;
import manthe.Class917;
import org.lwjgl.input.Mouse;

public abstract class Class1316
extends Class1314
implements Class161 {
    private boolean field_0;
    private Class86 field_1;
    protected boolean field_2;
    protected boolean field_3 = true;
    private boolean field_4;
    private boolean field_5 = true;
    private List<Class1316> field_6;
    private Class1323 field_7 = new Class1323("Frame", this.I());
    private static String[] field_8;

    public Class1316() {
        this.field_7.c(new Class1262(this));
        this.field_7.d(10.0);
    }

    public abstract String ad();

    @Override
    public void a() {
        if (!this.b()) {
            return;
        }
        this.method_0();
        super.a();
        if (this.Y() != null && this.field_7.b()) {
            this.field_7.b(this.ad());
            this.field_7.b(this.field_7.e() + 10.0);
            Class282 class282 = Class336.p();
            this.field_7.c(this.g(class282));
            this.field_7.a(this.f(class282));
        }
    }

    @Override
    public void k() {
        if (!this.ai()) {
            return;
        }
        super.k();
    }

    @Override
    public void a(Class1217 class1217) {
        if (this.Y() == null || !this.b()) {
            return;
        }
        if (this.field_3 && class1217.c().equals((Object)Class250.LEFT_CLICK) && this.Y().q().b(class1217.a(), class1217.b())) {
            this.field_1 = Class917.b();
            this.field_2 = true;
            this.h(false);
        }
    }

    @Override
    public void S() {
    }

    @Override
    public double g() {
        return this.W().d();
    }

    @Override
    public double h() {
        return this.W().c();
    }

    private void method_0() {
        if (!this.field_2 || this.field_4) {
            return;
        }
        if (!Mouse.isButtonDown((int)Class250.LEFT_CLICK.ordinal())) {
            this.field_2 = false;
            this.h(true);
            this.M();
            return;
        }
        Class86 class86 = Class917.b();
        double d3 = class86.field_0 - this.field_1.field_0;
        double d4 = class86.field_1 - this.field_1.field_1;
        this.field_1 = class86;
        this.method_1(130.0, d4);
    }

    private void method_1(double d3, double d4) {
        this.c(this.d() + d3);
        this.a(this.c() + d4);
        Iterator<Class1297> iterator = this.w().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            class1297.c(class1297.d() + d3);
            class1297.a(class1297.c() + d4);
            if (!(class1297 instanceof Class1316)) continue;
            ((Class1316)class1297).method_1(d3, d4);
        }
        return;
    }

    public void a(double d3, double d4) {
        this.c(d3);
        this.a(d4);
        this.M();
    }

    public void ac() {
        Class1516.a(this);
    }

    public void aa() {
        if (this.b()) {
            Class1516.a(this.getClass());
        }
    }

    public double e(Class282 class282) {
        return -(this.Y().f() * 0.75);
    }

    public double k(Class282 class282) {
        return (double)class282.h() - this.Y().f() * 0.5;
    }

    public double i(Class282 class282) {
        return (double)class282.g() - this.e() * 0.25;
    }

    public double c(Class282 class282) {
        return -(this.e() * 0.75);
    }

    public double g(Class282 class282) {
        double d3 = this.i(class282);
        double d4 = this.c(class282);
        if (this.d() < d4) {
            return d4;
        }
        if (this.d() > 130.0) {
            return 130.0;
        }
        return this.d();
    }

    public double f(Class282 class282) {
        double d3 = this.e(class282);
        double d4 = this.k(class282);
        if (this.c() < 130.0) {
            return 130.0;
        }
        if (this.c() > d4) {
            return d4;
        }
        return this.c();
    }

    public boolean h(Class282 class282) {
        double d3 = this.i(class282);
        double d4 = this.c(class282);
        return this.d() < d4 || this.d() > 130.0;
    }

    public boolean a(Class282 class282) {
        double d3 = this.e(class282);
        double d4 = this.k(class282);
        return this.c() < 130.0 || this.c() > d4;
    }

    public void b(Class282 class282) {
        if (this.Y() == null) {
            return;
        }
        if (this.h(class282)) {
            this.c(this.g(class282));
        }
    }

    public void d(Class282 class282) {
        if (this.Y() == null) {
            return;
        }
        if (this.a(class282)) {
            this.a(this.f(class282));
        }
    }

    public boolean j(Class282 class282) {
        if (this instanceof Class1330 || this instanceof Class1286 || this instanceof Class1302) {
            return false;
        }
        if (this.Y() == null) {
            return false;
        }
        return this.h(class282) || this.a(class282);
    }

    public boolean ai() {
        return this.field_0;
    }

    public boolean af() {
        return this.field_4;
    }

    public boolean ab() {
        return this.field_3;
    }

    public Class1323 aj() {
        return this.field_7;
    }

    @Override
    public void a(boolean bl) {
        super.a(bl);
        this.field_2 = false;
        if (!this.field_4) {
            return;
        }
        if (!bl && this.field_6 != null) {
            for (Class1316 class1316 : this.field_6) {
                class1316.a(true);
            }
        }
        if (bl) {
            this.field_6 = new ArrayList<Class1316>();
            for (Class1316 class1316 : Class1516.T()) {
                if (class1316.equals(this) || !class1316.b()) continue;
                this.field_6.add(class1316);
                class1316.a(false);
            }
        }
        Iterator<Class1316> iterator = Class336.p();
        this.a((double)((Class282)((Object)iterator)).g() / 2.0 - this.e() / 2.0, (double)((Class282)((Object)iterator)).h() / 2.0 - this.f() / 2.0);
    }

    public void l(boolean bl) {
        this.field_0 = bl;
    }

    public void m(boolean bl) {
        this.field_4 = bl;
    }

    public void j(boolean bl) {
        this.field_5 = bl;
    }

    public void k(boolean bl) {
        this.field_3 = bl;
    }

    @Override
    public void c(double d3) {
        super.c(Math.floor(d3));
    }

    @Override
    public void a(double d3) {
        super.a(Math.floor(d3));
    }

    @Override
    public JsonObject l() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("title", this.ad());
        jsonObject.addProperty("x", (Number)this.d());
        jsonObject.addProperty("y", (Number)this.c());
        jsonObject.addProperty("visible", Boolean.valueOf(this.b()));
        jsonObject.addProperty("pinned", Boolean.valueOf(this.ai()));
        return jsonObject;
    }

    @Override
    public void a(JsonObject jsonObject) {
        if (jsonObject.get("x") != null && !jsonObject.get("x").isJsonNull()) {
            this.c(jsonObject.get("x").getAsDouble());
            this.M();
        }
        if (jsonObject.get("y") != null && !jsonObject.get("y").isJsonNull()) {
            this.a(jsonObject.get("y").getAsDouble());
            this.M();
        }
        if (jsonObject.get("pinned") != null && !jsonObject.get("pinned").isJsonNull()) {
            this.l(jsonObject.get("pinned").getAsBoolean());
        }
        if (!this.field_5) {
            this.a(false);
        } else if (jsonObject.get("visible") != null && !jsonObject.get("visible").isJsonNull()) {
            this.a(jsonObject.get("visible").getAsBoolean());
        }
    }

    public boolean ag() {
        return this.field_5;
    }

    public static void b(String[] stringArray) {
        field_8 = stringArray;
    }

    public static String[] ae() {
        return field_8;
    }

    static {
        if (Class1316.ae() == null) {
            Class1316.b(new String[2]);
        }
    }
}

