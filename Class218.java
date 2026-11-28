/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1094;
import manthe.Class1247;
import manthe.Class1405;
import org.lwjgl.input.Keyboard;

class Class218
implements Class1247 {
    final Class1405 field_0;
    final Class1247 field_1;
    final Class1094 field_2;

    Class218(Class1094 class1094, Class1405 class1405, Class1247 class1247) {
        this.field_2 = class1094;
        this.field_0 = class1405;
        this.field_1 = class1247;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (this.field_0.p() && n10 == 0) {
            if (this.field_0.c().isEmpty()) {
                Class1094.method_2(this.field_2, "Must be bound", 1500L);
            } else {
                Class1094.method_2(this.field_2, "Must use bind", 1500L);
            }
        }
        if (Keyboard.isKeyDown(42)) {
            Class1094.method_3(this.field_2).run();
        } else if (this.field_2.Y().G()) {
            this.field_1.a(n, n6, n10);
        }
    }
}

