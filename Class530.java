/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class489;
import manthe.Class64;

public class Class530
extends Class489 {
    private final Class64 field_0 = this.b("partialTicks", false, Float.TYPE);
    private static int field_1;

    public Class530() {
        super("net/minecraftforge/client/event/RenderWorldLastEvent");
    }

    private float method_0(Object object) {
        return this.field_0.b(object);
    }

    static float method_1(Class530 class530, Object object) {
        return class530.method_0(object);
    }

    public static void a(int n) {
        field_1 = n;
    }

    public static int d() {
        return field_1;
    }

    public static int e() {
        int n = Class530.d();
        if (n == 0) {
            return 41;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_2(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class530.d() == 0) {
            Class530.a(83);
        }
    }
}

