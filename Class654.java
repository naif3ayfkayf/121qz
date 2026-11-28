/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class654
extends Class489 {
    private final Class228 field_0;
    private final Class64 field_1 = this.b("hitVec", true, Class15.field_181);
    private final Class64 field_2 = this.b("entityHit", true, Class15.field_2);
    private final Class64 field_3 = this.b("typeOfHit", true, Class15.field_184);
    private final Class64 field_4;
    private Class228 field_5;
    private Class64 field_6;
    private Class64 field_7;
    private Class64 field_8;
    private Class64 field_9;

    public Class654() {
        super(Class15.field_183);
        if (Class192.c() == 13) {
            this.field_6 = this.b("blockX", true, Integer.TYPE);
            this.field_7 = this.b("blockY", true, Integer.TYPE);
            this.field_8 = this.b("blockZ", true, Integer.TYPE);
            this.field_4 = this.b("sideHit", true, Integer.TYPE);
        } else {
            this.field_9 = this.b("blockPos", true, Class15.field_169);
            this.field_4 = this.b("sideHit", true, Class15.field_170);
        }
        this.field_0 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_2, Class15.field_181});
        if (Class192.c() > 13) {
            this.field_5 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_184, Class15.field_181, Class15.field_170, Class15.field_169});
        }
    }

    public Object a(Object object) {
        return this.field_1.f(object);
    }

    public Object b(Object object, Object object2) {
        return this.field_0.a(new Object[]{object, object2});
    }

    public Object a(Object object, Object object2, Object object3, Object object4) {
        return this.field_5.a(new Object[]{object, object2, object3, object4});
    }

    public Object e(Object object) {
        return this.field_2.f(object);
    }

    public void a(Object object, Object object2) {
        this.field_2.a(object, object2);
    }

    private Object method_0(Object object) {
        return this.field_3.f(object);
    }

    public int c(Object object) {
        return this.field_6.c(object);
    }

    public int f(Object object) {
        return this.field_7.c(object);
    }

    public int h(Object object) {
        return this.field_8.c(object);
    }

    public Object d(Object object) {
        return this.field_9.f(object);
    }

    public int g(Object object) {
        return this.field_4.c(object);
    }

    public Object b(Object object) {
        return this.field_4.f(object);
    }

    static Object method_1(Class654 class654, Object object) {
        return class654.method_0(object);
    }
}

