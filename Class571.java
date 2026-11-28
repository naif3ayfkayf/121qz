/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class571
extends Class489 {
    private final Class64 field_0 = this.b("phase", false, Class15.field_163);
    private static boolean field_1;

    public Class571() {
        super(Class15.field_161);
    }

    private Object method_0(Object object) {
        return this.field_0.f(object);
    }

    static Object method_1(Class571 class571, Object object) {
        return class571.method_0(object);
    }

    public static void b(boolean bl) {
        field_1 = bl;
    }

    public static boolean f() {
        return field_1;
    }

    public static boolean e() {
        boolean bl = Class571.f();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_2(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class571.f()) {
            Class571.b(true);
        }
    }
}

