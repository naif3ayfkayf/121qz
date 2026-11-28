/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class764
extends Class489 {
    private final Class228 field_0 = this.a("isOpen", false, Boolean.TYPE, new Class[0]);
    private static boolean field_1;

    public Class764() {
        super(Class15.field_69);
    }

    private boolean method_0(Object object) {
        return this.field_0.h(object, new Object[0]);
    }

    static boolean method_1(Class764 class764, Object object) {
        return class764.method_0(object);
    }

    public static void b(boolean bl) {
        field_1 = bl;
    }

    public static boolean f() {
        return field_1;
    }

    public static boolean e() {
        boolean bl = Class764.f();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_2(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class764.f()) {
            Class764.b(true);
        }
    }
}

