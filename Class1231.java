/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1196;
import manthe.Class1400;
import manthe.Class1409;
import manthe.Class15;
import manthe.Class228;
import manthe.Class261;
import manthe.Class740;
import manthe.Class786;
import manthe.Class812;
import manthe.Class826;
import manthe.Class830;
import manthe.Class938;

public class Class1231
extends Class1196 {
    private static String[] field_0;

    public Class1231() {
        super(Class15.field_1);
    }

    @Override
    public void c() {
        Class228 class228 = Class938.field_6.M().field_1.field_31;
        this.a(class228, Class812.class, new Class1400[0]);
        this.b(class228, Class826.class, new Class1400[0]);
        this.a(Class938.field_6.M().field_1.field_32, Class830.class, new Class1400[0]);
        this.a(Class938.field_6.M().field_1.field_33, Class740.class, new Class1409(1, Class261.a(Class15.field_5)).b(Object.class));
        this.a(Class938.field_6.M().field_1.field_8, Class786.class, new Class1400[0]);
    }

    public static void b(String[] stringArray) {
        field_0 = stringArray;
    }

    public static String[] i() {
        return field_0;
    }

    static {
        if (Class1231.i() == null) {
            Class1231.b(new String[4]);
        }
    }
}

