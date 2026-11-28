/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class33;

final class Class941
implements Comparator<Class33> {
    Class941() {
    }

    public int a(Class33 class33, Class33 class332) {
        if (class33.t() == class332.t()) {
            return 0;
        }
        return class33.t() > class332.t() ? -1 : 1;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class33)object, (Class33)object2);
    }
}

