/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class326;
import manthe.Class404;
import manthe.Class784;
import manthe.Class938;

public class Class777
extends Class784 {
    private final Class326 field_0;

    public Class777(Class326 class326) {
        super(class326);
        this.field_0 = class326;
    }

    public Class404 getEntity() {
        return this.field_0.g();
    }

    public double getX() {
        return this.field_0.k();
    }

    public double getY() {
        return this.field_0.h();
    }

    public double getZ() {
        return this.field_0.i();
    }

    @Override
    public boolean fire() {
        Iterator<Class1405> iterator = Class938.field_6.H().f().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            class1405.a(this);
        }
        return this.d();
    }
}

