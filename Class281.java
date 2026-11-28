/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class938;

public class Class281 {
    public static Class938 field_0 = Class938.field_6;
    public static boolean field_1;
    protected final Object field_2;
    private static boolean field_3;

    public Class281(Object object) {
        if (object instanceof Class281) {
            Class281 class281 = (Class281)object;
            this.field_2 = class281.a();
            return;
        }
        this.field_2 = object;
    }

    public Object a() {
        return this.field_2;
    }

    public boolean equals(Object object) {
        if (object == null || this.field_2 == null) {
            return false;
        }
        if (object instanceof Class281) {
            Class281 class281 = (Class281)object;
            return this.field_2.equals(class281.field_2);
        }
        return super.equals(object);
    }

    public boolean e() {
        return this.field_2 == null;
    }

    public boolean d() {
        return !this.e();
    }

    public boolean a(Class clazz) {
        return this.d() && clazz != null && clazz.isInstance(this.field_2);
    }

    public String toString() {
        if (this.field_2 == null) {
            return "Null instance";
        }
        return this.field_2.toString();
    }

    static {
        Class281.b(false);
        field_1 = field_0.h();
    }

    public static void b(boolean bl) {
        field_3 = bl;
    }

    public static boolean b() {
        return field_3;
    }

    public static boolean c() {
        boolean bl = Class281.b();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

