/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class615
extends Class489 {
    private final Class64 field_0 = Class192.c() >= 23 ? this.a("SEARCH", true, Class15.field_273) : this.a("tabAllSearch", true, Class15.field_273);
    private static boolean field_1;

    public Class615() {
        super(Class15.field_273);
    }

    public Object e() {
        return this.field_0.f(null);
    }

    public static void b(boolean bl) {
        field_1 = bl;
    }

    public static boolean d() {
        return field_1;
    }

    public static boolean f() {
        boolean bl = Class615.d();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class615.f()) {
            Class615.b(true);
        }
    }
}

