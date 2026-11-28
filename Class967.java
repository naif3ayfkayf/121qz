/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import manthe.Class1067;
import manthe.Class150;
import manthe.Class66;

public class Class967
implements Class66 {
    public static HashMap<Class150, List<Class967>> field_0 = new HashMap();
    private final String field_1;
    private final Class1067 field_2;
    private Class150 field_3;
    private boolean field_4;
    private static String field_5;

    public Class967(String string, double d3) {
        this.field_1 = string;
        this.field_2 = new Class1067(string, false);
        this.field_2.z().e(130.0);
    }

    public Class967(String string) {
        this(string, 1.0);
    }

    public static Class967 a(Class150 class150, String string) {
        Class967 class967;
        List<Class967> list = field_0.get(class150);
        Iterator<Class967> iterator = list.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class967 = iterator.next()).d().equalsIgnoreCase(string));
        return class967;
    }

    @Override
    public String H() {
        return this.field_1;
    }

    public String d() {
        return this.field_1.replace("\u00a7", "");
    }

    public Class150 e() {
        return this.field_3;
    }

    public void a(Class150 class150) {
        this.field_3 = class150;
        if (!field_0.containsKey(class150)) {
            field_0.put(class150, new ArrayList());
        }
        field_0.get(class150).add(this);
    }

    public String toString() {
        return this.field_1.replace("\u00a7", "");
    }

    public boolean c() {
        return this.field_4;
    }

    public void a(boolean bl) {
        this.field_4 = bl;
    }

    public Class1067 a() {
        return this.field_2;
    }

    static {
        Class967.b("nCG2Bc");
    }

    public static void b(String string) {
        field_5 = string;
    }

    public static String b() {
        return field_5;
    }
}

