/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class281;
import manthe.Class473;

public class Class437
extends Class281 {
    private static boolean field_0;

    public Class437(Object object) {
        super(object);
    }

    public int f() {
        if (field_0) {
            return Class437.a.M().field_97.c(this.b);
        }
        return this.i().h();
    }

    public int g() {
        if (field_0) {
            return Class437.a.M().field_97.b(this.b);
        }
        return this.i().f();
    }

    public int h() {
        if (field_0) {
            return Class437.a.M().field_97.d(this.b);
        }
        return this.i().g();
    }

    public Class473 i() {
        return new Class473(Class437.a.M().field_97.a(this.b));
    }

    static boolean method_0(boolean bl) {
        field_0 = bl;
        return field_0;
    }
}

