/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1467;
import manthe.Class352;
import manthe.Class424;
import manthe.Class455;

public class Class1240 {
    private final List<Object> field_0;
    private final List<Class424> field_1;
    final Class1467 field_2;

    public Class1240(Class1467 class1467, Class352 class352) {
        this.field_2 = class1467;
        this.field_0 = new ArrayList<Object>();
        this.field_1 = new ArrayList<Class424>();
        this.method_0(class352, true);
    }

    public List<Class424> b() {
        return this.field_1;
    }

    public Object c() {
        return this.field_0.isEmpty() ? null : this.field_0.get(0);
    }

    public void e() {
        this.field_1.clear();
        if (this.field_0.isEmpty()) {
            return;
        }
        Iterator<Object> iterator = this.field_0.iterator();
        while (iterator.hasNext()) {
            Class455 class455;
            Object object = iterator.next();
            Class352 class352 = new Class352(object);
            Class424 class424 = class352.at();
            if (!class424.d() || !(class455 = class424.k()).d()) continue;
            boolean bl = true;
            for (Class424 class4242 : this.field_1) {
                if (!class4242.a(class424)) continue;
                bl = false;
                class4242.b(class4242.n() + class424.n());
                break;
            }
            if (!bl) continue;
            Class424 class4243 = Class424.a(class455);
            class4243.a(class424.i());
            class4243.a(class424.m());
            class4243.b(class424.n());
            this.field_1.add(class4243);
        }
        return;
    }

    public void a(List list) {
        int n = this.field_0.size();
        Iterator<Object> iterator = this.field_0.iterator();
        while (true) {
            Class352 class352;
            Class352 class3522;
            if (!iterator.hasNext()) {
                this.e();
                return;
            }
            Object object = iterator.next();
            if (!list.contains(object)) {
                iterator.remove();
                --n;
                continue;
            }
            if (n <= 1 || !((double)(class3522 = new Class352(object)).a(class352 = new Class352(this.c())) > 3.0)) continue;
            iterator.remove();
        }
    }

    public void a() {
        this.field_1.clear();
        this.field_0.clear();
    }

    public boolean d() {
        return this.field_0.isEmpty();
    }

    public void b(Object object) {
        this.field_0.remove(object);
    }

    public void b(Class352 class352) {
        this.field_0.add(class352.a());
    }

    public boolean a(Class352 class352) {
        return this.field_0.contains(class352.a());
    }

    public boolean a(Object object) {
        return this.field_0.contains(object);
    }

    private void method_0(Class352 class352, boolean bl) {
        this.field_0.add(class352.a());
        if (bl) {
            this.e();
        }
    }

    static List method_1(Class1240 class1240) {
        return class1240.field_1;
    }

    static List method_2(Class1240 class1240) {
        return class1240.field_0;
    }
}

