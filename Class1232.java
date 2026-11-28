/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1055;
import manthe.Class1072;
import manthe.Class1436;
import manthe.Class189;
import manthe.Class945;
import manthe.Class97;
import org.lwjgl.input.Keyboard;

class Class1232
implements Class189 {
    final Class1436 field_0;
    final Class1072 field_1;
    final Class1055 field_2;

    Class1232(Class1055 class1055, Class1436 class1436, Class1072 class1072) {
        this.field_2 = class1055;
        this.field_0 = class1436;
        this.field_1 = class1072;
    }

    public void a(Class945 class945) {
        if (this.field_0.n() < 0) {
            this.field_1.a("  Bound to: " + Class97.a(this.field_0.n()));
        } else {
            this.field_1.a("  Bound to: " + Keyboard.getKeyName((int)this.field_0.n()));
        }
    }
}

