/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class610
extends Class489 {
    private Class64 field_0;
    private Class228 field_1;
    private static int field_2;

    public Class610() {
        super(Class15.field_138);
        if (Class192.c() >= 23) {
            this.field_1 = this.a("getPotion", true, Class15.field_26, new Class[0]);
        } else {
            this.field_0 = this.b("potionDamage", true, Class15.field_26);
        }
    }

    private Object method_0(Object object) {
        if (Class192.c() >= 23) {
            return this.field_1.e(object, new Object[0]);
        }
        return this.field_0.f(object);
    }

    static Object method_1(Class610 class610, Object object) {
        return class610.method_0(object);
    }

    public static void a(int n) {
        field_2 = n;
    }

    public static int f() {
        return field_2;
    }

    public static int e() {
        int n = Class610.f();
        if (n == 0) {
            return 125;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_2(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class610.e() == 0) {
            Class610.a(42);
        }
    }
}

