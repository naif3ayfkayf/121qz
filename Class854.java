/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import manthe.Class282;
import manthe.Class336;
import manthe.Class859;

public class Class854
extends Class859 {
    public Class854(String string, int n) {
        super(null, n);
        Class1.mfv2(this.b(), n, string);
    }

    @Override
    public void a(String string, double d3, double d4, int n, boolean bl) {
        Class282 class282 = Class336.p();
        int n6 = class282.f();
        Class1.dsv2(this.b(), string, d3 *= (double)n6, d4 *= (double)n6, n, 1.0f);
    }

    @Override
    public double a(String string) {
        return this.a(string, true);
    }

    @Override
    public double a(String string, boolean bl) {
        Class282 class282 = Class336.p();
        int n = class282.f();
        return Class1.gshv2(this.b(), string) / (double)n;
    }

    @Override
    public double b(String string, boolean bl) {
        Class282 class282 = Class336.p();
        int n = class282.f();
        return Class1.gswv2(this.b(), string) / (double)n;
    }

    @Override
    public double b(String string) {
        return this.b(string, true);
    }
}

