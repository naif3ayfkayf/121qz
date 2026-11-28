/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class649
extends Class489 {
    public final Class228 field_0;
    public final Class228 field_1;
    public final Class228 field_2;
    public final Class228 field_3;
    public final Class228 field_4;
    private final Class64 field_5 = this.b("pressed", true, Boolean.TYPE);
    private static int field_6;

    public Class649() {
        super(Class15.field_11);
        this.field_0 = this.a("getKeyCode", true, Integer.TYPE, new Class[0]);
        this.field_1 = this.a("isPressed", true, Boolean.TYPE, new Class[0]);
        this.field_2 = this.b("setKeyBindState", true, Void.TYPE, new Class[]{Integer.TYPE, Boolean.TYPE});
        this.field_3 = this.b("onTick", true, Void.TYPE, new Class[]{Integer.TYPE});
        this.field_4 = this.a("func_151470_d", Class281.field_1, Boolean.TYPE, new Class[0]);
    }

    public boolean b(Object object) {
        return this.field_4.h(object, new Object[0]);
    }

    public int a(Object object) {
        return this.field_0.o(object, new Object[0]);
    }

    public boolean c(Object object) {
        return this.field_1.h(object, new Object[0]);
    }

    public void a(Object object, int n, boolean bl) {
        this.field_2.p(object, n, bl);
    }

    public void c(int n) {
        this.field_3.p(null, n);
    }

    public boolean d(Object object) {
        return this.field_5.d(object);
    }

    public static void a(int n) {
        field_6 = n;
    }

    public static int d() {
        return field_6;
    }

    public static int e() {
        int n = Class649.d();
        if (n == 0) {
            return 84;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class649.d() != 0) {
            Class649.a(77);
        }
    }
}

