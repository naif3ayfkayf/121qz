/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1008;
import manthe.Class1032;
import manthe.Class115;
import manthe.Class153;
import manthe.Class874;
import manthe.Class895;
import manthe.Class938;

class Class981
extends Thread {
    final String field_0;
    final Class874 field_1;

    Class981(Class874 class874, String string) {
        this.field_1 = class874;
        this.field_0 = string;
    }

    @Override
    public void run() {
        block21: {
            try {
                Class153 class153 = Class938.field_6.w();
                Class1008 class1008 = class153.a();
                if (class1008 == null || !class1008.a()) {
                    String string = this.field_1.field_0.field_2.z().E();
                    if (string == null || string.equals("") || !Class1032.method_2(this.field_1.field_0).matcher(string).matches()) {
                        Class1032.method_1(this.field_1.field_0).z().a("Invalid Key!");
                        try {
                            Thread.sleep(3000L);
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        Class1032.method_1(this.field_1.field_0).z().a(this.field_0);
                        Class1032.method_1(this.field_1.field_0).b(false);
                        return;
                    }
                    Class1008 class10082 = class153.a(string);
                    if (class10082 == null) {
                        Class1032.method_1(this.field_1.field_0).z().a("Invalid Key!");
                        try {
                            Thread.sleep(3000L);
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        Class1032.method_1(this.field_1.field_0).z().a(this.field_0);
                        Class1032.method_1(this.field_1.field_0).b(false);
                        return;
                    }
                    if (class10082.a()) {
                        Class1032.method_1(this.field_1.field_0).z().a("Generate Alt");
                        this.field_1.field_0.field_2.b(true);
                        if (Class938.field_6.D().field_0.u().booleanValue()) {
                            Class938.field_6.D().field_1.b(string);
                        }
                        break block21;
                    }
                    Class1032.method_1(this.field_1.field_0).z().a("No Active License!");
                    try {
                        Thread.sleep(3000L);
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    Class1032.method_1(this.field_1.field_0).z().a(this.field_0);
                    Class1032.method_1(this.field_1.field_0).b(false);
                    return;
                }
                Class1032.method_1(this.field_1.field_0).z().a("Generating alt...");
                Class115 class115 = class153.b();
                if (class115 == null) {
                    Class1032.method_1(this.field_1.field_0).z().a("Could not generate alt!");
                    try {
                        Thread.sleep(3000L);
                    }
                    catch (Exception exception) {}
                } else {
                    Class895.field_14.a(class115);
                    Class1032.method_1(this.field_1.field_0).z().a("Generated Alt " + class115.c());
                    try {
                        Thread.sleep(1500L);
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                Class1032.method_1(this.field_1.field_0).z().a("Generate Alt");
            }
            catch (Exception exception) {
                exception.printStackTrace();
                Class1032.method_1(this.field_1.field_0).z().a("An Exception Occurred!");
                try {
                    Thread.sleep(3000L);
                }
                catch (Exception exception2) {
                    // empty catch block
                }
                Class1032.method_1(this.field_1.field_0).z().a(this.field_0);
            }
        }
        Class1032.method_1(this.field_1.field_0).b(false);
    }
}

