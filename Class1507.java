/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class1501;
import manthe.Class336;
import manthe.Class363;
import manthe.Class389;
import manthe.Class390;
import manthe.Class769;
import manthe.Class938;
import manthe.Class971;
import org.lwjgl.input.Keyboard;

public class Class1507
extends Class1405 {
    private final Class137 field_0 = Class137.a((Object)this, "Distance", "#.#", "", 0.1, 3.3, 6.0, 1.0);
    private final Class137 field_1 = Class137.a(this, "Speed", "#.#", "", 0.1, 0.5, 1.0);
    private final Class137 field_2 = Class137.a(this, "Target minimum angle", "#", "", 1.0, 120.0, 360.0);
    private final Class137 field_3 = Class137.a(this, "Your minimum angle", "#", "", 1.0, 90.0, 360.0);
    private Class1501 field_4;
    private boolean field_5;

    public Class1507() {
        super("Strafe", -256, Class106.field_4);
        this.a(this.field_0, this.field_1, this.field_2, this.field_3);
        this.a(10L, true);
    }

    @Override
    public void k() {
        this.field_4 = Class938.field_6.H().b(Class1501.class);
    }

    @Override
    public void b(Class769 class769) {
        Class363 class363 = Class336.k();
        if (this.field_5) {
            class363.l(false);
            this.field_5 = false;
        }
    }

    @Override
    public void q() {
        double d3;
        if (Class336.x().d()) {
            return;
        }
        Class363 class363 = Class336.k();
        int n = Class336.s().A().i();
        boolean bl = Keyboard.isKeyDown((int)n);
        Class389.a(n, bl);
        double d4 = this.field_0.a();
        double d5 = this.field_1.a() / 5.0;
        d5 *= 0.1;
        boolean bl2 = this.field_4.N() && this.field_4.S() != null;
        Class390 class390 = new Class390(this.field_4.S());
        if (class390.e()) {
            return;
        }
        boolean bl3 = Class971.a(class363, class390, this.field_2.a() / 2.0);
        boolean bl4 = Class971.a(class390, class363, this.field_3.a() / 2.0);
        if (bl2 && bl3 && bl4 && (d3 = (double)class363.a(class390)) < d4 && !class363.H() && !class363.E() && !class363.aQ() && class363.v() && !class363.aT()) {
            double d6 = class390.z();
            double d7 = class390.g();
            if (class363.z() - d6 > 0.5) {
                class363.k(class363.k() + d5);
            }
            if (class363.z() - d6 < 0.5) {
                class363.k(class363.k() - d5);
            }
            if (class363.g() - d7 > 0.5) {
                class363.d(class363.u() + d5);
            }
            if (class363.g() - d7 < 0.5) {
                class363.d(class363.u() - d5);
            }
            this.field_5 = true;
        }
    }
}

