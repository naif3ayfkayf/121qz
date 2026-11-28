/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.AbstractList;
import manthe.Class192;
import manthe.Class281;
import manthe.Class424;
import manthe.Class631;

public class Class369
extends Class281 {
    public Class369(Object object) {
        super(object);
    }

    public int i() {
        return Class369.a.M().field_30.e(this.b);
    }

    public void a(int n) {
        Class369.a.M().field_30.a(this.b, n);
    }

    public Object[] h() {
        if (Class192.c() >= 23) {
            AbstractList abstractList = Class369.a.M().field_30.f(this.b);
            return abstractList.toArray();
        }
        return Class369.a.M().field_30.c(this.b);
    }

    public Object[] g() {
        if (Class192.c() >= 23) {
            AbstractList abstractList = Class631.method_3(Class369.a.M().field_30, this.b);
            return abstractList.toArray();
        }
        return Class631.method_4(Class369.a.M().field_30, this.b);
    }

    public Class424 b(int n) {
        return new Class424(Class369.a.M().field_30.b(this.b, n));
    }

    public Class424 f() {
        return new Class424(Class631.method_5(Class369.a.M().field_30, this.b));
    }
}

