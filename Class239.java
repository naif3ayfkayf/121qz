/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1179;
import manthe.Class15;
import manthe.Class192;
import manthe.Class227;
import manthe.Class938;

public class Class239
extends Class227 {
    private static boolean field_0;

    public Class239() {
        if (!Class938.field_6.h()) {
            Class1179.b(Class15.field_4);
            Class1179.b(Class15.field_64);
            Class1179.b(Class15.field_182);
            Class1179.b(Class15.field_272);
            Class1179.b(Class15.field_233);
            Class1179.b(Class15.field_14);
            if (Class192.c() > 13) {
                Class1179.b(Class15.field_277);
                Class1179.b(Class15.field_231);
                Class1179.b(Class15.field_169);
                Class1179.b(Class15.field_170);
            }
        }
    }

    public static void b(boolean bl) {
        field_0 = bl;
    }

    public static boolean c() {
        return field_0;
    }

    public static boolean d() {
        boolean bl = Class239.c();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class239.d()) {
            Class239.b(true);
        }
    }
}

