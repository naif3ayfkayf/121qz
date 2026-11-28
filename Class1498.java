/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1025;
import manthe.Class106;
import manthe.Class1078;
import manthe.Class1405;
import manthe.Class735;
import manthe.Class938;

public class Class1498
extends Class1405 {
    public Class1498() {
        super("TargetInfo", 0, 0, Class106.field_0, null);
    }

    @Override
    public void k() {
        this.z();
    }

    public Class1078 S() {
        Class1025 class1025;
        Iterator<Class1025> iterator = Class938.field_6.F().d().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((class1025 = iterator.next()) instanceof Class1078));
        return (Class1078)class1025;
    }

    @Override
    public void a(Class735 class735) {
        Class1078 class1078 = this.S();
        if (class1078 == null) {
            return;
        }
        class1078.a(class735);
    }
}

