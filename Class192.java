/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;

public class Class192 {
    public static int field_0 = 0;
    private static int field_1;

    public static int c() {
        if (field_0 != 0) {
            return field_0;
        }
        field_0 = Class1.gmv();
        return field_0;
    }

    static {
        Class192.b(0);
    }

    public static void b(int n) {
        field_1 = n;
    }

    public static int b() {
        return field_1;
    }

    public static int d() {
        int n = Class192.b();
        if (n == 0) {
            return 104;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

