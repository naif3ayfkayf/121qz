/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.ByteOrder;
import manthe.ao_0;
import manthe.e4;
import manthe.kl_0;
import manthe.on;

/*
 * Renamed from manthe.lh
 */
public class lh_0
extends kl_0 {
    private final e4 e;
    private final float g;
    private final float i;
    private final float f;
    private int h;
    private final int d;

    public lh_0(Object object, float f10, float f11, float f12, int n) {
        this.e = new e4(object);
        this.g = f10;
        this.i = f11;
        this.f = f12;
        this.d = n;
        this.h = 255;
    }

    public void setOpacity(int n) {
        this.h = n;
    }

    @Override
    public boolean fire() {
        if (on.p.H().b(ao_0.class).N()) {
            int n;
            int n6;
            int n10;
            on.p.H().b(ao_0.class).a(this);
            int n11 = this.e.b(this.d);
            int n12 = this.e.g().get(n11);
            if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                n10 = (int)((float)(n12 & 0xFF) * this.g);
                n6 = (int)((float)(n12 >> 8 & 0xFF) * this.i);
                n = (int)((float)(n12 >> 16 & 0xFF) * this.f);
            } else {
                n10 = (int)((float)(n11 >> 24 & 0xFF) * this.g);
                n6 = (int)((float)(n11 >> 16 & 0xFF) * this.i);
                n = (int)((float)(n11 >> 8 & 0xFF) * this.f);
            }
            int n13 = 0;
            n13 |= this.h << 24;
            n13 |= n10 << 16;
            n13 |= n6 << 8;
            this.e.g().put(n11, n13 |= n);
        }
        return super.fire();
    }
}

