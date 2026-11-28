/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class187;
import manthe.Class761;
import manthe.Class938;

public class Class1260
implements Class187 {
    private final Class1516 field_0 = Class938.field_6.H().b(Class1516.class);
    private static String[] field_1;

    @Override
    public void a(Class761 class761) {
        this.field_0.W();
        Iterator<Class1405> iterator = Class938.field_6.H().f().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Class938.field_6.r().c();
                return;
            }
            Class1405 class1405 = iterator.next();
            class1405.t();
        }
    }

    public static void b(String[] stringArray) {
        field_1 = stringArray;
    }

    public static String[] b() {
        return field_1;
    }

    static {
        if (Class1260.b() != null) {
            Class1260.b(new String[4]);
        }
    }
}

