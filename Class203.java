/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import manthe.Class1050;
import manthe.Class1067;
import manthe.Class336;
import manthe.Class945;

public class Class203 {
    private final String field_0;
    private final Class1067 field_1;
    private final List<Class945> field_2 = new ArrayList<Class945>();

    public Class203(String string) {
        this.field_0 = string;
        this.field_1 = new Class1050(string, "    " + string, 0.25f, 2.0f, 3.5f, true);
        this.field_1.z().e(0.8);
        this.field_1.c(Class336.m().c(string));
        this.field_1.b(15.0);
    }

    public String a() {
        return this.field_0;
    }

    public Class1067 c() {
        return this.field_1;
    }

    public List<Class945> b() {
        return this.field_2;
    }

    public void a(Class945 class945) {
        this.field_2.add(class945);
    }
}

