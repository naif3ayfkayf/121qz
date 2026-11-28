/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import manthe.Class1025;
import manthe.Class1069;

public class Class92 {
    private final List<Class1025> field_0 = new ArrayList<Class1025>();
    private Class1069 field_1;

    public Class92(Class1025 ... class1025Array) {
        this.field_0.addAll(Arrays.asList(class1025Array));
    }

    public Class92(List<Class1025> list) {
        this.field_0.addAll(list);
    }

    public List<Class1025> a() {
        return this.field_0;
    }

    public Class1069 b() {
        return this.field_1;
    }

    public void a(Class1069 class1069) {
        this.field_1 = class1069;
    }
}

