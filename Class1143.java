/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class15;
import manthe.Class192;
import manthe.Class749;
import org.lwjgl.input.Keyboard;

public class Class1143
extends Class1129 {
    public Class1143() {
        super(Class15.field_165, Class192.c() == 13 ? 3 : 0);
    }

    @Override
    public void a(Object object) {
        if (Keyboard.isRepeatEvent()) {
            return;
        }
        Class749 class749 = new Class749(Keyboard.getEventKey(), Keyboard.getEventKeyState());
        class749.fire();
    }
}

