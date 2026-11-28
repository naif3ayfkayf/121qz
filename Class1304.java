/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import manthe.Class106;
import manthe.Class1217;
import manthe.Class1290;
import manthe.Class1291;
import manthe.Class1297;
import manthe.Class1308;
import manthe.Class1309;
import manthe.Class1327;
import manthe.Class1333;
import manthe.Class1336;
import manthe.Class1337;
import manthe.Class1340;
import manthe.Class1358;
import manthe.Class1368;
import manthe.Class1372;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class39;
import manthe.Class938;

public class Class1304
extends Class1336 {
    private Class1368 field_0;

    public Class1304() {
        super(Class106.field_0);
        this.a(Class1304.b.field_13);
        this.c(100.0);
        this.a(100.0);
        this.W().e(false);
        this.W().b("wrap");
        this.field_0 = new Class1368(this);
        this.a(this.field_0);
        this.ar();
    }

    private void method_0() {
        this.a((Class1297)new Class1340(Class1304.b.field_16), new Object[0]);
        this.a((Class1297)new Class1291("Combat", "newcombat"), new Object[0]);
        this.a((Class1297)new Class1291("Blatant", "newblatant"), new Object[0]);
        this.a((Class1297)new Class1291("Render", "newrender"), new Object[0]);
        this.a((Class1297)new Class1291("Utility", "newutility"), new Object[0]);
        this.a((Class1297)new Class1291("World", "newworld"), new Object[0]);
        this.a((Class1297)new Class1291("Minigames", "minigames"), new Object[0]);
        this.a((Class1297)new Class1372("MISC"), new Object[0]);
        this.a((Class1297)new Class1340(Class1304.b.field_16), new Object[0]);
        this.a((Class1297)new Class1291("Friends", null, Class1308.class).c(new Class39(this, Class1308.class)), new Object[0]);
        this.a((Class1297)new Class1291("Profiles", null, Class1333.class).c(new Class39(this, Class1333.class)), new Object[0]);
        this.a((Class1297)new Class1291("Macros", null, Class1290.class).c(new Class39(this, Class1290.class)), new Object[0]);
        this.a((Class1297)new Class1340(Class1304.b.field_16), new Object[0]);
        this.a((Class1297)new Class1358(), new Object[0]);
    }

    public void ar() {
        this.J();
        if (!Class1516.field_2.field_24.v().equals(Class1516.field_2.field_22) || this.field_0.n().N().length() <= 0) {
            this.method_0();
        } else {
            for (Class1405 class1405 : Class938.field_6.H().e()) {
                String string;
                if (class1405.Q().equals(Class106.field_0) || !(string = class1405.H().toLowerCase()).contains(this.field_0.n().N().toLowerCase())) continue;
                Class1337 class1337 = new Class1337(this, class1405);
                this.a((Class1297)class1337, new Object[0]);
                class1337.R();
            }
        }
    }

    @Override
    public void a(JsonObject jsonObject) {
        super.a(jsonObject);
        this.ar();
        Class1516.an();
    }

    @Override
    public void b(Class1217 class1217) {
        Class1309 class1309 = Class1516.b(Class1309.class);
        if (class1309.m() == 3 || class1309.m() == 4) {
            return;
        }
        if (class1309.b()) {
            class1309.a(3);
            class1309.ac();
            return;
        }
        super.b(class1217);
    }

    @Override
    public void E() {
        if (Class1516.b(Class1309.class).b()) {
            return;
        }
        super.E();
    }

    @Override
    public void j() {
        Class1327 class1327 = Class1516.b(Class1327.class);
        if (class1327.b()) {
            this.a(false);
            this.a(class1327.d(), class1327.c());
        } else if (!this.b() && !Class1516.aq()) {
            this.a(true);
        }
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    @Override
    public String ad() {
        return "GUI";
    }
}

