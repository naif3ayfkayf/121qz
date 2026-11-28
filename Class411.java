/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class281;
import manthe.Class424;
import manthe.Class487;
import manthe.Class639;

public class Class411
extends Class281 {
    public Class411(Object object) {
        super(object);
    }

    public String g() {
        if (Class192.c() > 13) {
            return new Class487(this.b).g().g();
        }
        return Class639.method_4(Class411.a.M().field_81, this.b);
    }

    public int h() {
        return Class639.method_5(Class411.a.M().field_81, this.b);
    }

    public Class424 a(int n) {
        return new Class424(Class639.method_6(Class411.a.M().field_81, this.b, n));
    }

    public boolean f() {
        if (Class192.c() > 13) {
            return new Class487(this.b).h();
        }
        return Class639.method_7(Class411.a.M().field_81, this.b);
    }
}

