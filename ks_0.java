/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

/*
 * Renamed from manthe.ks
 */
public class ks_0
extends kl_0 {
    private double d;
    private double f;
    private double e;

    public ks_0(int n, double d3, double d4, double d5) {
        this.a = n;
        this.d = d3;
        this.f = d4;
        this.e = d5;
    }

    public double getX() {
        return this.d;
    }

    public ks_0 setX(double d3) {
        this.d = d3;
        return this;
    }

    public double getY() {
        return this.f;
    }

    public ks_0 setY(double d3) {
        this.f = d3;
        return this;
    }

    public double getZ() {
        return this.e;
    }

    public ks_0 setZ(double d3) {
        this.e = d3;
        return this;
    }

    @Override
    public boolean fire() {
        Iterator<y5> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (!y52.N()) continue;
            y52.a(this);
        }
        return super.fire();
    }
}

