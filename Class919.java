/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class336;
import manthe.Class363;

public class Class919 {
    public static void b(float f10, float f11) {
        Class363 class363 = Class336.k();
        float f12 = class363.K();
        float f13 = class363.U();
        class363.i((float)((double)class363.U() + (double)f10 * 0.15));
        class363.d((float)((double)class363.K() - (double)f11 * 0.15));
        if (class363.K() < -90.0f) {
            class363.d(-90.0f);
        }
        if (class363.K() > 90.0f) {
            class363.d(90.0f);
        }
        class363.e(class363.aa() + class363.K() - f12);
        class363.f(class363.ag() + class363.U() - f13);
    }

    public static void a(float f10, float f11) {
        Class363 class363 = Class336.k();
        float f12 = class363.K();
        float f13 = class363.U();
        class363.i(f10);
        class363.d(f11);
        if (class363.K() < -90.0f) {
            class363.d(-90.0f);
        }
        if (class363.K() > 90.0f) {
            class363.d(90.0f);
        }
        class363.e(class363.aa() + class363.K() - f12);
        class363.f(class363.ag() + class363.U() - f13);
    }

    public static void c(float f10, float f11) {
        Class363 class363 = Class336.k();
        float f12 = class363.K();
        float f13 = class363.U();
        class363.i((float)((double)class363.U() + (double)f10 * 0.15));
        class363.d((float)((double)class363.K() - (double)f11 * 0.15));
        if (class363.K() < -90.0f) {
            class363.d(-90.0f);
        }
        if (class363.K() > 90.0f) {
            class363.d(90.0f);
        }
        class363.e(class363.aa() + class363.K() - f12);
        class363.f(class363.ag() + class363.U() - f13);
    }
}

