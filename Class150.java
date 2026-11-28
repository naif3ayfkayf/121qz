/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashMap;
import java.util.Map;
import manthe.Class1086;
import manthe.Class145;
import manthe.Class169;
import manthe.Class24;
import manthe.Class967;

public class Class150
extends Class145<Class967, Class1086<Class967>> {
    private final Map<Class169, Class967> field_0 = new HashMap<Class169, Class967>();
    private Class967[] field_1;
    private final String field_2;

    public Class150(Object object, String string, String string2, Class1086<Class967> class1086) {
        super(object, string, class1086);
        this.field_2 = string2;
    }

    public static Class150 a(Object object, String string, String string2, String string3, Class967 class967, int n, Class967[] class967Array) {
        Class1086 class1086 = new Class1086(string2, n, class967Array);
        class1086.b(10.0);
        Class150 class150 = new Class150(object, string, string2, class1086);
        ((Class1086)class150.c()).b(string3);
        class150.a(class967);
        class1086.a(class150);
        class1086.j().add(new Class24());
        Class967[] class967Array2 = class967Array;
        int n6 = class967Array2.length;
        int n10 = 0;
        while (true) {
            if (n10 >= n6) {
                class150.field_1 = class967Array;
                class1086.a(class967);
                return class150;
            }
            Class967 class9672 = class967Array2[n10];
            class9672.a(class150);
            ++n10;
        }
    }

    public static Class150 a(Object object, String string, String string2, String string3, Class967 class967, Class967 ... class967Array) {
        return Class150.a(object, string, string2, string3, class967, 1, class967Array);
    }

    public static Class150 a(Object object, String string, String string2, Class967 class967, Class967 ... class967Array) {
        return Class150.a(object, string, string, string2, class967, 1, class967Array);
    }

    public static Class150 a(Object object, String string, String string2, Class967 class967, int n, Class967 ... class967Array) {
        return Class150.a(object, string, string, string2, class967, n, class967Array);
    }

    public static Class150 a(Object object, String string, Class967 class967, Class967 ... class967Array) {
        return Class150.a(object, string, string, class967, class967Array);
    }

    public Class967[] u() {
        return this.field_1;
    }

    public Class967 v() {
        return ((Class1086)this.c()).a();
    }

    @Override
    public void a(Class967 class967) {
        if (this.v().equals(class967)) {
            return;
        }
        if (this.b() == null) {
            this.a(class967);
        }
        ((Class1086)this.c()).a(class967);
    }

    @Override
    public void a(int n) {
        this.a(this.u()[n]);
    }

    public int w() {
        int n = 0;
        while (n < this.u().length) {
            if (this.v().equals(this.u()[n])) {
                return n;
            }
            ++n;
        }
        return 0;
    }

    @Override
    public void a(String string) {
        Class150 class150 = this.v().e();
        if (class150 == null) {
            return;
        }
        Class967 class967 = Class967.a(class150, string);
        if (class967 == null) {
            return;
        }
        this.a(class967);
    }

    @Override
    public boolean s() {
        return true;
    }

    @Override
    public boolean b(Class169 class169) {
        return !this.field_0.containsKey(class169) || this.v().equals(this.field_0.get(class169));
    }

    public void a(Class169 class169, Class967 class967) {
        this.field_0.put(class169, class967);
    }

    public void a(Class967 class967, Class169 ... class169Array) {
        this.a(class169Array);
        Class169[] class169Array2 = class169Array;
        int n = class169Array2.length;
        int n6 = 0;
        while (n6 < n) {
            Class169 class169 = class169Array2[n6];
            this.field_0.put(class169, class967);
            ++n6;
        }
        return;
    }

    @Override
    public String H() {
        return this.field_2;
    }

    @Override
    public void b(Object object) {
        this.a((Class967)object);
    }

    @Override
    public Object n() {
        return this.v();
    }
}

