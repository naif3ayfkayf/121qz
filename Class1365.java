/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1131;
import manthe.Class134;
import manthe.Class1354;
import manthe.Class1376;
import manthe.Class1516;
import manthe.Class272;
import manthe.Class859;
import manthe.Class970;

public class Class1365
extends Class1354 {
    private Class1376 field_0;
    private Class134 field_1;

    public Class1365(Class1376 class1376, Class134 class134) {
        this.field_0 = class1376;
        this.field_1 = class134;
        this.I.a(false);
    }

    @Override
    public void a() {
        Class859 class859 = this.e(0.75);
        String string = this.S() ? this.N() : this.U();
        class859.a(string, this.d() + (this.l() - class859.b(string)), this.c(), Class1365.b.field_19);
        if (this.J()) {
            this.J = string.length();
            this.a(class859, this.d() + this.l(), this.c());
        }
        Class970.c(this.d(), this.c() + class859.a(string) + 2.0, this.e(), 1.0, this.T());
    }

    @Override
    public void Q() {
        try {
            double d3 = Double.parseDouble(this.N());
            switch (Class272.field_0[this.field_1.ordinal()]) {
                case 1: {
                    if (d3 > ((Class1131)this.field_0.K().c()).z()) {
                        ((Class1131)this.field_0.K().c()).g(((Class1131)this.field_0.K().c()).z());
                        ((Class1131)this.field_0.K().c()).i(d3);
                        break;
                    }
                    ((Class1131)this.field_0.K().c()).g(d3);
                    break;
                }
                case 2: {
                    if (d3 < ((Class1131)this.field_0.K().c()).F()) {
                        ((Class1131)this.field_0.K().c()).i(((Class1131)this.field_0.K().c()).F());
                        ((Class1131)this.field_0.K().c()).g(d3);
                        break;
                    }
                    ((Class1131)this.field_0.K().c()).i(d3);
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        Class1516.field_38 = null;
    }

    @Override
    public void R() {
        this.c(this.U());
    }

    public String U() {
        switch (Class272.field_0[this.field_1.ordinal()]) {
            case 1: {
                return this.field_0.K().r();
            }
            case 2: {
                return this.field_0.K().u();
            }
        }
        return null;
    }
}

