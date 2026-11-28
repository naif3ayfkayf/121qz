/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1518;
import manthe.Class336;

class Class861
extends Thread {
    final Class1518 field_0;

    Class861(Class1518 class1518) {
        this.field_0 = class1518;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        Class336.O().a(1.0f);
    }
}

