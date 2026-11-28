/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class181;
import manthe.Class193;
import manthe.Class336;

public class Class182
extends Class181 {
    public final static float field_0 = -999.0f;
    private final float field_1;
    private final float field_2;

    public Class182(float f10, float f11) {
        this.field_1 = f10;
        this.field_2 = f11;
    }

    @Override
    public boolean f() {
        if (this.field_1 == -999.0f) {
            return true;
        }
        int n = (int)Class193.a((double)((this.field_1 - Class336.k().U()) % 360.0f));
        if (!((float)Math.abs(n) > this.b)) {
            return true;
        }
        this.c = n > 0 ? (this.c += this.a()) : (this.c -= this.a());
        return false;
    }

    @Override
    public boolean d() {
        if (this.field_2 == -999.0f) {
            return true;
        }
        int n = (int)Class193.a((double)((this.field_2 - Class336.k().K()) % 360.0f));
        if (!((float)Math.abs(n) > this.b)) {
            return true;
        }
        this.f = n > 0 ? (this.f += this.a()) : (this.f -= this.a());
        return false;
    }
}

