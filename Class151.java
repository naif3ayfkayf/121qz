/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1053;
import manthe.Class1068;
import manthe.Class1405;
import manthe.Class169;
import manthe.Class209;
import manthe.Class404;

public class Class151
extends Class169<Class209, Class1068> {
    private Class209 field_0 = new Class209(this, true, false, false, false, false, false, false);

    public Class151(Object object, String string, Class1068 class1068) {
        super(object, string, class1068);
    }

    public static Class151 a(Class1405 class1405) {
        Class1068 class1068 = new Class1068("Targets");
        class1068.b(10.0);
        Class151 class151 = new Class151((Object)class1405, "Target Settings " + class1405.H(), class1068);
        class1068.a(class151);
        Class1053 class1053 = new Class1053(class151);
        class1068.a(class1053);
        return class151;
    }

    public boolean a(Class404 class404) {
        return this.r().a(class404);
    }

    public Class209 r() {
        return this.field_0;
    }

    @Override
    public void a(Class209 class209) {
        this.field_0 = class209;
    }

    @Override
    public void a(String string) {
        this.r().a(string);
    }

    @Override
    public void b(Object object) {
        this.a((Class209)object);
    }

    @Override
    public Object n() {
        return this.r();
    }
}

