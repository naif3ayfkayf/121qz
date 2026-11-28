/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1464;
import manthe.Class938;

class Class276
extends Thread {
    final Class1464 field_0;

    Class276(Class1464 class1464) {
        this.field_0 = class1464;
    }

    @Override
    public void run() {
        while (!Class938.field_6.x()) {
            try {
                Thread.sleep(5L);
                if (!this.field_0.N()) continue;
                this.field_0.W();
            }
            catch (Exception exception) {
            }
        }
        return;
    }
}

