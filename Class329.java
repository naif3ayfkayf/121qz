/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class280;

public class Class329
extends Class280 {
    public Class329(Object object) {
        super(object);
    }

    public static Class329 h() {
        try {
            return new Class329(Class15.field_47.newInstance());
        }
        catch (Exception exception) {
            return null;
        }
    }

    public int g() {
        return Class329.a.M().field_50.a(this.b);
    }

    public void a(int n) {
        Class329.a.M().field_50.a(this.b, n);
    }

    public boolean i() {
        return Class329.a.M().field_50.b(this.b);
    }

    public void c(boolean bl) {
        Class329.a.M().field_50.a(this.b, bl);
    }
}

