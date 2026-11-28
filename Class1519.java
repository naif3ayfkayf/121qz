/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class4;
import manthe.Class106;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class281;
import manthe.Class336;
import manthe.Class755;
import manthe.Class910;
import manthe.Class938;

public class Class1519
extends Class1405 {
    private static Class281[] field_0;

    public Class1519() {
        super("SelfDestruct", 1, Class106.field_0, "You can press LEFT CONTROL + HOME on your keyboard to self destruct at any time, including while in a portal, GUI, or menu");
    }

    @Override
    public void a(Class755 class755) {
    }

    @Override
    public void s() {
        Class938.field_6.field_15 = true;
        if (!Class336.k().e()) {
            Class336.a(null);
            Class336.z();
            Class4.onGuiClosed(Class4.getGuiObject());
            Class910.c().a();
        }
        for (Class1405 class1405 : Class938.field_6.H().e()) {
            if (!class1405.N() || class1405.getClass().equals(Class1516.class)) continue;
            class1405.d(false);
        }
        try {
            Thread.sleep(500L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        Class938.field_6.b(false);
    }

    public static void a(Class281[] class281Array) {
        field_0 = class281Array;
    }

    public static Class281[] S() {
        return field_0;
    }

    static {
        if (Class1519.S() == null) {
            Class1519.a(new Class281[5]);
        }
    }
}

