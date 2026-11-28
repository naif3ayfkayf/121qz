/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1013;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1055;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1122;
import manthe.Class1145;
import manthe.Class1261;
import manthe.Class130;
import manthe.Class1436;
import manthe.Class1458;
import manthe.Class221;
import manthe.Class59;
import manthe.Class76;
import manthe.Class77;
import manthe.Class802;
import manthe.Class838;
import manthe.Class858;
import manthe.Class864;
import manthe.Class865;
import manthe.Class876;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;

public class Class1084
extends Class1025 {
    private final static double field_0 = 20.0;
    private Class1066 field_1;
    private Class1122 field_2;
    private Class1067 field_3;
    private Class1066 field_4;
    private Class1066 field_5;
    private Class1066 field_6;
    private Class1066 field_7;
    private Class1030 field_8;
    private Class1436 field_9 = null;
    private Class1436 field_10 = null;
    private boolean field_11 = false;
    private boolean field_12 = false;
    private static int[] field_13;

    public Class1084() {
        super("Macros", false);
        this.aj().a(new Class130(0.0, 0.0, 4, 1, new Class969(0, 0, 0, 0)));
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(0.0, 3.0, 5000, 1, new Class969(0, 2, 2, 2)));
        class1066.c(125.0);
        this.d(class1066);
        this.method_0(class1066);
        this.method_1(class1066);
        this.method_2(class1066);
        this.c(100.0);
        this.b(20.0);
    }

    private void method_0(Class1066 class1066) {
        this.field_4 = new Class1066(false);
        this.field_4.a(new Class130(0.0, 2.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.field_4.b(70.0);
        this.field_1 = new Class1066(false);
        this.field_1.a(new Class130(0.0, 0.0, 1, 2, new Class969(0, 0, 0, 0)));
        this.field_3 = new Class1067("Add", false);
        this.field_3.b(12.0);
        this.field_3.c(20.0);
        this.field_3.a(new Class802(this));
        this.field_2 = new Class1145(this, 16);
        this.field_2.b(12.0);
        this.field_2.c(79.0);
        this.field_2.a("<item name>");
        this.field_1.b(this.field_2);
        this.field_1.b(this.field_3);
        this.field_8 = new Class1030(false);
        this.field_8.b(130.0);
        this.field_4.b(this.field_1);
        this.field_4.b(this.field_8);
        this.field_4.a(new Class221(this));
        class1066.b(this.field_4);
    }

    private void method_1(Class1066 class1066) {
        this.field_7 = new Class1066(false);
        this.field_7.a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.field_7.b(70.0);
        Class1072 class1072 = new Class1072("Press a key", Class865.field_1, 1.0);
        class1072.c(50.0);
        class1072.b(10.0);
        this.field_7.b(class1072);
        this.field_7.a(new Class858(this));
        class1066.b(this.field_7);
    }

    private void method_2(Class1066 class1066) {
        this.field_5 = new Class1066(false);
        this.field_5.a(new Class130(0.0, 2.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.field_5.b(70.0);
        this.field_6 = new Class1066(false);
        this.field_6.a(new Class130(0.0, 2.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.field_6.b(70.0);
        this.field_6.a(new Class76(this));
        Class1072 class1072 = new Class1072("<macro name>", Class865.field_1, 0.9);
        class1072.c(50.0);
        class1072.b(10.0);
        class1072.a(new Class1261(this, class1072));
        Class1067 class1067 = new Class1067("Add", false);
        class1067.c(50.0);
        class1067.b(10.0);
        class1067.a(new Class77(this));
        class1067.a(new Class864(this, class1067));
        Class1067 class10672 = new Class1067("Cancel", false);
        class10672.c(50.0);
        class10672.b(10.0);
        class10672.a(new Class1458(this));
        Class1067 class10673 = new Class1067("Delete Macro", false);
        class10673.c(50.0);
        class10673.b(10.0);
        class10673.a(new Class59(this));
        class10673.a(new Class876(this, class10673));
        this.field_5.b(class1072);
        this.field_5.b(this.field_6);
        this.field_5.b(class1067);
        this.field_5.b(class10672);
        this.field_5.b(class10673);
        this.field_5.a(new Class1013(this));
        class1066.b(this.field_5);
    }

    @Override
    public void c(double d3) {
        super.c(d3 + 3.0);
        this.a(this.aj(), new Class838(this, d3));
        this.field_2.c(d3 - 2.0 - 20.0);
        this.field_3.c(20.0);
    }

    public void c(Class1436 class1436) {
        Class1066 class1066 = new Class1066(false);
        class1066.c(this.q() - 8.0);
        class1066.a(new Class130(1.0, 1.0, 2, 2, new Class969(0, 0, 0, 0)));
        new Class1055(class1066, this, class1436);
        this.field_8.d(class1066);
    }

    public void b(Class1436 class1436) {
        Class1066 class1066 = this.field_8.A();
        class1066.a((Class945)class1436.p());
    }

    @Override
    public boolean a(char c2, int n) {
        if (this.field_10 != null) {
            this.field_10.d(n);
            Class938.field_6.f().a(this.field_10);
            this.field_10 = null;
            return true;
        }
        return super.a(c2, n);
    }

    @Override
    public boolean a(int n, int n6, int n10) {
        if (this.field_10 != null) {
            this.field_10.d(-100 + n10);
            Class938.field_6.f().a(this.field_10);
            this.field_10 = null;
            return true;
        }
        return super.a(n, n6, n10);
    }

    public void p(boolean bl) {
        this.field_11 = bl;
    }

    public void q(boolean bl) {
        this.field_12 = bl;
    }

    public void a(Class1436 class1436) {
        this.field_9 = class1436;
    }

    static Class1122 method_3(Class1084 class1084) {
        return class1084.field_2;
    }

    static Class1436 method_4(Class1084 class1084, Class1436 class1436) {
        class1084.field_10 = class1436;
        return class1084.field_10;
    }

    static boolean method_5(Class1084 class1084, boolean bl) {
        class1084.field_12 = bl;
        return class1084.field_12;
    }

    static Class1436 method_6(Class1084 class1084, Class1436 class1436) {
        class1084.field_9 = class1436;
        return class1084.field_9;
    }

    static Class1067 method_7(Class1084 class1084) {
        return class1084.field_3;
    }

    static Class1436 method_8(Class1084 class1084) {
        return class1084.field_9;
    }

    static Class1436 method_9(Class1084 class1084) {
        return class1084.field_10;
    }

    static Class1066 method_10(Class1084 class1084) {
        return class1084.field_4;
    }

    static Class1066 method_11(Class1084 class1084) {
        return class1084.field_7;
    }

    static boolean method_12(Class1084 class1084) {
        return class1084.field_12;
    }

    static Class1066 method_13(Class1084 class1084) {
        return class1084.field_6;
    }

    static boolean method_14(Class1084 class1084) {
        return class1084.field_11;
    }

    static boolean method_15(Class1084 class1084, boolean bl) {
        class1084.field_11 = bl;
        return class1084.field_11;
    }

    static Class1066 method_16(Class1084 class1084) {
        return class1084.field_5;
    }

    public static void b(int[] nArray) {
        field_13 = nArray;
    }

    public static int[] al() {
        return field_13;
    }

    static {
        if (Class1084.al() == null) {
            Class1084.b(new int[2]);
        }
    }
}

