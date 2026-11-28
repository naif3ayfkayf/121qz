/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import manthe.Class145;
import manthe.Class1516;
import manthe.Class169;
import manthe.Class991;

public class Class133
extends Class145<Boolean, Class991> {
    private boolean field_0;
    private static String[] field_1;

    public Class133(Object object, String string, Class991 class991) {
        super(object, string, class991);
    }

    public Class133(Object object, String string, boolean bl) {
        super(object, string, new Class991(string, 10.0));
        ((Class991)this.c()).b(10.0);
        ((Class991)this.c()).g(bl);
        this.a(Boolean.valueOf(bl));
        ((Class991)this.c()).a(this);
    }

    public Class133(Object object, String string, String string2, boolean bl) {
        super(object, string, new Class991(string2, 10.0));
        ((Class991)this.c()).b(10.0);
        ((Class991)this.c()).g(bl);
        this.a(Boolean.valueOf(bl));
        ((Class991)this.c()).a(this);
    }

    public static Class133 a(Object object, String string, String string2, boolean bl) {
        Class991 class991 = new Class991(string2, 10.0);
        class991.b(10.0);
        class991.g(bl);
        Class133 class133 = new Class133(object, string, class991);
        class133.a(Boolean.valueOf(bl));
        class991.a(class133);
        return class133;
    }

    public static Class133 a(Object object, String string, boolean bl, String string2) {
        Class133 class133 = Class133.a(object, string, string, bl);
        ((Class991)class133.c()).b(string2);
        return class133;
    }

    public static Class133 a(Object object, String string, boolean bl) {
        return Class133.a(object, string, string, bl);
    }

    public Boolean u() {
        return ((Class991)this.c()).G();
    }

    @Override
    public void a(Boolean bl) {
        if (this.b() == null) {
            this.a(bl);
        }
        ((Class991)this.c()).g(bl);
    }

    public Boolean x() {
        if (!((Class991)this.c()).N()) {
            return this.u();
        }
        if (Class1.ib()) {
            return this.u();
        }
        return false;
    }

    public boolean w() {
        return ((Class991)this.c()).N() && !Class1.ib();
    }

    public Class133 d(boolean bl) {
        ((Class991)this.c()).h(bl);
        return this;
    }

    @Override
    public void a(String string) {
        this.a((Boolean)Boolean.parseBoolean(string));
    }

    @Override
    public boolean s() {
        return ((Class991)this.c()).G();
    }

    @Override
    public boolean b(Class169 class169) {
        return this.y();
    }

    public void e(boolean bl) {
        this.field_0 = bl;
    }

    public boolean y() {
        if (Class1516.field_2.ab()) {
            return this.u();
        }
        return this.field_0;
    }

    @Override
    public void b(Object object) {
        this.a((Boolean)object);
    }

    @Override
    public Object n() {
        return this.u();
    }

    public static void b(String[] stringArray) {
        field_1 = stringArray;
    }

    public static String[] v() {
        return field_1;
    }

    static {
        if (Class133.v() == null) {
            Class133.b(new String[2]);
        }
    }
}

