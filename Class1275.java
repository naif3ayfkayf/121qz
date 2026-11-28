/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class106;
import manthe.Class1297;
import manthe.Class1336;
import manthe.Class1337;
import manthe.Class1369;
import manthe.Class1405;
import manthe.Class938;

public class Class1275
extends Class1336 {
    private static Class1275 field_0;

    public Class1275() {
        super(Class106.field_7);
        field_0 = this;
    }

    @Override
    public void ap() {
        this.Y = new Class1369(this, "newfavorites", "Favorites");
        this.a(this.Y);
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    public static void ar() {
        field_0.J();
        CopyOnWriteArrayList<Class1405> copyOnWriteArrayList = new CopyOnWriteArrayList<Class1405>(Class938.field_6.A().b());
        Iterator iterator = copyOnWriteArrayList.iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = (Class1405)iterator.next();
            Class1337 class1337 = new Class1337(field_0, class1405);
            field_0.a((Class1297)class1337, new Object[0]);
            class1337.R();
        }
        return;
    }

    public static Class1337 c(Class1405 class1405) {
        Class1297 class1297;
        Iterator<Class1297> iterator = field_0.w().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((class1297 = iterator.next()) instanceof Class1337) || !((Class1337)class1297).S().equals(class1405));
        return (Class1337)class1297;
    }

    public static Class1275 aq() {
        return field_0;
    }
}

