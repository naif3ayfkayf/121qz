/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.awt.Color;
import manthe.Class1094;
import manthe.Class1405;
import manthe.Class1418;
import manthe.Class1516;
import manthe.Class189;
import manthe.Class865;
import manthe.Class945;
import org.lwjgl.input.Keyboard;

class Class110
implements Class189 {
    final Class1405 field_0;
    final Class1516 field_1;
    final Class1094 field_2;

    Class110(Class1094 class1094, Class1405 class1405, Class1516 class1516) {
        this.field_2 = class1094;
        this.field_0 = class1405;
        this.field_1 = class1516;
    }

    public void a(Class945 class945) {
        if (!Class1094.method_3(this.field_2).c()) {
            if (Keyboard.isKeyDown(15)) {
                if (!Class1094.method_4(this.field_2)) {
                    if (this.field_0.f()) {
                        this.field_2.W().z().a(this.field_0.g());
                        this.field_2.W().z().b(Class865.field_0);
                    }
                    Class1094.method_5(this.field_2, true);
                }
            } else {
                if (Class1094.method_6(this.field_2)) {
                    if (this.field_1.Z()) {
                        this.field_2.W().z().b(Class865.field_0);
                    } else {
                        this.field_2.W().z().b(Class865.field_1);
                    }
                }
                if (Class1094.method_4(this.field_2)) {
                    this.field_2.W().z().a(this.field_0.H());
                    Class1094.method_5(this.field_2, false);
                    this.field_2.W().z().b(Class865.field_1);
                }
            }
        }
        if (this.field_2.G()) {
            this.field_2.W().z().b(Class1418.a(this.field_2.W().f(), 45, 240));
        } else if (this.field_0.n() && !Class1.ib() || this.field_0.p() && this.field_0.c().isEmpty()) {
            this.field_2.W().z().b(Color.GRAY);
        } else {
            this.field_2.W().z().b(Color.WHITE);
        }
        if (Class1094.method_7(this.field_2)) {
            if (!this.field_1.Z()) {
                this.field_2.a(Class1094.method_8(this.field_2).G());
            } else {
                this.field_2.a(true);
            }
        }
    }
}

