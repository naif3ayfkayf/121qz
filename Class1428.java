/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class33;

final class Class1428
implements Comparator<Class33> {
    Class1428() {
    }

    public int a(Class33 class33, Class33 class332) {
        if (class33.m() == class332.m()) {
            return 0;
        }
        return class33.m() > class332.m() ? -1 : 1;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class33)object, (Class33)object2);
    }
}

