/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class43;

class Class100
extends Thread {
    final Class43 field_0;

    Class100(Class43 class43) {
        this.field_0 = class43;
    }

    @Override
    public void run() {
        this.field_0.field_1.z().a("Loaded");
        try {
            Thread.sleep(1000L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.field_0.field_1.z().a("Load states");
    }
}

