/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class612
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private static int field_2;

    public Class612() {
        super(Class15.field_123);
        if (Class192.c() >= 23) {
            this.field_0 = this.a("WOODEN_SWORD", true, Class15.field_27);
            this.field_1 = this.a("POTIONITEM", true, Class15.field_28);
        } else {
            this.field_0 = this.a("wooden_sword", true, Class15.field_27);
            this.field_1 = this.a("potionitem", true, Class15.field_28);
        }
    }

    private Object method_0() {
        return this.field_0.f(null);
    }

    private Object method_1() {
        return this.field_1.f(null);
    }

    static Object method_2(Class612 class612) {
        return class612.method_0();
    }

    static Object method_3(Class612 class612) {
        return class612.method_1();
    }

    public static void a(int n) {
        field_2 = n;
    }

    public static int g() {
        return field_2;
    }

    public static int e() {
        int n = Class612.g();
        if (n == 0) {
            return 87;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_4(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class612.g() != 0) {
            Class612.a(48);
        }
    }
}

