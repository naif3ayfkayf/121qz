/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class536
extends Class489 {
    private final Class64 field_0 = this.b("username", false, String.class);
    private final Class64 field_1 = this.b("displayname", false, String.class);
    private static boolean field_2;

    public Class536() {
        super(Class15.field_253);
    }

    public String a(Object object) {
        return this.field_0.f(object).toString();
    }

    public String b(Object object) {
        return this.field_0.f(object).toString();
    }

    public void a(Object object, String string) {
        this.field_1.a(object, string);
    }

    public static void b(boolean bl) {
        field_2 = bl;
    }

    public static boolean f() {
        return field_2;
    }

    public static boolean e() {
        boolean bl = Class536.f();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class536.e()) {
            Class536.b(true);
        }
    }
}

