/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import manthe.Class1046;
import manthe.Class1066;
import manthe.Class1072;
import manthe.Class130;
import manthe.Class1417;
import manthe.Class15;
import manthe.Class192;
import manthe.Class412;
import manthe.Class422;
import manthe.Class424;
import manthe.Class446;
import manthe.Class452;
import manthe.Class455;
import manthe.Class470;
import manthe.Class480;
import manthe.Class482;
import manthe.Class865;
import manthe.Class953;
import manthe.Class969;
import manthe.Class991;

public class Class191 {
    private int field_0;
    private int field_1 = 0;
    private boolean field_2;
    private boolean field_3;
    private boolean field_4;
    private Class1066 field_5;
    private Class1046 field_6;
    private Class991 field_7;
    private Class991 field_8;

    public Class191(int n) {
        this.field_0 = n;
        this.method_0();
    }

    private void method_0() {
        this.field_5 = new Class1066(false);
        this.field_5.a(new Class130(0.0, 0.0, 3, 1, new Class969(0, 0, 2, 0)));
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(0.0, 0.0, 2, 1, new Class969(2, 22, 2, 0)));
        this.field_6 = new Class1046(0, false);
        this.field_6.i(false);
        this.field_6.b(22.0);
        this.field_6.c(22.0);
        class1066.b(this.field_6);
        this.field_5.b(class1066);
        Class1072 class1072 = new Class1072("", Class865.field_1, 0.75);
        class1072.c(65.0);
        class1072.b(20.0);
        class1072.d(true);
        this.field_5.b(class1072);
        class1072.a(new Class953(this, class1072));
        Class1066 class10662 = new Class1066(false);
        class10662.a(new Class130(0.0, 0.0, 5000, 1, new Class969(2, 2, 2, 2)));
        this.field_5.b(class10662);
        this.field_7 = new Class991("Prioritize strongest", 10.0);
        this.field_7.b(10.0);
        this.field_7.a().a(new Class1417(this));
        this.field_7.g(this.field_3);
        this.field_8 = new Class991("Allow any of type", 10.0);
        this.field_8.b(10.0);
        this.field_8.a().a(new Class482(this));
        this.field_8.g(this.field_4);
        Class455 class455 = this.g();
        if (class455.d()) {
            List list = new ArrayList();
            if (Class192.c() >= 23) {
                list = (List)Class480.f().a();
            }
            class455.a(class455, list);
            if (list.size() <= 1) {
                this.field_2 = true;
            }
            if (class455.a(Class15.field_116) || class455.a(Class15.field_43) || class455.a(Class15.field_115) || class455.a(Class15.field_42)) {
                class10662.b(this.field_7);
            }
            if (class455.a(Class15.field_116) || class455.a(Class15.field_43) || class455.a(Class15.field_42) || class455.a(Class15.field_86)) {
                class10662.b(this.field_8);
            }
            if (class455.a(Class15.field_28)) {
                this.field_3 = true;
            }
        }
    }

    public Class1066 d() {
        return this.field_5;
    }

    public int c() {
        return this.field_0;
    }

    public Class455 g() {
        return Class455.a(this.c());
    }

    public int h() {
        return this.field_1;
    }

    public Class191 a(int n) {
        this.field_1 = n;
        return this;
    }

    private Class470 method_1(Class455 class455) {
        Class470 class470 = null;
        if (class455.a(Class15.field_116)) {
            class470 = new Class412(class455.a()).m();
        }
        if (class455.a(Class15.field_43)) {
            class470 = new Class446(class455.a()).k();
        }
        return class470;
    }

    public boolean b(Class424 class424) {
        if (class424.d()) {
            Class455 class455 = class424.k();
            if (class455.h() == this.c()) {
                if (this.field_2 || class424.m() == this.field_1) {
                    return true;
                }
                if (class455.a(Class15.field_28)) {
                    Class452 class452 = new Class452(this.g());
                    Class452 class4522 = new Class452(class424.k());
                    Class424 class4242 = Class424.a(class452);
                    class4242.a(this.field_1);
                    List<Class422> list = class452.f(class4242);
                    List<Class422> list2 = class4522.f(class424);
                    if (Boolean.compare(Class452.d(class4242), Class452.d(class424)) == 0 && list.size() > 0) {
                        Class422 class422 = list.get(0);
                        for (Class422 class4222 : list2) {
                            if (class4222.g() != class422.g()) continue;
                            return true;
                        }
                    }
                }
            }
            if (this.field_4) {
                return class455.a().getClass().equals(this.g().a().getClass());
            }
        }
        return false;
    }

    public boolean e() {
        return this.field_3;
    }

    public JsonObject b() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("item-id", (Number)this.field_0);
        jsonObject.addProperty("meta", (Number)this.field_1);
        jsonObject.addProperty("anyMeta", Boolean.valueOf(this.field_2));
        jsonObject.addProperty("anyMaterial", Boolean.valueOf(this.field_4));
        jsonObject.addProperty("onlyBest", Boolean.valueOf(this.field_3));
        return jsonObject;
    }

    public void a(JsonObject jsonObject) {
        if (jsonObject.get("item-id") != null) {
            this.field_0 = jsonObject.get("item-id").getAsInt();
        }
        if (jsonObject.get("meta") != null) {
            this.field_1 = jsonObject.get("meta").getAsInt();
        }
        if (jsonObject.get("anyMeta") != null) {
            this.field_2 = jsonObject.get("anyMeta").getAsBoolean();
        }
        if (jsonObject.get("anyMaterial") != null) {
            this.field_4 = jsonObject.get("anyMaterial").getAsBoolean();
        }
        if (jsonObject.get("onlyBest") != null) {
            this.field_3 = jsonObject.get("onlyBest").getAsBoolean();
        }
        this.method_0();
    }

    public Class424 a() {
        Class455 class455 = Class455.a(this.field_0);
        if (class455.e()) {
            return null;
        }
        Class424 class424 = Class424.a(class455);
        if (class424.d()) {
            class424.a(this.h());
        }
        return class424;
    }

    public static Class191 a(Class424 class424) {
        if (class424.e()) {
            return new Class191(0);
        }
        Class191 class191 = new Class191(class424.k().h());
        class191.a(class424.m());
        return class191;
    }

    static Class1046 method_2(Class191 class191) {
        return class191.field_6;
    }

    static int method_3(Class191 class191) {
        return class191.field_1;
    }

    static Class991 method_4(Class191 class191) {
        return class191.field_7;
    }

    static boolean method_5(Class191 class191, boolean bl) {
        class191.field_3 = bl;
        return class191.field_3;
    }

    static Class991 method_6(Class191 class191) {
        return class191.field_8;
    }

    static boolean method_7(Class191 class191, boolean bl) {
        class191.field_4 = bl;
        return class191.field_4;
    }
}

