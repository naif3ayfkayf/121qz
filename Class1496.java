/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1025;
import manthe.Class1054;
import manthe.Class106;
import manthe.Class1287;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class744;
import manthe.Class750;
import manthe.Class751;
import manthe.Class938;

public class Class1496
extends Class1405 {
    public Class1496() {
        super("DuelInfo", 0, 0, Class106.field_0, null);
    }

    @Override
    public void k() {
        this.z();
    }

    public Class1054 S() {
        Class1025 class1025;
        Iterator<Class1025> iterator = Class938.field_6.F().d().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((class1025 = iterator.next()) instanceof Class1054));
        return (Class1054)class1025;
    }

    @Override
    public void a(Class744 class744) {
        Class1054 class1054 = this.S();
        if (class1054 == null) {
            return;
        }
        class1054.a(class744);
        if (Class1516.b(Class1287.class) != null) {
            Class1516.b(Class1287.class).a(class744);
        }
    }

    @Override
    public void a(Class750 class750) {
        Class1054 class1054 = this.S();
        if (class1054 == null) {
            return;
        }
        class1054.a(class750);
        if (Class1516.b(Class1287.class) != null) {
            Class1516.b(Class1287.class).a(class750);
        }
    }

    @Override
    public void a(Class751 class751) {
        Class1054 class1054 = this.S();
        if (class1054 == null) {
            return;
        }
        class1054.a(class751);
        if (Class1516.b(Class1287.class) != null) {
            Class1516.b(Class1287.class).a(class751);
        }
    }
}

