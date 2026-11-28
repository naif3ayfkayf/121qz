/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class548
extends Class489 {
    private final Class228 field_0 = Class192.c() == 13 ? this.b("func_147046_a", false, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Float.TYPE, Float.TYPE, Class15.field_15}) : this.b("drawEntityOnScreen", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Float.TYPE, Float.TYPE, Class15.field_15});
    private static int field_1;

    public Class548() {
        super(Class15.field_131);
    }

    public void a(int n, int n6, int n10, float f10, float f11, Object object) {
        this.field_0.p(null, n, n6, n10, Float.valueOf(f10), Float.valueOf(f11), object);
    }

    public static void a(int n) {
        field_1 = n;
    }

    public static int f() {
        return field_1;
    }

    public static int e() {
        int n = Class548.f();
        if (n == 0) {
            return 43;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class548.f() != 0) {
            Class548.a(116);
        }
    }
}

