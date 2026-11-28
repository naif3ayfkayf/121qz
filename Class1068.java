/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1014;
import manthe.Class1067;
import manthe.Class1083;
import manthe.Class130;
import manthe.Class82;
import manthe.Class834;
import manthe.Class865;
import manthe.Class959;
import manthe.Class969;

public class Class1068
extends Class1067 {
    private final Class1083 field_0;
    private Class1014 field_1;

    public Class1068(String string) {
        super(string, true);
        this.a(new Class130(0.0, 0.0, 3, 1, new Class969(0, 0, 0, 0)));
        this.field_0 = new Class1083("ex", 0.2f, true);
        this.b(this.field_0);
        this.z().b(Class865.field_0);
        this.z().a(new Class82(this));
        this.a(new Class959(this));
        this.a(new Class834(this));
    }

    public Class1083 B() {
        return this.field_0;
    }

    public Class1014 x() {
        return this.field_1;
    }

    public void a(Class1014 class1014) {
        this.field_1 = class1014;
    }

    static Class1083 method_0(Class1068 class1068) {
        return class1068.field_0;
    }

    static Class1014 method_1(Class1068 class1068) {
        return class1068.field_1;
    }
}

