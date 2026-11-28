/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.ao_0;
import manthe.kl_0;
import manthe.on;

public class l3
extends kl_0 {
    private Object d;
    private Object e;
    private int i;
    private int f;
    private int g;
    private boolean h;

    public l3(Object object, Object object2, int n, int n6, int n10) {
        this.d = object;
        this.e = object2;
        this.i = n;
        this.f = n6;
        this.g = n10;
    }

    public boolean isResult() {
        return this.h;
    }

    @Override
    public boolean fire() {
        on.p.H().b(ao_0.class).a(this);
        if (this.d()) {
            this.h = on.p.M().y.f.h(this.d, this.e, this.i, this.f, this.g, Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(1.0f));
        }
        return super.fire();
    }
}

