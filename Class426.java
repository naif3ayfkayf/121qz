/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class281;
import manthe.Class434;
import manthe.Class645;

public class Class426
extends Class281 {
    public Class426(Object object) {
        super(object);
    }

    public List<Class434> f() {
        List list = Class426.a.M().field_35.a(this.b);
        ArrayList<Class434> arrayList = new ArrayList<Class434>();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            arrayList.add(new Class434(e10));
        }
        return arrayList;
    }

    public int g() {
        return Class426.a.M().field_35.b(this.b);
    }

    public Class434 a(int n) {
        return new Class434(Class645.method_1(Class426.a.M().field_35, this.b, n));
    }
}

