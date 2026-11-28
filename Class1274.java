/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1199;
import manthe.Class1449;
import manthe.Class15;
import manthe.Class1511;
import manthe.Class181;
import manthe.Class182;
import manthe.Class336;
import manthe.Class389;
import manthe.Class394;
import manthe.Class507;
import manthe.Class938;
import org.lwjgl.input.Keyboard;

class Class1274
extends Thread {
    private boolean field_0;
    private boolean field_1;
    private boolean field_2;
    private boolean field_3;
    private Class1511 field_4;

    public Class1274(Class1511 class1511) {
        this.field_4 = class1511;
    }

    @Override
    public void run() {
        this.method_0();
    }

    private void method_0() {
        try {
            Class507 class507;
            Class394 class394 = Class336.s();
            if (this.field_4.field_2.u().booleanValue()) {
                Class389.a(class394.j().i(), false);
                Class389.a(class394.j().i());
                Class389.a(class394.A().i(), false);
                Class389.a(class394.A().i());
                Class389.a(class394.g().i(), false);
                Class389.a(class394.g().i());
                Class389.a(class394.n().i(), false);
                Class389.a(class394.n().i());
            }
            float[] fArray = this.field_4.a(Class1511.method_0(this.field_4));
            Class182 class182 = new Class182(fArray[0], fArray[1]);
            class182.b(this.field_4.field_1.a().intValue());
            Class1449.field_0.a(class182);
            int n = 0;
            while (!class182.e()) {
                Thread.sleep(10L);
                if (++n <= 100) continue;
                this.method_1();
                return;
            }
            for (int i = 0; i < 100; ++i) {
                Class507 class5072 = Class336.I();
                if (class5072.h().d() && class5072.h().a(Class15.field_137)) {
                    Class1449.field_0.a((Class181)null);
                    break;
                }
                Thread.sleep(1L);
            }
            if ((class507 = Class336.I()).h().d() && class507.h().a(Class15.field_137)) {
                Class1199.a();
                Thread.sleep(51L);
                Class1199.d();
                Thread.sleep(10L);
            }
            if (this.field_4.field_2.u().booleanValue() && this.field_4.field_3.u().booleanValue()) {
                Class389.a(class394.j().i(), Keyboard.isKeyDown((int)class394.j().i()));
                Class389.a(class394.j().i());
                Class389.a(class394.A().i(), Keyboard.isKeyDown((int)class394.A().i()));
                Class389.a(class394.A().i());
                Class389.a(class394.g().i(), Keyboard.isKeyDown((int)class394.g().i()));
                Class389.a(class394.g().i());
                Class389.a(class394.n().i(), Keyboard.isKeyDown((int)class394.n().i()));
                Class389.a(class394.n().i());
            }
            Class1511.method_1(this.field_4).d();
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
        this.method_1();
    }

    private void method_1() {
        Class1511.method_2(this.field_4, null);
        Class1511.method_3(false);
    }
}

