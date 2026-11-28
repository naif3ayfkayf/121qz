/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1072;
import manthe.Class1134;

class Class11
extends Thread {
    final Class1072 field_0;
    final String field_1;
    final long field_2;
    final String field_3;
    final Class1134 field_4;

    Class11(Class1134 class1134, Class1072 class1072, String string, long l, String string2) {
        this.field_4 = class1134;
        this.field_0 = class1072;
        this.field_1 = string;
        this.field_2 = l;
        this.field_3 = string2;
    }

    @Override
    public void run() {
        this.field_0.a(this.field_1);
        try {
            Thread.sleep(this.field_2);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.field_0.a(this.field_3);
    }
}

