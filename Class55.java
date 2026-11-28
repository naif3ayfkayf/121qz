/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1449;
import manthe.Class336;
import manthe.Class938;

class Class55
extends Thread {
    final Class1449 field_0;

    Class55(Class1449 class1449) {
        this.field_0 = class1449;
    }

    @Override
    public void run() {
        while (true) {
            if (Class938.field_6.x()) {
                Class1449.field_0 = null;
                return;
            }
            try {
                Thread.sleep(1L);
                if (Class1449.method_0(this.field_0) == null || Class336.k().e()) continue;
                Class1449.method_0(this.field_0).b();
                if (!Class1449.method_0(this.field_0).e()) continue;
                Class1449.method_1(this.field_0, null);
            }
            catch (Exception exception) {
            }
        }
    }
}

