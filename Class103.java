/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1468;
import manthe.Class1475;
import manthe.Class1481;
import manthe.Class336;
import manthe.Class404;
import manthe.Class880;
import manthe.Class938;

public abstract class Class103
implements Class880 {
    protected Class1475 field_0 = Class938.field_6.H().b(Class1475.class);
    protected Class1468 field_1 = Class938.field_6.H().b(Class1468.class);
    protected Class1481 field_2 = Class938.field_6.H().b(Class1481.class);
    private static String[] field_3;

    protected boolean method_0(Class404 class404) {
        return class404.equals(Class336.k()) && (this.field_1.N() || this.field_0.N());
    }

    protected boolean method_1() {
        return this.field_0.N() && this.field_0.U();
    }

    public static void b(String[] stringArray) {
        field_3 = stringArray;
    }

    public static String[] b() {
        return field_3;
    }

    static {
        if (Class103.b() == null) {
            Class103.b(new String[3]);
        }
    }
}

