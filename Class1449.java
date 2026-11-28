/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class106;
import manthe.Class1405;
import manthe.Class181;
import manthe.Class336;
import manthe.Class55;
import manthe.Class754;

public class Class1449
extends Class1405 {
    public static Class1449 field_0;
    private Class181 field_1;
    private static boolean field_2;

    public Class1449() {
        super("AM", 0, Class106.field_0);
        field_0 = this;
        new Class55(this).start();
        this.d(true);
    }

    @Override
    public void b(Class754 class754) {
        if (this.field_1 != null && Class336.k().d()) {
            this.field_1.a(class754);
        }
    }

    public boolean V() {
        return this.field_1 != null && !this.field_1.e();
    }

    public Class181 S() {
        return this.field_1;
    }

    public void a(Class181 class181) {
        this.d(true);
        this.field_1 = class181;
    }

    static Class181 method_0(Class1449 class1449) {
        return class1449.field_1;
    }

    static Class181 method_1(Class1449 class1449, Class181 class181) {
        class1449.field_1 = class181;
        return class1449.field_1;
    }

    public static void e(boolean bl) {
        field_2 = bl;
    }

    public static boolean T() {
        return field_2;
    }

    public static boolean U() {
        boolean bl = Class1449.T();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_2(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1449.T()) {
            Class1449.e(true);
        }
    }
}

