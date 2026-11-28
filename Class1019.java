/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1037;
import manthe.Class255;
import manthe.Class336;
import manthe.Class523;

class Class1019
extends Thread {
    final Class1037 field_0;

    Class1019(Class1037 class1037) {
        this.field_0 = class1037;
    }

    @Override
    public void run() {
        String string = Class1037.method_3(this.field_0).z().E();
        Class1037.method_5(true);
        try {
            Class1037.method_3(this.field_0).z().a("Authenticating...");
            Class523 class523 = Class523.a(Class1037.method_6(this.field_0).c(), "", "", "mojang");
            Class336.a(class523);
            Class1037.method_3(this.field_0).z().a(Class255.field_3 + "aLogged in to " + class523.f() + " (Offline)");
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            Thread.sleep(2000L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        Class1037.method_5(false);
        Class1037.method_3(this.field_0).z().a(string);
    }
}

