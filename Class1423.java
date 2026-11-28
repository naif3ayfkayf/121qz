/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class28;
import manthe.Class938;

public class Class1423
implements Runnable {
    private final Class28 field_0 = new Class28();
    private boolean field_1;
    private boolean field_2;

    @Override
    public void run() {
        while (true) {
            if (this.field_0.a(3000L)) {
                this.field_2 = true;
                Class938.field_6.K();
                return;
            }
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (!this.field_1) continue;
            this.field_0.d();
            this.field_1 = false;
        }
    }

    public void a(boolean bl) {
        this.field_1 = bl;
    }

    public boolean a() {
        return this.field_2;
    }
}

