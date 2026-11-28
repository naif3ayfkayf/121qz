/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class66;

public class Class900
implements Comparator<Class66> {
    public int a(Class66 class66, Class66 class662) {
        return class66.H().compareTo(class662.H());
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class66)object, (Class66)object2);
    }
}

