/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.D7;
import manthe.DB;
import manthe.DY;
import manthe.aj_2;
import manthe.p1;
import manthe.pd;
import manthe.qp;
import manthe.rf_0;

public class rT
extends rf_0 {
    public rT(DY dY) {
        super(true);
        DB[] dBArray;
        aj_2 aj_22 = dY.r();
        this.j(false);
        this.b(qp.c);
        this.a(new D7(0.0, 1.0, 5000, 1, new pd(0, 0, 0, 0)));
        this.c(120.0);
        this.a(true);
        DB[] dBArray2 = dBArray = new DB[]{aj_22.e(), aj_22.i(), aj_22.b(), aj_22.h(), aj_22.g(), aj_22.d(), aj_22.a()};
        int n = dBArray2.length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                this.a(this.m(), null);
                return;
            }
            DB dB = dBArray2[n6];
            this.b((p1)dB.c());
            ++n6;
        }
    }
}

