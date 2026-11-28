/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class154;
import manthe.Class312;
import manthe.Class330;
import manthe.Class754;
import manthe.Class992;

public class Class983
extends Class992 {
    public Class983(Class1129 class1129) {
        super(class1129);
    }

    @Override
    public void a(Object object) {
        Class330 class330 = new Class330(object);
        Class754 class754 = class330.g().equals(Class312.g()) ? new Class754(Class154.field_0, class330.h()) : new Class754(Class154.field_1, class330.h());
        class754.fire();
    }
}

