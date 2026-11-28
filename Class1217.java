/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class250;

public class Class1217 {
    private int field_0;
    private int field_1;
    private Class250 field_2;
    private static boolean field_3;

    public Class1217(int n, int n6, Class250 class250) {
        this.field_0 = n;
        this.field_1 = n6;
        this.field_2 = class250;
    }

    public int b() {
        return this.field_1;
    }

    public int a() {
        return this.field_0;
    }

    public Class250 c() {
        return this.field_2;
    }

    public String toString() {
        return String.format("[%s, %s]: %s", new Object[]{this.a(), this.b(), this.c()});
    }

    public static void b(boolean bl) {
        field_3 = bl;
    }

    public static boolean e() {
        return field_3;
    }

    public static boolean d() {
        boolean bl = Class1217.e();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1217.e()) {
            Class1217.b(true);
        }
    }
}

