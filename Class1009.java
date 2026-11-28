/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1493;
import manthe.Class424;
import manthe.Class434;
import manthe.Class440;

class Class1009
implements Comparator<Class434> {
    final Class1493 field_0;

    Class1009(Class1493 class1493) {
        this.field_0 = class1493;
    }

    public int a(Class434 class434, Class434 class4342) {
        Class424 class424 = class434.f();
        Class424 class4242 = class4342.f();
        Class440 class440 = new Class440(class424.k());
        Class440 class4402 = new Class440(class4242.k());
        float f10 = (float)class440.k() * class440.l();
        float f11 = (float)class4402.k() * class4402.l();
        return Float.compare(f10, f11);
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class434)object, (Class434)object2);
    }
}

