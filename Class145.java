/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.Class169;
import manthe.Class24;
import manthe.Class281;
import manthe.Class945;

public abstract class Class145<K, C extends Class945>
extends Class169<K, C> {
    private final List<Class169> field_0 = new ArrayList<Class169>();
    private static Class281[] field_1;

    public Class145(Object object, String string, C c2) {
        super(object, string, c2);
        this.c().j().add(new Class24());
    }

    public List<Class169> t() {
        return this.field_0;
    }

    public Class169 r() {
        Class169 class169;
        Iterator<Class169> iterator = this.t().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class169 = iterator.next()).equals(this.t().get(this.t().size() - 1)));
        if (!(class169 instanceof Class145)) {
            return class169;
        }
        Class145 class145 = (Class145)class169;
        if (!class145.t().isEmpty() && class145.s()) {
            Class169 class1692 = class145.t().get(class145.t().size() - 1);
            if (!class145.t().isEmpty()) {
                return class145.r();
            }
            return class1692;
        }
        return class169;
    }

    public Class145 a(Class169 ... class169Array) {
        Class169[] class169Array2 = class169Array;
        int n = class169Array2.length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                this.field_0.addAll(Arrays.asList(class169Array));
                return this;
            }
            Class169 class169 = class169Array2[n6];
            class169.a(this);
            ++n6;
        }
    }

    public abstract boolean s();

    public abstract boolean b(Class169 var1);

    public static void b(Class281[] class281Array) {
        field_1 = class281Array;
    }

    public static Class281[] a() {
        return field_1;
    }

    static {
        if (Class145.a() == null) {
            Class145.b(new Class281[5]);
        }
    }
}

