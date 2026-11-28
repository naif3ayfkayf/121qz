/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.cy_0;
import manthe.ds_2;
import manthe.ef_0;
import manthe.kl_0;
import manthe.on;
import manthe.y5;
import org.lwjgl.opengl.GL11;

/*
 * Renamed from manthe.kx
 */
public class kx_0
extends kl_0 {
    private final float d;
    private static float e = -1.0f;
    private static cy_0[] f;

    public kx_0(float f10) {
        this.d = f10;
    }

    @Override
    public boolean fire() {
        if (this.d == e) {
            return false;
        }
        ef_0.l();
        for (y5 object : on.p.H().e()) {
            if (!object.N()) continue;
            object.a(this);
        }
        boolean bl = ds_2.s().q();
        ds_2.s().c(false);
        ds_2.M().a(this.d, 0);
        for (y5 y52 : on.p.H().e()) {
            if (!y52.N()) continue;
            y52.b(this);
        }
        ds_2.s().c(bl);
        if (ds_2.s().i() > 0) {
            ds_2.M().a(1.0);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        e = this.d;
        return this.d();
    }

    public float getTicks() {
        return this.d;
    }

    static {
        kx_0.a(null);
    }

    public static void a(cy_0[] cy_0Array) {
        f = cy_0Array;
    }

    public static cy_0[] e() {
        return f;
    }
}

