/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1019;
import manthe.Class1030;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class115;
import manthe.Class1178;
import manthe.Class1242;
import manthe.Class130;
import manthe.Class857;
import manthe.Class895;
import manthe.Class969;
import manthe.Class975;
import manthe.Class976;

public class Class1037
extends Class1066 {
    private static boolean field_0;
    private final Class1030 field_1;
    private final Class1067 field_2;
    private final Class1067 field_3;
    private final Class115 field_4;

    public Class1037(Class1030 class1030, Class115 class115, int n) {
        super(false);
        this.field_4 = class115;
        this.field_1 = class1030;
        this.b(e);
        this.a(e);
        this.c(n);
        this.b(20.0);
        this.a(new Class130(2.0, 1.0, 1, 2, new Class969(0, 0, 0, 0)));
        this.field_2 = new Class1067(class115.c(), true);
        this.field_2.b(18.0);
        this.field_2.c(this.q() * 0.8);
        this.field_2.e(1.0);
        this.field_2.c(new Color(100, 100, 100, 30));
        this.b(this.field_2);
        this.field_3 = new Class1067("x", true);
        this.field_3.b(18.0);
        this.field_3.c(this.q() * 0.2 - 1.0);
        this.field_3.e(1.0);
        this.field_3.c(new Color(100, 100, 100, 30));
        this.b(this.field_3);
        this.field_3.a(new Class976(this));
        this.field_3.a(new Class1178(this));
        this.field_2.a(new Class1242(this));
        this.field_2.a(new Class857(this));
    }

    private void method_0() {
        if (field_0) {
            return;
        }
        if (Class895.field_14.field_3.u().booleanValue()) {
            new Class1019(this).start();
            return;
        }
        new Class975(this).start();
    }

    public Class115 a() {
        return this.field_4;
    }

    static Class1067 method_1(Class1037 class1037) {
        return class1037.field_3;
    }

    static Class1030 method_2(Class1037 class1037) {
        return class1037.field_1;
    }

    static Class1067 method_3(Class1037 class1037) {
        return class1037.field_2;
    }

    static void method_4(Class1037 class1037) {
        class1037.method_0();
    }

    static boolean method_5(boolean bl) {
        field_0 = bl;
        return field_0;
    }

    static Class115 method_6(Class1037 class1037) {
        return class1037.field_4;
    }
}

