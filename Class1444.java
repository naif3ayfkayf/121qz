/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1405;
import manthe.Class1438;
import manthe.Class1521;
import manthe.Class336;
import manthe.Class363;
import manthe.Class441;
import manthe.Class768;

public class Class1444
extends Class1438 {
    private final Class1521 field_0 = (Class1521)this.S();

    public Class1444(Class1405 class1405, String string) {
        super(class1405, string);
    }

    @Override
    public void a(Class768 class768) {
        if (!class768.c()) {
            return;
        }
        Class363 class363 = Class336.k();
        if (class363.H()) {
            return;
        }
        if ((class363.aF() != 0.0f || class363.ay() != 0.0f) && class363.J()) {
            double d3 = 0.42f;
            if (class363.a(Class441.k())) {
                d3 += (double)((float)(class363.b(Class441.k()).h() + 1) * 0.1f);
            }
            class768.setY(d3);
            class363.l(d3);
        }
        this.field_0.a(class768, 0.4199999976158142, class363);
    }
}

