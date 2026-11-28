/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class118;
import manthe.Class336;
import manthe.Class363;

public class Class101
extends Class118 {
    private boolean field_0 = false;

    public Class101() {
        super(true);
    }

    @Override
    public void f() {
        Class363 class363 = Class336.k();
        this.a(class363);
        this.m = class363.U() + 180.0f;
        this.c = this.field_0 ? 0.0f : -class363.K();
        super.f();
    }

    public void d(boolean bl) {
        this.field_0 = bl;
    }
}

