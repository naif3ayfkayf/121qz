/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;

public final class Class1252
extends Enum<Class1252> {
    public final static Class1252 LEFT_CLICK = new Class1252();
    public final static Class1252 MIDDLE_CLICK = new Class1252();
    public final static Class1252 RIGHT_CLICK = new Class1252();
    private final static Class1252[] field_0;
    private static int field_1;

    public static Class1252[] values() {
        return (Class1252[])field_0.clone();
    }

    public static Class1252 valueOf(String string) {
        return Enum.valueOf(Class1252.class, string);
    }

    static {
        Class1252.b(0);
        field_0 = new Class1252[]{LEFT_CLICK, MIDDLE_CLICK, RIGHT_CLICK};
    }

    public static void b(int n) {
        field_1 = n;
    }

    public static int b() {
        return field_1;
    }

    public static int a() {
        int n = Class1252.b();
        if (n == 0) {
            return 116;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

