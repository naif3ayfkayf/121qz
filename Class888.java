/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1105;
import manthe.Class189;
import manthe.Class945;

class Class888
implements Class189<Class1105> {
    final Class1105 field_0;

    Class888(Class1105 class1105) {
        this.field_0 = class1105;
    }

    @Override
    public void a(Class1105 class1105) {
        if (this.field_0.ab().v().size() > 0) {
            class1105.V().a(true);
            class1105.W().s().u().b();
            double d3 = 0.0;
            for (Class945 class945 : Class1105.method_4(this.field_0).v()) {
                if (!class945.e()) continue;
                d3 += class945.b() + 2.0;
            }
            Class1105.method_4(this.field_0).b(132.0);
        } else {
            class1105.V().a(false);
        }
        Class1105.method_5(this.field_0);
    }

    @Override
    public void a(Class945 class945) {
        this.a((Class1105)class945);
    }
}

