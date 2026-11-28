/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1046;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1085;
import manthe.Class1088;
import manthe.Class1122;
import manthe.Class1203;
import manthe.Class1272;
import manthe.Class130;
import manthe.Class15;
import manthe.Class191;
import manthe.Class192;
import manthe.Class282;
import manthe.Class336;
import manthe.Class424;
import manthe.Class455;
import manthe.Class480;
import manthe.Class525;
import manthe.Class865;
import manthe.Class897;
import manthe.Class969;

public class Class1051
extends Class1025 {
    private final HashMap<Class1046, Class1066> field_0 = new HashMap();
    private final List<Class1046> field_1 = new ArrayList<Class1046>();
    private final Class1066 field_2 = new Class1066(false);
    private final HashMap<String, Class1046> field_3 = new HashMap();
    private final List<Class191> field_4 = Arrays.asList(new Class191(276), new Class191(278), new Class191(279), new Class191(261), new Class191(364), new Class191(368), new Class191(332), new Class191(344), new Class191(346), new Class191(322), new Class191(322).a(1), new Class191(326), new Class191(327), new Class191(373).a(16421), new Class191(373).a(16449), new Class191(373).a(8258), new Class191(373).a(8259), new Class191(373).a(16388), new Class191(282), new Class191(1));
    Class1072 field_5;
    private Class1066 field_6;
    private Class1066 field_7;
    private Class1066 field_8;
    private Class1066 field_9;
    private Class1066 field_10;
    private Class1046 field_11;
    private int field_12 = 0;
    private Class1122 field_13;
    private Class1085 field_14;
    private static int field_15;

    public Class1051() {
        super("Hotbar editor", false);
        this.aj().b(new Color(45, 45, 45, 200));
        this.aj().a(new Class130(0.0, 5.0, 5000, 1, new Class969(5, 5, 5, 5)));
        this.aj().b(145.0);
        this.c(300.0);
        this.b(20.0);
        this.method_10();
        this.method_3();
        this.method_4();
        this.method_2();
    }

    private void method_0() {
        this.field_2.J();
        Iterator<Class191> iterator = this.field_4.iterator();
        while (iterator.hasNext()) {
            Class191 class191 = iterator.next();
            Class1046 class1046 = this.method_5(0);
            class1046.a(class191);
            this.field_2.b(class1046);
        }
        return;
    }

    public void a(Class1085 class1085) {
        this.field_14 = class1085;
        this.method_1();
        List<Class191> list = class1085.a();
        if (list.size() == 9) {
            for (int i = 0; i < this.field_1.size(); ++i) {
                Class1046 class1046 = this.field_1.get(i);
                Class191 class191 = list.get(i);
                class1046.a(class191);
            }
        }
        this.method_11(0);
    }

    private void method_1() {
        int n = 0;
        while (n < this.field_1.size()) {
            Class1046 class1046 = this.field_1.get(n);
            class1046.B();
            ++n;
        }
        return;
    }

    /*
     * Unable to fully structure code
     */
    private void method_2() {
        var1_1 = Class455.j().f().iterator();
        block0: while (true) {
            if (!var1_1.hasNext()) {
                return;
            }
            if (Class192.c() == 13) {
                var3_3 = (String)var1_1.next();
                var2_2 = Class455.j().a(var3_3);
            } else {
                var3_3 = new Class525(var1_1.next());
                var2_2 = Class455.j().a(var3_3.a());
            }
            if (!Class15.field_27.isInstance(var2_2)) continue;
            var3_3 = new Class455(var2_2);
            var4_4 = new ArrayList<E>();
            if (Class192.c() >= 23) {
                var4_4 = (List)Class480.f().a();
            }
            var3_3.a((Class455)var3_3, var4_4);
            var5_5 = var4_4.iterator();
            while (true) {
                if (var5_5.hasNext()) ** break;
                continue block0;
                var6_6 = var5_5.next();
                var7_7 = this.method_5(var3_3.h());
                var8_8 = new Class424(var6_6);
                var7_7.a(var8_8);
                var9_9 = var7_7.C().j().toLowerCase();
                this.field_3.put(var9_9, var7_7);
            }
            break;
        }
    }

    private void method_3() {
        this.field_6 = new Class1066(true);
        this.field_6.a(new Class130(2.0, 0.0, 1, 9, new Class969(2, 2, 2, 2)));
        this.field_6.j(false);
        this.field_6.b(new Color(45, 45, 45, 240));
        this.field_6.b(35.0);
        this.field_6.c(305.0);
        int n = 0;
        while (true) {
            if (n >= 9) {
                this.method_11(0);
                this.d(this.field_6);
                return;
            }
            Class1046 class1046 = new Class1046(0, true);
            class1046.j(false);
            class1046.b(22.0);
            class1046.c(22.0);
            class1046.b(Color.BLACK);
            Class1066 class1066 = new Class1066(false);
            class1066.a(new Class130(0.0, 0.0, 1, 1, new Class969(0, 0, 0, 0)));
            class1066.b(22.0);
            class1066.c(22.0);
            class1066.b(class1046);
            this.field_0.put(class1046, class1066);
            this.field_6.b(class1066);
            this.field_1.add(class1046);
            int n6 = n++;
            class1046.a(new Class1272(this, n6, class1046));
        }
    }

    private void method_4() {
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(2.0, 0.0, 1, 2, new Class969(0, 60, 0, 0)));
        class1066.c(305.0);
        class1066.b(20.0);
        Class1067 class1067 = new Class1067("Save & Exit", true);
        class1067.c(100.0);
        class1067.b(20.0);
        class1067.j(false);
        class1066.b(class1067);
        class1067.a(new Class897(this));
        this.d(class1066);
    }

    private Class1046 method_5(int n) {
        Class1046 class1046 = new Class1046(n, true);
        class1046.j(false);
        class1046.b(22.0);
        class1046.c(22.0);
        class1046.b(Color.BLACK);
        class1046.a(new Class1203(this, class1046));
        return class1046;
    }

    private void method_6(String string) {
        if ((string = string.toLowerCase()).equals("")) {
            this.method_0();
            return;
        }
        this.field_2.J();
        Iterator<Map.Entry<String, Class1046>> iterator = this.field_3.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Class1046> entry = iterator.next();
            String string2 = entry.getKey();
            if (!string2.contains(string)) continue;
            this.field_2.b(entry.getValue());
        }
        return;
    }

    private void method_7() {
        this.field_9 = new Class1066(true);
        this.field_9.a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.field_9.j(false);
        this.field_9.b(new Color(45, 45, 45, 240));
        this.field_9.b(100.0);
        this.field_9.c(150.0);
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(2.0, 0.0, 1, 2, new Class969(0, 0, 0, 0)));
        this.field_13 = new Class1088(this);
        this.field_13.c(100.0);
        this.field_13.b(12.0);
        this.field_13.a("Search item name");
        class1066.b(this.field_13);
        this.field_9.b(class1066);
        Class1030 class1030 = new Class1030(false);
        class1030.b(88.0);
        this.field_2.a(new Class130(2.0, 2.0, 5000, 6, new Class969(2, 2, 2, 2)));
        class1030.d(this.field_2);
        this.field_9.b(class1030);
        this.method_0();
    }

    private void method_8() {
        this.field_8 = new Class1066(true);
        this.field_8.a(new Class130(0.0, 0.0, 2, 1, new Class969(0, 0, 0, 0)));
        this.field_8.j(false);
        this.field_8.b(new Color(45, 45, 45, 240));
        this.field_8.b(100.0);
        this.field_8.c(68.0);
        this.field_5 = new Class1072("", Class865.field_0, 1.0);
        this.field_5.b(12.0);
        this.field_5.c(68.0);
        this.field_8.b(this.field_5);
        this.field_10 = new Class1066(false);
        this.field_10.a(new Class130(0.0, 0.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.field_8.b(this.field_10);
    }

    private void method_9(int n) {
        if (this.field_14 == null) {
            return;
        }
        List<Class191> list = this.field_14.a();
        Class191 class191 = list.get(n);
        this.field_5.a("Slot " + (n + 1));
        this.field_10.J();
        this.field_10.b(class191.d());
    }

    private void method_10() {
        this.field_7 = new Class1066(false);
        this.field_7.b(150.0);
        this.field_7.c(300.0);
        this.field_7.a(new Class130(5.0, 0.0, 1, 2, new Class969(0, 0, 0, 0)));
        this.method_8();
        this.method_7();
        this.field_7.b(this.field_8);
        this.field_7.b(this.field_9);
        this.d(this.field_7);
    }

    private void method_11(int n) {
        this.field_12 = n;
        this.field_11 = this.field_1.get(n);
        int n6 = 0;
        while (true) {
            if (n6 >= this.field_1.size()) {
                this.method_9(n);
                return;
            }
            Class1046 class1046 = this.field_1.get(n6);
            if (n6 != n) {
                class1046.e(0.0);
                class1046.a(a);
            } else {
                class1046.a(Color.BLACK);
            }
            ++n6;
        }
    }

    @Override
    public void c() {
        this.field_6.b(new Color(45, 45, 45, 150));
        this.d(false);
        this.f(false);
        this.Z().a(false);
        Class282 class282 = Class336.p();
        this.a((double)(class282.g() / 2) - this.q() / 2.0);
        this.d((double)(class282.h() / 2) - this.b() / 2.0);
        this.field_7.b(100.0);
        this.field_7.c(222.0);
        this.field_5.c(68.0);
        super.c();
    }

    @Override
    public void c(boolean bl) {
        super.c(false);
    }

    static void method_12(Class1051 class1051, int n) {
        class1051.method_11(n);
    }

    static Class1085 method_13(Class1051 class1051) {
        return class1051.field_14;
    }

    static void method_14(Class1051 class1051) {
        class1051.method_1();
    }

    static Class1046 method_15(Class1051 class1051) {
        return class1051.field_11;
    }

    static int method_16(Class1051 class1051) {
        return class1051.field_12;
    }

    static void method_17(Class1051 class1051, int n) {
        class1051.method_9(n);
    }

    static Class1122 method_18(Class1051 class1051) {
        return class1051.field_13;
    }

    static void method_19(Class1051 class1051, String string) {
        class1051.method_6(string);
    }

    public static void b(int n) {
        field_15 = n;
    }

    public static int an() {
        return field_15;
    }

    public static int au() {
        int n = Class1051.an();
        if (n == 0) {
            return 24;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_20(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1051.au() != 0) {
            Class1051.b(68);
        }
    }
}

