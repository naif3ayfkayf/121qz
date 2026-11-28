/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1134;
import manthe.Class1247;
import manthe.Class44;
import manthe.Class936;
import manthe.Class938;
import org.lwjgl.input.Keyboard;

class Class952
implements Class1247 {
    final Class936 field_0;
    final Class44 field_1;
    final Class1134 field_2;

    Class952(Class1134 class1134, Class936 class936, Class44 class44) {
        this.field_2 = class1134;
        this.field_0 = class936;
        this.field_1 = class44;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 == 1) {
            if (!this.field_0.c()) {
                Class938.a("loaded modules");
                this.field_1.x();
                Class1134.method_2(this.field_2, Class1134.method_1(this.field_2).z(), "Loaded enabled", this.field_1.r(), 1000L);
            }
        } else if (n10 == 0) {
            if (Keyboard.isKeyDown(42)) {
                this.field_0.run();
            } else {
                Class938.a("Changed profile");
                Class938.field_6.l().d(this.field_1);
            }
        }
    }
}

