/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1501;
import manthe.Class938;

class Class973
extends Thread {
    final Class1501 field_0;

    Class973(Class1501 class1501) {
        this.field_0 = class1501;
    }

    @Override
    public void run() {
        while (!Class938.field_6.x()) {
            try {
                Thread.sleep(1L);
                if (!this.field_0.N()) continue;
                Class1501.method_10(this.field_0);
            }
            catch (Exception exception) {
            }
        }
        return;
    }
}

