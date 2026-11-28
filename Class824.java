/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class341;
import manthe.Class478;
import manthe.Class48;
import manthe.Class761;
import manthe.Class938;

public class Class824
extends Class761 {
    private final Class341 field_0;
    private boolean field_1;
    private static String[] field_2;

    public Class824(Object object) {
        this.field_0 = new Class341(object);
    }

    public Object getBlockLayer() {
        return this.field_1 ? Class478.f().a() : Class478.g().a();
    }

    public Class341 getBlock() {
        return this.field_0;
    }

    public void setShouldRender(boolean bl) {
        this.field_1 = bl;
    }

    @Override
    public boolean fire() {
        if (!Class938.field_6.H().a(Class48.class)) {
            return super.fire();
        }
        Class938.field_6.H().b(Class48.class).a(this);
        return super.fire();
    }

    public static void b(String[] stringArray) {
        field_2 = stringArray;
    }

    public static String[] e() {
        return field_2;
    }

    static {
        if (Class824.e() == null) {
            Class824.b(new String[5]);
        }
    }
}

