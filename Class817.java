/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.ByteOrder;
import manthe.Class348;
import manthe.Class48;
import manthe.Class761;
import manthe.Class938;

public class Class817
extends Class761 {
    private final Class348 field_0;
    private final float field_1;
    private final float field_2;
    private final float field_3;
    private int field_4;
    private final int field_5;

    public Class817(Object object, float f10, float f11, float f12, int n) {
        this.field_0 = new Class348(object);
        this.field_1 = f10;
        this.field_2 = f11;
        this.field_3 = f12;
        this.field_5 = n;
        this.field_4 = 255;
    }

    public void setOpacity(int n) {
        this.field_4 = n;
    }

    @Override
    public boolean fire() {
        if (Class938.field_6.H().b(Class48.class).N()) {
            int n;
            int n6;
            int n10;
            Class938.field_6.H().b(Class48.class).a(this);
            int n11 = this.field_0.b(this.field_5);
            int n12 = this.field_0.g().get(n11);
            if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                n10 = (int)((float)(n12 & 0xFF) * this.field_1);
                n6 = (int)((float)(n12 >> 8 & 0xFF) * this.field_2);
                n = (int)((float)(n12 >> 16 & 0xFF) * this.field_3);
            } else {
                n10 = (int)((float)(n11 >> 24 & 0xFF) * this.field_1);
                n6 = (int)((float)(n11 >> 16 & 0xFF) * this.field_2);
                n = (int)((float)(n11 >> 8 & 0xFF) * this.field_3);
            }
            int n13 = 0;
            n13 |= this.field_4 << 24;
            n13 |= n10 << 16;
            n13 |= n6 << 8;
            this.field_0.g().put(n11, n13 |= n);
        }
        return super.fire();
    }
}

