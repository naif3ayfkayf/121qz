/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class106;
import manthe.Class1405;
import manthe.Class1521;
import manthe.Class336;
import manthe.Class363;
import manthe.Class464;
import manthe.Class753;
import manthe.Class861;
import manthe.Class938;

public class Class1518
extends Class1405 {
    public Class1518() {
        super("Step", new Color(42, 175, 224).getRGB(), Class106.field_4);
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void a(Class753 class753) {
        Class363 class363 = Class336.k();
        if (class753.c() && !class363.bg().f() && class363.J()) {
            class753.setStepHeight(1.0);
        } else if (!class753.c() && class753.getRealHeight() > 0.5 && class753.getStepHeight() > 0.0 && !class363.bg().f() && class363.J()) {
            Class938.field_6.H().b(Class1521.class).e(-4);
            if (class753.getRealHeight() >= 0.87) {
                double d3 = class753.getRealHeight();
                double d4 = d3 * 0.42;
                double d5 = d3 * 0.75;
                class363.bp().a(Class464.a(class363.z(), class363.l() + d4, class363.g(), class363.v()));
                class363.bp().a(Class464.a(class363.z(), class363.l() + d5, class363.g(), class363.v()));
            }
            Class336.O().a(0.45f);
            Class861 class861 = new Class861(this);
            class861.start();
        }
    }
}

