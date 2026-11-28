/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class761;
import manthe.Class938;

public class Class739
extends Class761 {
    private final String field_0;
    private String field_1;

    public Class739(String string, String string2) {
        this.field_0 = string;
        this.field_1 = string2;
    }

    @Override
    public boolean fire() {
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (!class1405.N()) continue;
            class1405.a(this);
        }
        return this.d();
    }

    public String getUserName() {
        return this.field_0;
    }

    public String getDisplayName() {
        return this.field_1;
    }

    public void setDisplayName(String string) {
        this.field_1 = string;
    }
}

