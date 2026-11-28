/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class761;
import manthe.Class938;

public class Class806
extends Class761 {
    private static boolean field_0 = false;
    private final float field_1;
    private static int field_2;

    public Class806(float f10) {
        this.field_1 = f10;
        if (!field_0) {
            Class938.field_6.g();
            Class938.field_6.u().a(true);
            field_0 = true;
        }
    }

    @Override
    public boolean fire() {
        if (!field_0) {
            Class938.field_6.g();
            Class938.field_6.u().a(true);
            field_0 = true;
            return false;
        }
        return false;
    }

    static {
        Class806.b(40);
    }

    public static void b(int n) {
        field_2 = n;
    }

    public static int e() {
        return field_2;
    }

    public static int f() {
        int n = Class806.e();
        if (n == 0) {
            return 55;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

