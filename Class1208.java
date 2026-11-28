/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1251;

class Class1208 {
    private final Object field_0;
    private final long field_1;

    private Class1208(Object object) {
        this.field_0 = object;
        this.field_1 = System.currentTimeMillis();
    }

    public Object a() {
        return this.field_0;
    }

    public boolean a(long l) {
        long l6 = System.currentTimeMillis();
        return l6 - this.field_1 > l;
    }

    Class1208(Object object, Class1251 class1251) {
        this(object);
    }
}

