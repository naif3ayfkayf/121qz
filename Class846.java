/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1094;

class Class846
extends Thread {
    final String field_0;
    final long field_1;
    final Class1094 field_2;

    Class846(Class1094 class1094, String string, long l) {
        this.field_2 = class1094;
        this.field_0 = string;
        this.field_1 = l;
    }

    @Override
    public void run() {
        this.field_2.W().z().a(this.field_0);
        try {
            Thread.sleep(this.field_1);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.field_2.W().z().a(Class1094.method_9(this.field_2).H());
    }
}

