/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class154;
import manthe.Class356;
import manthe.Class761;
import manthe.Class938;

public class Class769
extends Class761 {
    private final Class356 field_0;

    public Class769(Class356 class356, int n) {
        this.field_0 = class356;
        this.a = n;
    }

    @Override
    public boolean fire() {
        if (!this.getPlayer().a(Class15.field_4)) {
            return false;
        }
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (!class1405.N()) continue;
            if (this.a() == Class154.field_0) {
                class1405.b(this);
                continue;
            }
            class1405.a(this);
        }
        return this.d();
    }

    public Class356 getPlayer() {
        return this.field_0;
    }
}

