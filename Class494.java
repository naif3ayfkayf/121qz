/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Set;
import manthe.Class404;
import manthe.Class498;

public class Class494
extends Class498 {
    public Class494(Object object) {
        super(object);
    }

    public Set l() {
        return Class494.a.M().field_14.a(this.b);
    }

    @Override
    public Class404 a(int n) {
        return new Class404(Class494.a.M().field_14.a(this.b, n));
    }

    public void a(int n, Class404 class404) {
        Class494.a.M().field_14.a(this.b, n, class404);
    }
}

