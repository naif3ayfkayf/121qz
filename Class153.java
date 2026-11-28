/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1008;
import manthe.Class115;
import manthe.Class208;
import manthe.Class87;

public class Class153 {
    private String field_0;
    private Class1008 field_1;
    private static int field_2;

    public Class1008 a() {
        return this.field_1;
    }

    public Class1008 a(String string) {
        this.field_1 = new Class208().a(string);
        if (this.field_1 != null) {
            this.field_0 = string;
        }
        return this.field_1;
    }

    public Class115 b() {
        if (this.field_0 == null) {
            return null;
        }
        return new Class87().a(this.field_0);
    }

    public static void b(int n) {
        field_2 = n;
    }

    public static int d() {
        return field_2;
    }

    public static int c() {
        int n = Class153.d();
        if (n == 0) {
            return 44;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class153.c() != 0) {
            Class153.b(51);
        }
    }
}

