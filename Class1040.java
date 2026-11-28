/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1067;
import manthe.Class725;

public class Class1040
extends Class1067 {
    private final String field_0;
    private final float field_1;
    private final float field_2;
    private final float field_3;
    private Color field_4 = Color.WHITE;

    public Class1040(String string, float f10, float f11, float f12, boolean bl) {
        super(bl);
        this.field_0 = string;
        this.field_1 = f10;
        this.field_2 = f11;
        this.field_3 = f12;
        this.c(f10);
        this.b(f11);
    }

    public Class1040(String string, float f10, float f11, float f12) {
        this(string, f10, f11, f12, true);
    }

    @Override
    public void c(boolean bl) {
        if (!this.e()) {
            return;
        }
        super.c(bl);
        float f10 = this.field_3;
        float f11 = (float)((this.q() - (double)(this.field_1 * f10)) / 2.0);
        float f12 = (float)((this.b() - (double)(this.field_2 * f10)) / 2.0);
        Class725.a(this.field_4, (float)this.t() + f11, (float)this.k() + f12, this.field_0, this.field_1 * f10, this.field_2 * f10, false);
    }

    public void d(Color color) {
        this.field_4 = color;
    }
}

