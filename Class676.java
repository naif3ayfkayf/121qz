/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class676
extends Class489 {
    private final Class228 field_0 = this.a("tagCount", true, Integer.TYPE, new Class[0]);
    private final Class228 field_1 = this.a("getCompoundTagAt", true, Class15.field_111, new Class[]{Integer.TYPE});
    private static boolean field_2;

    public Class676() {
        super(Class15.field_110);
    }

    private int method_0(Object object) {
        return this.field_0.o(object, new Object[0]);
    }

    private Object method_1(Object object, int n) {
        return this.field_1.e(object, n);
    }

    static int method_2(Class676 class676, Object object) {
        return class676.method_0(object);
    }

    static Object method_3(Class676 class676, Object object, int n) {
        return class676.method_1(object, n);
    }

    public static void b(boolean bl) {
        field_2 = bl;
    }

    public static boolean f() {
        return field_2;
    }

    public static boolean e() {
        boolean bl = Class676.f();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_4(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class676.f()) {
            Class676.b(true);
        }
    }
}

