/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class298;
import manthe.Class938;
import manthe.Class992;

public class Class993
extends Class992 {
    private final Class1516 field_0 = Class938.field_6.H().b(Class1516.class);

    public Class993(Class1129 class1129) {
        super(class1129);
    }

    @Override
    public void a(Object object) {
        Class298 class298 = new Class298(object);
        if (class298.f()) {
            return;
        }
        if (class298.g()) {
            this.field_0.W();
            for (Class1405 class1405 : Class938.field_6.H().f()) {
                class1405.t();
            }
            Class938.field_6.r().c();
        }
    }
}

