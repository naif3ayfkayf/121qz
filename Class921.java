/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1460;
import manthe.Class15;
import manthe.Class255;
import manthe.Class336;
import manthe.Class389;
import manthe.Class938;

class Class921
extends Thread {
    final Class1460 field_0;

    Class921(Class1460 class1460) {
        this.field_0 = class1460;
    }

    @Override
    public void run() {
        while (!Class938.field_6.x()) {
            try {
                boolean bl;
                Thread.sleep(5L);
                if (!this.field_0.N() || Class1460.method_7(this.field_0)) continue;
                boolean bl2 = bl = Class1460.method_8(this.field_0) && !Class1460.method_9(this.field_0);
                if (bl) {
                    boolean bl3;
                    Class389 class389 = Class336.s().m();
                    if (Class255.f() && !class389.h() && !Class1460.method_10(this.field_0)) {
                        Class389.a(class389.i(), true);
                        Class1460.method_11(this.field_0, true);
                    }
                    boolean bl4 = bl3 = Class1460.method_12(this.field_0).u() != false && Class336.x().a(Class15.field_29);
                    if (!bl3) {
                        continue;
                    }
                } else {
                    Class1460.method_11(this.field_0, false);
                }
                Class1460.method_13(this.field_0).e();
            }
            catch (Exception exception) {
            }
        }
        return;
    }
}

