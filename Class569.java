/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Collection;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class569
extends Class489 {
    public Class228 field_0 = this.a("size", false, Integer.TYPE, new Class[0]);
    public Class228 field_1 = this.a("values", false, Collection.class, new Class[0]);

    public Class569() {
        super(Class15.field_281);
    }

    public int a(Object object) {
        return this.field_0.o(object, new Object[0]);
    }

    public Collection b(Object object) {
        return (Collection)this.field_1.e(object, new Object[0]);
    }
}

