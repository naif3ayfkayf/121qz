/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1418;
import manthe.Class938;

public class Class1216 {
    public final Color field_0 = new Color(5, 134, 105);
    public final Color field_1 = new Color(6, 161, 126);
    public final Color field_2 = new Color(250, 50, 56);
    public final Color field_3 = new Color(255, 89, 94);
    public final Color field_4 = new Color(47, 122, 229);
    public final Color field_5 = new Color(80, 141, 229);
    public final Color field_6 = new Color(236, 129, 44);
    public final Color field_7 = new Color(236, 129, 44, 51);
    public final Color field_8 = new Color(255, 160, 84);
    public final Color field_9 = new Color(122, 122, 122);
    public final Color field_10 = new Color(209, 209, 209);
    public final Color field_11 = new Color(54, 53, 54);
    public final Color field_12 = new Color(5, 134, 105);
    public final Color field_13 = new Color(20, 20, 20);
    public final Color field_14 = new Color(26, 25, 26);
    public final Color field_15 = new Color(31, 30, 31);
    public final Color field_16 = new Color(54, 53, 54, 128);
    public final Color field_17 = new Color(54, 53, 54);
    public final Color field_18 = new Color(209, 209, 209);
    public final Color field_19 = new Color(163, 163, 163);
    public final Color field_20 = new Color(89, 88, 89);
    public final Color field_21 = new Color(0, 0, 0, 0);
    private Color field_22 = Color.WHITE;
    private Color field_23 = Color.BLACK;
    private static int field_24;

    public Color e() {
        return Class938.field_6.t().field_27.K();
    }

    public Color c() {
        if (this.e().equals(this.field_22)) {
            return this.field_23;
        }
        this.field_22 = this.e();
        this.field_23 = Class1418.a(this.field_22, 45, 240);
        return this.field_23;
    }

    public static void b(int n) {
        field_24 = n;
    }

    public static int b() {
        return field_24;
    }

    public static int d() {
        int n = Class1216.b();
        if (n == 0) {
            return 39;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1216.d() == 0) {
            Class1216.b(4);
        }
    }
}

