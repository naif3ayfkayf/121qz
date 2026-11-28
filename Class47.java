/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class336;
import manthe.Class363;
import manthe.Class920;

public class Class47 {
    public static float a(Class920 class920, double d3) {
        Class363 class363 = Class336.k();
        double d4 = 0.05f;
        double d5 = class920.a() - class363.z();
        double d6 = class920.d() - class363.g();
        double d7 = Math.sqrt(d5 * d5 + d6 * d6);
        double d8 = class920.b() - (class363.l() + (double)class363.am());
        double d10 = 2.0 * d8 * (d3 * d3);
        double d11 = d4 * (d7 * d7);
        double d12 = Math.sqrt(d3 * d3 * d3 * d3 - d4 * (d11 + d10));
        double d13 = d3 * d3 + d12;
        double d14 = d3 * d3 - d12;
        double d15 = Math.atan2(d13, d4 * d7);
        double d16 = Math.atan2(d14, d4 * d7);
        return (float)(-Math.toDegrees(Math.min(d15, d16)));
    }
}

