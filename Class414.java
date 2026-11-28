/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class284;
import manthe.Class437;

public class Class414
extends Class437 {
    public Class414(Object object) {
        super(object);
    }

    public float j() {
        return Class414.a.M().field_159.a(this.a());
    }

    public float k() {
        return Class414.a.M().field_159.c(this.a());
    }

    public int l() {
        if (Class192.c() < 23) {
            return Class414.a.M().field_159.b(this.a());
        }
        Class284 class284 = new Class284(Class414.a.M().field_159.d(this.a()));
        if (class284.e()) {
            return 0;
        }
        return Class414.a.M().field_159.d(this.a()).equals(Class284.f().a()) ? 0 : 1;
    }
}

