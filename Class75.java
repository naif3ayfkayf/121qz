/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1342;
import manthe.Class143;
import manthe.Class1516;
import manthe.Class905;
import org.lwjgl.input.Keyboard;

class Class75
implements Class143 {
    final Class1342 field_0;

    Class75(Class1342 class1342) {
        this.field_0 = class1342;
    }

    @Override
    public void a(char c2, int n) {
        String string;
        this.field_0.P().d();
        if (n == 1) {
            Class1516.field_38 = null;
            return;
        }
        if (n == 28) {
            this.field_0.Q();
            return;
        }
        if (c2 == '\u0016' && Keyboard.isKeyDown(29)) {
            this.field_0.c("E:\\MC Stuff\\SRC\\Java Project\\hash decrypt\\hash1337-dumper - Copy (2)\\Vape-v4.jar");
            this.field_0.field_4 = this.field_0.N().length();
            return;
        }
        if (c2 == '\u0003' && Keyboard.isKeyDown(29)) {
            Class905.a(this.field_0.N());
            return;
        }
        if (Keyboard.isKeyDown(203)) {
            --this.field_0.field_4;
            return;
        }
        if (Keyboard.isKeyDown(205)) {
            ++this.field_0.field_4;
            return;
        }
        if (n == 14) {
            if (this.field_0.N().length() > 0) {
                --this.field_0.field_4;
                if (this.field_0.field_4 < 0) {
                    return;
                }
                String string2 = this.field_0.N().substring(0, this.field_0.field_4) + this.field_0.N().substring(this.field_0.field_4 + 1);
                this.field_0.c(string2);
            }
            return;
        }
        if (this.field_0.e(0.9).b(this.field_0.N()) > this.field_0.l()) {
            return;
        }
        if (c2 != '\u0000' && ((string = this.field_0.N()).length() > 0 || this.field_0.field_4 == 0)) {
            String string3 = string.substring(0, this.field_0.field_4) + c2 + string.substring(this.field_0.field_4);
            this.field_0.c(string3);
            ++this.field_0.field_4;
        }
    }
}

