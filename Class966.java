/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class255;
import manthe.Class336;
import manthe.Class363;
import manthe.Class464;

public class Class966 {
    private void method_0() {
        Class363 class363 = Class336.k();
        if (!class363.v() || !class363.J()) {
            return;
        }
        for (int i = 0; i < 60; ++i) {
            double d3 = 0.13029834580989086 + 7.045809890852092E-4 * Math.random();
            Class464 class464 = Class255.field_1 ? Class464.a(class363.z(), class363.l() + d3, class363.g(), false) : Class464.a(class363.z(), class363.s().l() + d3, class363.l() + d3, class363.g(), false);
            double d4 = 0.07029834580989085 + 7.045809890852092E-4 * Math.random();
            Class464 class4642 = Class255.field_1 ? Class464.a(class363.z(), class363.l() + d3, class363.g(), false) : Class464.a(class363.z(), class363.s().l() + d4, class363.l() + d4, class363.g(), false);
            class363.bp().a(class464);
            class363.bp().a(class4642);
        }
        class363.bp().a(Class255.field_1 ? Class464.a(class363.z(), class363.l(), class363.g(), true) : Class464.a(class363.z(), class363.s().l(), class363.l(), class363.g(), true));
    }
}

