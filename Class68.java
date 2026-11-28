/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class28;
import manthe.Class36;

class Class68 {
    private final Class field_0;
    Class28 field_1 = new Class36();
    private long field_2;

    public Class68(Class clazz) {
        this.field_0 = clazz;
    }

    public void e() {
        this.field_1.d();
    }

    public void b() {
        this.field_2 += this.field_1.c();
    }

    public long d() {
        return this.field_2;
    }

    public void a() {
        this.field_2 = 0L;
    }

    public Class c() {
        return this.field_0;
    }
}

