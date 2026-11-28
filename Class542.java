/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class542
extends Class489 {
    private final Class228 field_0 = this.a("getGameProfile", true, Class15.field_88, new Class[0]);
    private final Class228 field_1 = this.a("getResponseTime", true, Integer.TYPE, new Class[0]);
    private static boolean field_2;

    public Class542() {
        super(Class15.field_175);
    }

    private Object method_0(Object object) {
        return this.field_0.e(object, new Object[0]);
    }

    private int method_1(Object object) {
        return this.field_1.o(object, new Object[0]);
    }

    static Object method_2(Class542 class542, Object object) {
        return class542.method_0(object);
    }

    static int method_3(Class542 class542, Object object) {
        return class542.method_1(object);
    }

    public static void b(boolean bl) {
        field_2 = bl;
    }

    public static boolean d() {
        return field_2;
    }

    public static boolean e() {
        boolean bl = Class542.d();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_4(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class542.e()) {
            Class542.b(true);
        }
    }
}

