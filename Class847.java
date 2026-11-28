/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import manthe.Class106;
import manthe.Class1146;
import manthe.Class281;
import manthe.Class521;
import manthe.Class895;
import manthe.Class938;
import manthe.Class967;

class Class847
extends Thread {
    final boolean field_0;
    final Class938 field_1;

    Class847(Class938 class938, boolean bl) {
        this.field_1 = class938;
        this.field_0 = bl;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000L);
            if (Class938.field_4) {
                this.field_1.k();
            }
            Class106.a();
            Class967.field_0.clear();
            Class967.field_0 = null;
            Class1146.field_0.clear();
            Class938.method_1(this.field_1).b();
            if (!Class938.method_2(this.field_1)) {
                this.field_1.field_14.g();
                this.field_1.field_14.d();
                this.field_1.field_14.b();
                this.field_1.field_14.b(Class521.class.getClassLoader());
                this.field_1.field_14.f();
                this.field_1.field_14.a(Class521.class.getClassLoader());
                this.field_1.field_14.c();
                this.field_1.field_14.e();
            } else {
                Class938.method_3(this.field_1).b();
            }
            Thread.sleep(1000L);
            Class938.method_4(this.field_1).c();
            Class895.b();
            Class281.field_0 = null;
            Class938.field_6 = null;
            Class1.exit(this.field_0);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

