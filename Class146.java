/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1072;
import manthe.Class1127;
import manthe.Class1247;
import manthe.Class44;
import manthe.Class938;

class Class146
implements Class1247 {
    final Class44 field_0;
    final Class1072 field_1;
    final Class1127 field_2;

    Class146(Class1127 class1127, Class44 class44, Class1072 class1072) {
        this.field_2 = class1127;
        this.field_0 = class44;
        this.field_1 = class1072;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (Class938.field_6.l().b() >= 10) {
            return;
        }
        if (!this.field_0.o()) {
            Class938.field_6.t().field_4.a().a(0, 0, 0);
            try {
                Thread.sleep(200L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
        if (!this.field_0.o()) {
            this.field_1.a("Must sync");
            return;
        }
        this.field_0.b(true);
        Class938.field_6.p();
        Class938.field_6.l().a(this.field_0);
        Class938.field_6.l().b(this.field_0);
    }
}

