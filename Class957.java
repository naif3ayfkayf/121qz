/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1405;
import manthe.Class938;

public class Class957
implements Runnable {
    private final Class1405 field_0;
    private final long field_1;
    private final boolean field_2;
    private boolean field_3 = true;

    public Class957(Class1405 class1405, long l, boolean bl) {
        this.field_0 = class1405;
        this.field_1 = l;
        this.field_2 = bl;
    }

    @Override
    public void run() {
        do {
            try {
                Thread.sleep(this.field_1);
                if (!this.field_0.N()) continue;
                this.field_0.q();
            }
            catch (Exception exception) {
                // empty catch block
            }
        } while (!Class938.field_6.x() && this.field_2 && this.field_3);
    }

    public boolean a() {
        return this.field_3;
    }

    public void a(boolean bl) {
        this.field_3 = bl;
    }
}

