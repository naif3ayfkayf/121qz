/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.ByteBuffer;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class555
extends Class489 {
    private final Class64 field_0 = this.a("buttons", false, ByteBuffer.class);
    private final Class64 field_1 = this.a("readBuffer", false, ByteBuffer.class);
    private static boolean field_2;

    public Class555() {
        super(Class15.field_256);
    }

    public ByteBuffer a(Object object) {
        return (ByteBuffer)this.field_0.f(object);
    }

    private ByteBuffer method_0() {
        return (ByteBuffer)this.field_1.f(null);
    }

    static ByteBuffer method_1(Class555 class555) {
        return class555.method_0();
    }

    public static void b(boolean bl) {
        field_2 = bl;
    }

    public static boolean e() {
        return field_2;
    }

    public static boolean f() {
        boolean bl = Class555.e();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_2(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class555.e()) {
            Class555.b(true);
        }
    }
}

