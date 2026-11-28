/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1025;
import manthe.Class1048;
import manthe.Class106;
import manthe.Class1405;
import manthe.Class336;
import manthe.Class758;
import manthe.Class938;

public class Class1495
extends Class1405 {
    public Class1495() {
        super("CPSMod", 0, 0, Class106.field_0, null);
    }

    @Override
    public void k() {
    }

    public Class1048 S() {
        Class1025 class1025;
        Iterator<Class1025> iterator = Class938.field_6.F().d().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((class1025 = iterator.next()) instanceof Class1048));
        return (Class1048)class1025;
    }

    @Override
    public void a(Class758 class758) {
        Class1048 class1048 = this.S();
        if (class1048 == null) {
            return;
        }
        int n = Class336.s().m().i();
        if (class758.getButtonState() && class758.getButton() == n + 100) {
            class1048.a(System.currentTimeMillis());
        }
    }
}

