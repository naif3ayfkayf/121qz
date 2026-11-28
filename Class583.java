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

public class Class583
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private final Class228 field_2;
    private final Class228 field_3;
    private static int field_4;

    public Class583() {
        super(Class15.field_55);
        if (Class192.c() >= 23) {
            this.field_0 = this.a("AIR", true, Class15.field_55);
            this.field_1 = this.a("WATER", true, Class15.field_55);
        } else {
            this.field_0 = this.a("air", true, Class15.field_55);
            this.field_1 = this.a("water", true, Class15.field_55);
        }
        this.field_2 = this.a("isReplaceable", true, Boolean.TYPE, new Class[0]);
        this.field_3 = this.a("blocksMovement", true, Boolean.TYPE, new Class[0]);
    }

    public boolean b(Object object) {
        return this.field_2.h(object, new Object[0]);
    }

    public Object d() {
        return this.field_0.f(null);
    }

    public Object e() {
        return this.field_1.f(null);
    }

    public boolean a(Object object) {
        return this.field_3.h(object, new Object[0]);
    }

    public static void a(int n) {
        field_4 = n;
    }

    public static int f() {
        return field_4;
    }

    public static int g() {
        int n = Class583.f();
        if (n == 0) {
            return 83;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class583.g() == 0) {
            Class583.a(64);
        }
    }
}

