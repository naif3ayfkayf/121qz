/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class28;

public class Class36
extends Class28 {
    @Override
    public long c() {
        return System.nanoTime() - this.c;
    }

    @Override
    public boolean a(long l) {
        return this.c() >= l;
    }

    @Override
    public void d() {
        this.c = System.nanoTime();
    }
}

