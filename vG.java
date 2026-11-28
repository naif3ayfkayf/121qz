/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.C4;
import manthe.DB;
import manthe.ds_0;
import manthe.yf_0;

class vG
implements C4 {
    final yf_0 a;

    vG(yf_0 yf_02) {
        this.a = yf_02;
    }

    @Override
    public void a(ds_0 ds_02) {
        DB dB = (DB)ds_02;
        if (dB.u().booleanValue()) {
            this.a.d.b("");
        }
    }
}

