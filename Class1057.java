/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1066;
import manthe.Class1072;
import manthe.Class1127;
import manthe.Class126;
import manthe.Class131;
import manthe.Class44;
import manthe.Class53;
import manthe.Class865;
import manthe.Class895;
import manthe.Class945;
import manthe.Class969;

public class Class1057
extends Class1025 {
    private Class1066 field_0;
    private Class1066 field_1;
    private Class1030 field_2;
    private Class1030 field_3;

    public Class1057() {
        super("Public Publish Profiles", false);
        this.aj().a(new Class126(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.method_1();
        this.method_2();
        this.c(90.0);
        this.b(20.0);
        this.a(new Class131(this));
    }

    private void method_0(Class1030 class1030) {
        Iterator<Class945> iterator = class1030.A().v().iterator();
        while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            if (!(class945 instanceof Class1127)) continue;
            iterator.remove();
        }
        return;
    }

    private void method_1() {
        this.field_1 = new Class1066(false);
        this.field_1.a(new Class126(0.0, 0.0, 5000, 1, new Class969(0, 2, 0, 0)));
        this.d(this.field_1);
        Class1072 class1072 = new Class1072("Your Private Profiles:", Class865.field_1, 0.7);
        class1072.c(85.0);
        class1072.b(12.0);
        this.field_1.b(class1072);
        this.field_3 = new Class1030(false);
        this.field_3.c(100.0);
        this.field_3.b(70.0);
        this.d(this.field_3);
    }

    private void method_2() {
        this.field_0 = new Class1066(false);
        this.field_0.a(new Class126(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.d(this.field_0);
        Class1072 class1072 = new Class1072("Your Public Profiles:", Class865.field_1, 0.7);
        class1072.b("");
        class1072.a(new Class53(this, class1072));
        class1072.c(85.0);
        class1072.b(12.0);
        this.field_0.b(class1072);
        this.field_2 = new Class1030(false);
        this.field_2.c(100.0);
        this.field_2.b(70.0);
        this.d(this.field_2);
        int n = 0;
        while (n < 25) {
            Class44 class44 = new Class44("public  " + n, "6.9");
            Class1127 class1127 = new Class1127(class44, 85.0);
            this.field_2.d(class1127);
            this.field_2.c();
            ++n;
        }
        return;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void c(double var1_1) {
        super.c(var1_1);
        var3_2 = this.aj().v().iterator();
        block0: while (true) {
            if (!var3_2.hasNext()) {
                return;
            }
            var4_3 = var3_2.next();
            var4_3.c(var1_1);
            if (!(var4_3 instanceof Class1030)) continue;
            var5_4 = (Class1030)var4_3;
            var6_5 = var5_4.A().v().iterator();
            while (true) {
                if (var6_5.hasNext()) ** break;
                continue block0;
                var7_6 = var6_5.next();
                var7_6.c(var1_1 - 4.0);
            }
            break;
        }
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_2.b((d3 -= 24.0) * 0.5);
        this.field_3.b(d3 * 0.5);
        this.field_0.b(12.0);
        this.field_1.b(12.0);
    }

    @Override
    public void c() {
        this.d(false);
        this.f(false);
        this.Z().a(false);
        this.a(Class895.field_6.t() + Class895.field_6.q() + 3.0);
        this.d(Class895.field_6.k());
        this.b(Class895.field_6.b());
        super.c();
    }

    @Override
    public void c(boolean bl) {
        super.c(false);
    }

    public void b(Class44 class44) {
        if (class44.r().equalsIgnoreCase("default")) {
            return;
        }
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class126(0.0, 0.0, 1, 1, new Class969(1, 2, 1, 2)));
        Class1127 class1127 = new Class1127(class44, 85.0);
        class1066.b(class1127);
        if (class44.k()) {
            this.field_2.d(class1066);
            this.field_2.c();
        } else {
            this.field_3.d(class1066);
            this.field_3.c();
        }
    }

    public void a(Class44 class44) {
        Class1127 class1127;
        Class1066 class1066;
        Class945 class945 = null;
        for (Class945 class9452 : this.field_3.A().v()) {
            if (!(class9452 instanceof Class1066) || (class1066 = (Class1066)class9452).v().isEmpty() || !(class1066.v().get(0) instanceof Class1127) || !(class1127 = (Class1127)class1066.v().get(0)).a().l().toString().equalsIgnoreCase(class44.l().toString())) continue;
            class945 = class9452;
        }
        if (class945 == null) {
            for (Class945 class9452 : this.field_2.A().v()) {
                if (!(class9452 instanceof Class1066) || (class1066 = (Class1066)class9452).v().isEmpty() || !(class1066.v().get(0) instanceof Class1127) || !(class1127 = (Class1127)class1066.v().get(0)).a().l().toString().equalsIgnoreCase(class44.l().toString())) continue;
                class945 = class9452;
            }
        }
        if (class945 != null) {
            this.field_3.A().a(class945);
            this.field_3.c();
            this.field_2.A().a(class945);
            this.field_2.c();
        }
    }

    public Class1030 ao() {
        return this.field_2;
    }

    public Class1030 am() {
        return this.field_3;
    }

    static Class1030 method_3(Class1057 class1057) {
        return class1057.field_2;
    }

    static void method_4(Class1057 class1057, Class1030 class1030) {
        class1057.method_0(class1030);
    }

    static Class1030 method_5(Class1057 class1057) {
        return class1057.field_3;
    }
}

