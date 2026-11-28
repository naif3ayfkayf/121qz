/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;

public class Class617
extends Class489 {
    public Class228 field_0 = this.a("computeVisibility", true, Class15.field_204, new Class[0]);
    public Class228 field_1;
    private static boolean field_2;

    public Class617() {
        super(Class15.field_205);
        if (Class192.c() >= 23) {
            this.field_1 = this.a("setOpaqueCube", true, Void.TYPE, new Class[]{Class15.field_169});
        } else if (Class192.c() > 13) {
            this.field_1 = this.a("func_178606_a", Class281.field_1, Void.TYPE, new Class[]{Class15.field_169});
        }
    }

    public static void b(boolean bl) {
        field_2 = bl;
    }

    public static boolean d() {
        return field_2;
    }

    public static boolean e() {
        boolean bl = Class617.d();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class617.e()) {
            Class617.b(true);
        }
    }
}

