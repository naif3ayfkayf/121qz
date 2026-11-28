/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.I;
import manthe.Y;
import manthe.ds_2;

public class J
extends I {
    public final static float i = -999.0f;
    private final float h;
    private final float g;

    public J(float f10, float f11) {
        this.h = f10;
        this.g = f11;
    }

    @Override
    public boolean f() {
        if (this.h == -999.0f) {
            return true;
        }
        int n = (int)Y.a((double)((this.h - ds_2.k().U()) % 360.0f));
        if (!((float)Math.abs(n) > this.b)) {
            return true;
        }
        this.c = n > 0 ? (this.c += this.a()) : (this.c -= this.a());
        return false;
    }

    @Override
    public boolean d() {
        if (this.g == -999.0f) {
            return true;
        }
        int n = (int)Y.a((double)((this.g - ds_2.k().K()) % 360.0f));
        if (!((float)Math.abs(n) > this.b)) {
            return true;
        }
        this.f = n > 0 ? (this.f += this.a()) : (this.f -= this.a());
        return false;
    }
}

