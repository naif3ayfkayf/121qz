/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.A5;
import manthe.V;
import manthe.bp_1;
import manthe.gJ;

public class kQ
extends gJ {
    private final bp_1 a = V.c() >= 23 ? this.a("func_191062_e", false, Boolean.TYPE, Integer.TYPE, Integer.TYPE) : this.a("chunkExists", true, Boolean.TYPE, Integer.TYPE, Integer.TYPE);
    private static int d;

    public kQ() {
        super(A5.at);
    }

    public boolean a(Object object, int n, int n6) {
        return this.a.h(object, n, n6);
    }

    public static void a(int n) {
        d = n;
    }

    public static int f() {
        return d;
    }

    public static int e() {
        int n = kQ.f();
        if (n == 0) {
            return 66;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException a(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (kQ.e() == 0) {
            kQ.a(124);
        }
    }
}

