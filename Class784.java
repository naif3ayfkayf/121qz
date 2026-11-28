/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class280;
import manthe.Class761;

public class Class784
extends Class761 {
    private final Class280 field_0;
    private static boolean field_1;

    public Class784(Class280 class280) {
        this.field_0 = class280;
    }

    public Class280 getForgeEvent() {
        return this.field_0;
    }

    public static void b(boolean bl) {
        field_1 = bl;
    }

    public static boolean e() {
        return field_1;
    }

    public static boolean f() {
        boolean bl = Class784.e();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class784.f()) {
            Class784.b(true);
        }
    }
}

