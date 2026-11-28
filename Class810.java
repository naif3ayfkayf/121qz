/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class336;
import manthe.Class761;

public class Class810
extends Class761 {
    static float field_0 = 0.0f;
    static float field_1 = 0.0f;
    private static int field_2;

    @Override
    public boolean fire() {
        float f10 = Class336.O().g();
        field_1 += 1.0f;
        if (f10 != field_0 && field_1 >= 10.0f) {
            field_1 = 0.0f;
        }
        if (field_1 > 0.0f) {
            this.a(true);
        }
        field_0 = f10;
        return super.fire();
    }

    static {
        Class810.b(27);
    }

    public static void b(int n) {
        field_2 = n;
    }

    public static int f() {
        return field_2;
    }

    public static int e() {
        int n = Class810.f();
        if (n == 0) {
            return 83;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

