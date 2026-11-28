/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1337;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class917;
import manthe.Class938;
import manthe.Class968;

class Class904
implements Class968 {
    final Class1405 field_0;
    final Class1337 field_1;

    Class904(Class1337 class1337, Class1405 class1405) {
        this.field_1 = class1337;
        this.field_0 = class1405;
    }

    @Override
    public void b() {
        if (Class1516.field_40) {
            if (!Class1337.method_9(this.field_1) && Class1337.method_10(this.field_1).a(Class917.b())) {
                this.field_0.l().Y().g(!this.field_0.l().Y().G());
                if (this.field_0.N() && !this.field_0.x()) {
                    this.field_0.d(false);
                }
                if (Class1337.method_8(this.field_1)) {
                    Class1337.method_7(this.field_1, false);
                }
                Class1516.an();
            }
            return;
        }
        if (this.field_0.p()) {
            if (!this.field_0.f()) {
                this.field_1.b("must be bound");
                Class1337.method_11(this.field_1).f(true);
                return;
            }
            this.field_1.b("use via bind");
            Class1337.method_11(this.field_1).f(true);
            return;
        }
        if (this.field_0.n() && !Class938.field_4) {
            Class1337.method_12(this.field_1).a(true);
            this.field_1.b("                                                          ");
            this.field_1.b(1);
            return;
        }
        this.field_0.a(!this.field_0.N(), true);
    }

    @Override
    public void a() {
        Class1337.method_13(this.field_1).J();
    }
}

