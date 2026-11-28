/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class72;

class Class102
extends Thread {
    final Class72 field_0;

    Class102(Class72 class72) {
        this.field_0 = class72;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.field_0.field_1.b("Copy profile UUID");
    }
}

