/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import manthe.Class1289;
import manthe.Class1297;
import manthe.Class1331;
import manthe.Class1335;
import manthe.Class15;
import manthe.Class191;
import manthe.Class192;
import manthe.Class424;
import manthe.Class455;
import manthe.Class480;
import manthe.Class506;
import manthe.Class525;

public class Class1285
extends Class1335 {
    private final List<Class424> field_0 = Arrays.asList(new Class191(276).a(), new Class191(278).a(), new Class191(279).a(), new Class191(261).a(), new Class191(364).a(), new Class191(368).a(), new Class191(332).a(), new Class191(344).a(), new Class191(346).a(), new Class191(322).a(), new Class191(322).a(1).a(), new Class191(326).a(), new Class191(327).a(), new Class191(373).a(16421).a(), new Class191(373).a(16449).a(), new Class191(373).a(8258).a(), new Class191(373).a(8259).a(), new Class191(373).a(16388).a(), new Class191(282).a(), new Class191(1).a());
    private List<Class424> field_1 = new ArrayList<Class424>();
    private Class1289 field_2;

    public Class1285(Class1289 class1289) {
        this.field_2 = class1289;
        this.P = false;
        this.W().e(false);
        this.W().c(false);
        this.W().b(false);
        this.a(false);
        this.method_0();
        this.m();
    }

    /*
     * Unable to fully structure code
     */
    private void method_0() {
        var1_1 = Class455.j().f().iterator();
        block0: while (true) {
            if (!var1_1.hasNext()) {
                return;
            }
            var2_2 = var1_1.next();
            if (Class192.c() == 13) {
                var3_3 = Class455.j().a(var2_2);
            } else {
                var4_4 = new Class525(var2_2);
                var3_3 = Class455.j().a(var4_4.a());
            }
            if (!Class15.field_27.isInstance(var3_3)) continue;
            var4_4 = new Class455(var3_3);
            var5_5 = new ArrayList<E>();
            if (Class192.c() >= 23) {
                var5_5 = (List)Class480.f().a();
            }
            var4_4.a((Class455)var4_4, var5_5);
            var6_6 = var5_5.iterator();
            while (true) {
                if (var6_6.hasNext()) ** break;
                continue block0;
                var7_7 = var6_6.next();
                var8_8 = new Class424(var7_7);
                if (var8_8.k().h() == 62) continue;
                this.field_1.add(var8_8);
            }
            break;
        }
    }

    public void m() {
        this.J();
        List<Class424> list = this.field_2.n() != null && this.field_2.n().length() > 0 ? this.n() : this.field_0;
        int n = 0;
        while (n < list.size()) {
            int n6 = n;
            this.a((Class1297)new Class1331(Class1285.b.field_15, Class1285.b.field_16, list.get(n)).c(new Class506(this, list, n6)), n > 0 && (n + 1) % 9 == 0 ? "wrap" : "");
            ++n;
        }
        return;
    }

    public List<Class424> n() {
        ArrayList<Class424> arrayList = new ArrayList<Class424>();
        Iterator<Class424> iterator = this.field_1.iterator();
        while (iterator.hasNext()) {
            Class424 class424 = iterator.next();
            if (!class424.j().toLowerCase(Locale.ROOT).contains(this.field_2.n().toLowerCase(Locale.ROOT))) continue;
            arrayList.add(class424);
        }
        return arrayList;
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    @Override
    public String ad() {
        return "hotbarbrowser";
    }

    static Class1289 method_1(Class1285 class1285) {
        return class1285.field_2;
    }
}

