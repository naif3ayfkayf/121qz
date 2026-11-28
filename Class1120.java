/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class15;
import manthe.Class154;
import manthe.Class192;
import manthe.Class312;
import manthe.Class343;
import manthe.Class755;

public class Class1120
extends Class1129 {
    public Class1120() {
        super(Class15.field_174, Class192.c() == 13 ? 3 : 0);
    }

    @Override
    public void a(Object object) {
        Class343 class343 = new Class343(object);
        Class755 class755 = class343.g().equals(Class312.g()) ? new Class755(Class154.field_0) : new Class755(Class154.field_1);
        class755.fire();
    }
}

