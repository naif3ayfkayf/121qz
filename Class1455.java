/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1219;

public class Class1455
implements Comparator<Class1219> {
    int field_0;

    public Class1455(int n) {
        this.field_0 = n;
    }

    public int a(Class1219 class1219, Class1219 class12192) {
        int n = this.field_0;
        int n6 = class1219.a();
        int n10 = class12192.a();
        int n11 = n6 > n ? n6 - n : n - n6;
        int n12 = n10 > n ? n10 - n : n - n10;
        return n11 < n12 ? -1 : 0;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class1219)object, (Class1219)object2);
    }
}

