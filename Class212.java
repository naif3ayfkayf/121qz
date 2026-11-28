/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1460;
import manthe.Class938;

class Class212
extends Thread {
    final Class1460 field_0;

    Class212(Class1460 class1460) {
        this.field_0 = class1460;
    }

    @Override
    public void run() {
        while (!Class938.field_6.x()) {
            try {
                Thread.sleep(5L);
                if (!this.field_0.N() || !Class1460.method_14(this.field_0).u().booleanValue()) continue;
                Class1460.method_15(this.field_0).e();
            }
            catch (Exception exception) {
            }
        }
        return;
    }
}

