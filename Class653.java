/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class407;
import manthe.Class86;

public class Class653
extends Class407<Class86> {
    private Class86 field_0;
    private Class86 field_1;
    private int field_2;
    private int field_3;

    public Class653(double d3, Class86 class86, Class86 class862) {
        super(d3);
        this.field_0 = class86;
        this.field_1 = class862;
        this.field_2 = class862.field_0 - class86.field_0;
        this.field_3 = class862.field_1 - class86.field_1;
    }

    public Class86 o() {
        double d3 = this.l();
        if (d3 == 0.0) {
            return this.field_0;
        }
        if (d3 == 100.0) {
            return this.field_1;
        }
        int n = this.field_0.field_0 + (int)(this.l() * (double)this.field_2 / 100.0);
        int n6 = this.field_0.field_1 + (int)(this.l() * (double)this.field_3 / 100.0);
        return new Class86(n, n6);
    }

    public void b(Class86 class86) {
        this.field_0 = class86;
        this.field_2 = this.field_1.field_0 - class86.field_0;
        this.field_3 = this.field_1.field_1 - class86.field_1;
    }

    public void a(Class86 class86) {
        this.field_1 = class86;
        this.field_2 = class86.field_0 - this.field_0.field_0;
        this.field_3 = class86.field_1 - this.field_0.field_1;
    }

    public Class86 n() {
        return this.field_0;
    }

    public Class86 p() {
        return this.field_1;
    }

    @Override
    public Object f() {
        return this.o();
    }
}

