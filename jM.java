/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.A5;
import manthe.bp_1;
import manthe.gJ;

public class jM
extends gJ {
    private final bp_1 a = this.a("tagCount", true, Integer.TYPE, new Class[0]);
    private final bp_1 e = this.a("getCompoundTagAt", true, A5.au, Integer.TYPE);
    private static boolean d;

    public jM() {
        super(A5.dv);
    }

    private int a(Object object) {
        return this.a.o(object, new Object[0]);
    }

    private Object a(Object object, int n) {
        return this.e.e(object, n);
    }

    static int a(jM jM2, Object object) {
        return jM2.a(object);
    }

    static Object a(jM jM2, Object object, int n) {
        return jM2.a(object, n);
    }

    public static void b(boolean bl) {
        d = bl;
    }

    public static boolean f() {
        return d;
    }

    public static boolean e() {
        boolean bl = jM.f();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException a(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!jM.f()) {
            jM.b(true);
        }
    }
}

