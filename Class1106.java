/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class15;
import manthe.Class154;
import manthe.Class192;
import manthe.Class312;
import manthe.Class336;
import manthe.Class340;
import manthe.Class769;

public class Class1106
extends Class1129 {
    public Class1106() {
        super(Class15.field_164, Class192.c() == 13 ? 3 : 0);
    }

    @Override
    public void a(Object object) {
        Class340 class340 = new Class340(object);
        if (!class340.h().equals(Class336.k())) {
            return;
        }
        Class769 class769 = class340.g().equals(Class312.g()) ? new Class769(class340.h(), Class154.field_0) : new Class769(class340.h(), Class154.field_1);
        class769.fire();
    }
}

