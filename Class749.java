/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class1452;
import manthe.Class336;
import manthe.Class44;
import manthe.Class761;
import manthe.Class938;

public class Class749
extends Class761 {
    private final int field_0;
    private final boolean field_1;

    public Class749(int n, boolean bl) {
        this.field_0 = n;
        this.field_1 = bl;
    }

    public boolean isDown() {
        return this.field_1;
    }

    public int getKey() {
        return this.field_0;
    }

    @Override
    public boolean fire() {
        if (this.field_0 > 0 && this.field_1 && Class336.x().a() == null) {
            for (Class44 class1452 : Class938.field_6.l().d()) {
                if (class1452.a(this.field_0)) continue;
            }
        }
        Iterator<Class1452> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            class1405.a(this);
        }
        return this.d();
    }
}

