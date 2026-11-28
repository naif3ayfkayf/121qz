/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import a.Class3;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class942;
import manthe.Class992;

public abstract class Class1129
implements Class942 {
    private final Class field_0;
    private Class992 field_1;
    private static boolean field_2;

    public Class1129(String string, int n) {
        this.field_0 = Class1.gc(string);
        Class3.reg(this.field_0, n);
    }

    public Class1129(Class clazz, int n) {
        this.field_0 = clazz;
        Class3.reg(this.field_0, n);
    }

    @Override
    public abstract void a(Object var1);

    @Override
    public Class a() {
        return this.field_0;
    }

    public Class992 d() {
        return this.field_1;
    }

    public void a(Class992 class992) {
        this.field_1 = class992;
    }

    public static void b(boolean bl) {
        field_2 = bl;
    }

    public static boolean e() {
        return field_2;
    }

    public static boolean c() {
        boolean bl = Class1129.e();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class1129.e()) {
            Class1129.b(true);
        }
    }
}

