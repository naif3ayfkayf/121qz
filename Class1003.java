/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1202;
import manthe.Class1216;
import manthe.Class859;
import manthe.Class938;
import manthe.Class956;

public class Class1003
implements Class1202 {
    private String field_0;
    private boolean field_1;
    private Class956 field_2;
    private Class1216 field_3 = new Class1216();
    private static int field_4;

    public Class1003(String string) {
        this(string, Class956.INFO, false);
    }

    public Class1003(String string, boolean bl) {
        this(string, Class956.INFO, bl);
    }

    public Class1003(String string, Class956 class956) {
        this(string, class956, false);
    }

    public Class1003(String string, Class956 class956, boolean bl) {
        this.field_0 = string == null ? "null" : string;
        this.field_2 = class956;
        this.field_1 = bl;
    }

    @Override
    public double a() {
        String[] stringArray;
        Class859 class859 = Class938.field_6.j();
        double d3 = 0.0;
        String[] stringArray2 = stringArray = this.field_0.split("\n");
        int n = stringArray2.length;
        int n6 = 0;
        while (n6 < n) {
            String string = stringArray2[n6];
            d3 += class859.a(string) + 3.0;
            ++n6;
        }
        return 120.60000000000001;
    }

    @Override
    public double b() {
        String[] stringArray;
        Class859 class859 = Class938.field_6.j();
        double d3 = 0.0;
        String[] stringArray2 = stringArray = this.field_0.split("\n");
        int n = stringArray2.length;
        int n6 = 0;
        while (n6 < n) {
            String string = stringArray2[n6];
            double d4 = class859.b(string);
            if (d4 > 130.0) {
                d3 = d4;
            }
            ++n6;
        }
        return 118.8;
    }

    @Override
    public void a(double d3, double d4) {
        Class859 class859 = Class938.field_6.a(0.9);
        String[] stringArray = this.field_0.split("\n");
        double d5 = d4;
        String[] stringArray2 = stringArray;
        int n = stringArray2.length;
        int n6 = 0;
        while (n6 < n) {
            String string = stringArray2[n6];
            if (this.field_1) {
                class859.a(string, d3, d5, this.field_3.field_19);
            } else {
                class859.c(string, d3, d5, this.field_3.field_19);
            }
            d5 += class859.a(string) + 3.0;
            ++n6;
        }
        return;
    }

    public static void b(int n) {
        field_4 = n;
    }

    public static int d() {
        return field_4;
    }

    public static int c() {
        int n = Class1003.d();
        if (n == 0) {
            return 99;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1003.d() != 0) {
            Class1003.b(4);
        }
    }
}

