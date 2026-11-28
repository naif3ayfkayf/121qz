/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.a;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;

public class V {
    public static int c = 0;
    private static int b;

    public static int c() {
        if (c != 0) {
            return c;
        }
        c = a.gmv();
        return c;
    }

    static {
        V.b(0);
    }

    public static void b(int n) {
        b = n;
    }

    public static int b() {
        return b;
    }

    public static int d() {
        int n = V.b();
        if (n == 0) {
            return 104;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException a(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

