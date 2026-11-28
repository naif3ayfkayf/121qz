/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class4;
import manthe.Class1025;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class1519;
import manthe.Class154;
import manthe.Class315;
import manthe.Class336;
import manthe.Class761;
import manthe.Class938;
import org.lwjgl.input.Keyboard;

public class Class755
extends Class761 {
    public Class755(int n) {
        this.a = n;
    }

    @Override
    public boolean fire() {
        try {
            if (Class938.field_6.m()) {
                Class336.a(new Class315(Class4.getGuiObject()));
                Class938.field_6.c(false);
            }
            for (Class1405 class66 : Class938.field_6.H().e()) {
                if (class66 instanceof Class1516) {
                    ((Class1516)class66).b(this);
                }
                if (!class66.N()) continue;
                class66.a(this);
            }
            if (Keyboard.isKeyDown(29) && Keyboard.isKeyDown(199) && this.a == 1) {
                if (Class336.x().d() && Class336.x().a().equals(Class4.getGuiObject()) && Class336.t().e()) {
                    Class336.a(new Class315(null));
                }
                try {
                    Thread.sleep(1000L);
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                }
                Class938.field_6.H().b(Class1519.class).d(true);
            }
            if (Keyboard.isKeyDown(157) && Keyboard.isKeyDown(199) && this.a == 1 && Class336.x().e()) {
                Class938.field_6.H().b(Class1516.class).z();
            }
            if (this.a == Class154.field_0 && !Class1516.field_2.ab()) {
                for (Class1025 class1025 : Class938.field_6.F().d()) {
                    class1025.W();
                }
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
        return this.d();
    }
}

