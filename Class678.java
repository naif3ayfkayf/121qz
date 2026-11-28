/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Set;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class678
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private final Class64 field_2;
    private final Class64 field_3;
    private final Class64 field_4;
    private Class228 field_5;

    public Class678() {
        super(Class15.field_215);
        if (Class192.c() > 13) {
            this.field_0 = this.b("x", true, Double.TYPE);
            this.field_1 = this.b("y", true, Double.TYPE);
            this.field_2 = this.b("z", true, Double.TYPE);
        } else {
            this.field_0 = this.b("field_148940_a", false, Double.TYPE);
            this.field_1 = this.b("field_148938_b", false, Double.TYPE);
            this.field_2 = this.b("field_148939_c", false, Double.TYPE);
        }
        if (Class192.c() > 13) {
            this.field_5 = this.a("func_179834_f", Class281.field_1, Set.class, new Class[0]);
        }
        this.field_3 = this.b("field_148936_d", Class281.field_1, Float.TYPE);
        this.field_4 = this.b("field_148937_e", Class281.field_1, Float.TYPE);
    }

    public float f(Object object) {
        return this.field_3.b(object);
    }

    public float e(Object object) {
        return this.field_4.b(object);
    }

    public void a(Object object, float f10) {
        this.field_3.a(object, f10);
    }

    public void b(Object object, float f10) {
        this.field_4.a(object, f10);
    }

    public double d(Object object) {
        return this.field_0.b(object);
    }

    public double b(Object object) {
        return this.field_1.b(object);
    }

    public double a(Object object) {
        return this.field_2.b(object);
    }

    public Object c(Object object) {
        return this.field_5.e(object, new Object[0]);
    }
}

