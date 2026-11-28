/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class742
extends Class489 {
    private final Class228 field_0 = Class192.c() >= 23 ? this.a("func_191062_e", false, Boolean.TYPE, new Class[]{Integer.TYPE, Integer.TYPE}) : this.a("chunkExists", true, Boolean.TYPE, new Class[]{Integer.TYPE, Integer.TYPE});
    private static int field_1;

    public Class742() {
        super(Class15.field_128);
    }

    public boolean a(Object object, int n, int n6) {
        return this.field_0.h(object, n, n6);
    }

    public static void a(int n) {
        field_1 = n;
    }

    public static int f() {
        return field_1;
    }

    public static int e() {
        int n = Class742.f();
        if (n == 0) {
            return 66;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class742.e() == 0) {
            Class742.a(124);
        }
    }
}

