/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class933;

class Class1141
extends Thread {
    final Class933 field_0;

    Class1141(Class933 class933) {
        this.field_0 = class933;
    }

    @Override
    public void run() {
        this.field_0.field_1.z().a("Saved");
        try {
            Thread.sleep(1000L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.field_0.field_1.z().a("Save states");
    }
}

