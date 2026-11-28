/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class760
extends Class489 {
    private final Class64 field_0 = this.a("configRenderResMul", false, Float.TYPE);
    private static int field_1;

    public Class760() {
        super(Class15.field_263);
    }

    private float method_0() {
        return this.field_0.b(null);
    }

    static float method_1(Class760 class760) {
        return class760.method_0();
    }

    public static void a(int n) {
        field_1 = n;
    }

    public static int d() {
        return field_1;
    }

    public static int f() {
        int n = Class760.d();
        if (n == 0) {
            return 18;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_2(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class760.d() != 0) {
            Class760.a(56);
        }
    }
}

