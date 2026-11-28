/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.mq;
import manthe.on;
import manthe.y5;
import manthe.yM;

/*
 * Renamed from manthe.b_
 */
class b__0
implements Comparator<y5> {
    private b__0() {
    }

    public int a(y5 y52, y5 y53) {
        mq mq2 = on.p.j();
        return Double.compare(mq2.b(y53.H() + y53.w()), mq2.b(y52.H() + y52.w()));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((y5)object, (y5)object2);
    }

    b__0(yM yM2) {
        this();
    }
}

