/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class890;
import manthe.Class895;

class Class89
extends Thread {
    final String field_0;
    final Class890 field_1;

    Class89(Class890 class890, String string) {
        this.field_1 = class890;
        this.field_0 = string;
    }

    @Override
    public void run() {
        this.field_1.field_0.field_4.z().a("Undone!");
        try {
            Thread.sleep(1000L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.field_1.field_0.field_4.z().a(this.field_0);
        this.field_1.field_0.field_4.a(false);
        Class895.field_14.u().b();
        this.field_1.field_0.field_4.b(false);
    }
}

