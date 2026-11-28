/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import manthe.Class119;
import manthe.Class336;
import manthe.Class363;
import manthe.Class434;

class Class1201 {
    private final int field_0;
    private final int field_1;
    private final List<Integer> field_2 = new ArrayList<Integer>();

    public Class1201(int n, int n6) {
        this.field_0 = n;
        this.field_1 = n6;
    }

    public void a(int n) {
        this.field_2.add(n);
    }

    public int b() {
        return this.field_1;
    }

    public List<Integer> a() {
        return this.field_2;
    }

    public void c() {
        Class363 class363 = Class336.k();
        List<Class434> list = class363.aY().f();
        Class119 class119 = new Class119(this, list);
        this.field_2.sort(class119);
    }

    static int method_0(Class1201 class1201) {
        return class1201.field_1;
    }
}

