/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class336;
import manthe.Class351;
import manthe.Class400;
import manthe.Class525;

public class Class910 {
    private final static Class910 field_0 = new Class910();
    private boolean field_1;
    public Class400 field_2;
    public boolean field_3;
    private final static int field_4 = 18;

    public void f() {
        if (this.field_1) {
            return;
        }
        if (Class336.s().w() > 0 || !Class336.s().z()) {
            return;
        }
        this.field_3 = Class336.s().f();
        if (this.field_3) {
            Class336.s().d(false);
            Class336.w().a(Class336.F(), Class336.H());
            if (!Class336.M().e()) {
                Class336.M().a(Class336.F(), Class336.H());
            }
            Class336.G().f();
        }
        this.method_0();
        this.field_1 = true;
    }

    private void method_0() {
        this.field_2 = Class400.a(Class336.l(), Class336.M().i(), Class336.w(), new Class525(Class351.j()[18]));
        Class336.M().a(this.field_2);
        this.field_2.a(Class336.F(), Class336.H());
        Class336.M().c(true);
    }

    public void a() {
        if (!this.field_1) {
            return;
        }
        if (Class336.s().w() > 0 || !Class336.s().z()) {
            return;
        }
        if (this.field_3) {
            Class336.w().a(Class336.F(), Class336.H());
            if (!Class336.M().e()) {
                Class336.M().a(Class336.F(), Class336.H());
            }
            Class336.G().f();
            Class336.s().d(true);
        }
        Class336.M().c(false);
        Class336.M().a(new Class400(null));
        this.field_2 = null;
        this.field_1 = false;
    }

    public void b() {
        this.a();
    }

    public void d() {
    }

    public static Class910 c() {
        return field_0;
    }
}

