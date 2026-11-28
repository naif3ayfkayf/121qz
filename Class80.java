/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import java.util.Map;
import manthe.Class898;

class Class80
implements Comparator {
    final Class898 field_0;

    Class80(Class898 class898) {
        this.field_0 = class898;
    }

    public int compare(Object object, Object object2) {
        return ((Integer)((Map.Entry)object).getValue()).compareTo((Integer)((Map.Entry)object2).getValue());
    }
}

