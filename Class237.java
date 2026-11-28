/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1175;
import manthe.Class1179;
import manthe.Class15;
import manthe.Class227;

public class Class237
extends Class227 {
    private static int field_0;

    public Class237() {
        Class1179.b(Class15.field_2);
        Class1179.b(Class15.field_26);
        Class1179.b(Class15.field_262);
        Class1179.b(Class15.field_15);
        this.a.add(new Class1175());
    }

    public static void b(int n) {
        field_0 = n;
    }

    public static int c() {
        return field_0;
    }

    public static int d() {
        int n = Class237.c();
        if (n == 0) {
            return 54;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class237.c() != 0) {
            Class237.b(4);
        }
    }
}

