/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1343;
import manthe.Class136;
import manthe.Class1387;
import manthe.Class1394;
import manthe.Class150;
import manthe.Class859;
import manthe.Class938;
import manthe.Class967;

public class Class1377
extends Class1297 {
    private Class1394 field_0;
    private Class136 field_1;
    private Color[] field_2;
    private Class150 field_3;
    private Class967 field_4;
    private static int field_5;

    public Class1377(Class136 class136) {
        this.field_1 = class136;
        this.a(class136);
        Color[] colorArray = new Color[]{new Color(189, 0, 1), new Color(253, 63, 63), new Color(215, 162, 50), new Color(254, 254, 62), new Color(0, 191, 4), new Color(64, 253, 62), new Color(65, 255, 254), new Color(0, 190, 189), new Color(1, 1, 187), new Color(61, 64, 255), new Color(254, 63, 255), new Color(190, 0, 190), new Color(255, 255, 255), new Color(190, 190, 190), new Color(63, 63, 63), new Color(17, 17, 17)};
        this.field_2 = colorArray;
        this.field_0 = new Class1343(this, "Team color", class136, colorArray);
        this.field_0.a(this.I());
        this.field_0.g(true);
        this.field_0.a((Class1387)null);
        this.a(this.field_0);
        this.field_3 = Class938.field_6.t().field_39;
    }

    @Override
    public void a() {
        this.o();
        this.field_0.c(this.d());
        this.field_0.a(this.c());
        Class859 class859 = this.e(0.7);
        String string = this.field_3.v().H().substring(2);
        class859.a(string, this.d() + this.e() - 5.0 - class859.b(string), this.c() + 5.0, Class1377.b.field_19);
    }

    @Override
    public void k() {
    }

    private void method_0() {
        if (this.field_4 == null) {
            this.field_4 = this.field_3.v();
            return;
        }
        Class967 class967 = this.field_3.v();
        if (!this.field_4.equals(class967)) {
            this.field_0.a(this.field_3.w());
        }
    }

    @Override
    public void j() {
        this.field_3.b(true);
        this.field_0.R().b(true);
        this.field_1.b(true);
        this.method_0();
        if (this.field_3.w() != this.field_0.W()) {
            this.field_3.a(this.field_0.W());
        }
        this.field_4 = this.field_3.v();
        this.field_1.b(false);
        this.field_0.R().b(false);
        this.field_3.b(false);
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 25.0;
    }

    public static void b(int n) {
        field_5 = n;
    }

    public static int l() {
        return field_5;
    }

    public static int m() {
        int n = Class1377.l();
        if (n == 0) {
            return 122;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_1(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1377.l() == 0) {
            Class1377.b(103);
        }
    }
}

