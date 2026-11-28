/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Collections;
import manthe.Class1215;
import manthe.Class936;

class Class1226
extends Thread {
    final Class936 field_0;

    private Class1226(Class936 class936) {
        this.field_0 = class936;
    }

    @Override
    public void run() {
        Class936.method_0(this.field_0).a(Collections.emptyList());
        this.field_0.a("Unbound");
        Class936.method_1(this.field_0).interrupt();
        if (Class936.method_2(this.field_0) != null) {
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                return;
            }
        }
        this.field_0.b();
    }

    Class1226(Class936 class936, Class1215 class1215) {
        this(class936);
    }
}

