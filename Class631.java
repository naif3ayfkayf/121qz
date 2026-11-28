/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.AbstractList;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class261;
import manthe.Class489;
import manthe.Class64;

public class Class631
extends Class489 {
    private final Class64 field_0 = this.b("currentItem", true, Integer.TYPE);
    private final Class64 field_1;
    private final Class64 field_2;
    private final Class228 field_3;
    private final Class228 field_4;

    public Class631() {
        super(Class15.field_25);
        if (Class192.c() >= 23) {
            this.field_1 = this.b("field_70462_a", true, Class15.field_228);
            this.field_2 = this.b("armorInventory", true, Class15.field_228);
        } else {
            this.field_1 = this.b("mainInventory", true, Class261.b(Class15.field_26));
            this.field_2 = this.b("armorInventory", true, Class261.b(Class15.field_26));
        }
        this.field_3 = this.a("getStackInSlot", true, Class15.field_26, new Class[]{Integer.TYPE});
        this.field_4 = this.a("getItemStack", true, Class15.field_26, new Class[0]);
    }

    public int e(Object object) {
        return this.field_0.c(object);
    }

    public void a(Object object, int n) {
        this.field_0.a(object, n);
    }

    public Object[] c(Object object) {
        return this.field_1.e(object);
    }

    private Object[] method_0(Object object) {
        return this.field_2.e(object);
    }

    public AbstractList f(Object object) {
        return (AbstractList)this.field_1.f(object);
    }

    private AbstractList method_1(Object object) {
        return (AbstractList)this.field_2.f(object);
    }

    public Object b(Object object, int n) {
        return this.field_3.e(object, n);
    }

    private Object method_2(Object object) {
        return this.field_4.e(object, new Object[0]);
    }

    static AbstractList method_3(Class631 class631, Object object) {
        return class631.method_1(object);
    }

    static Object[] method_4(Class631 class631, Object object) {
        return class631.method_0(object);
    }

    static Object method_5(Class631 class631, Object object) {
        return class631.method_2(object);
    }
}

