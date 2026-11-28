/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1037;
import manthe.Class121;
import manthe.Class21;
import manthe.Class255;
import manthe.Class336;
import manthe.Class523;
import manthe.Class70;
import manthe.Class895;
import manthe.Class938;
import manthe.Class958;
import manthe.Class989;

class Class975
extends Thread {
    final Class1037 field_0;

    Class975(Class1037 class1037) {
        this.field_0 = class1037;
    }

    @Override
    public void run() {
        String string = Class1037.method_3(this.field_0).z().E();
        Class1037.method_5(true);
        Class21 class21 = Class938.field_6.e();
        try {
            Class1037.method_3(this.field_0).z().a("Authenticating...");
            Class989 class989 = new Class989(Class1037.method_6(this.field_0).c(), Class1037.method_6(this.field_0).b());
            Class70 class70 = new Class70();
            boolean bl = Class1037.method_6(this.field_0).c().toLowerCase().endsWith("@alt.com");
            Class938.a("" + bl);
            class21.a(bl ? Class958.field_1 : Class958.field_0);
            Class121 class121 = class70.a("authenticate", class989, Class121.class);
            if (class121 == null) {
                Class1037.method_3(this.field_0).z().a(Class255.field_3 + "cServer error");
            } else if (class121.h() != null) {
                String[] stringArray;
                String string2 = class121.h();
                if (string2.contains(".") && (stringArray = string2.split("\\.")).length >= 2) {
                    string2 = stringArray[1];
                }
                Class1037.method_3(this.field_0).z().a(Class255.field_3 + "c" + string2);
            } else {
                Class523 class523 = Class523.a(class121.b().a(), class121.b().b(), class121.d(), class121.b().c() ? "legacy" : "mojang");
                Class336.a(class523);
                Class1037.method_3(this.field_0).z().a(Class255.field_3 + "aLogged in to " + class523.f());
                Class895.field_14.ao().a(true);
                Class895.field_14.u().b();
            }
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

