/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.DB;
import manthe.zu_0;

/*
 * Renamed from manthe.Dm
 */
class dm_0
extends DB {
    final zu_0 p;

    dm_0(zu_0 zu_02, Object object, String string, boolean bl) {
        this.p = zu_02;
        super(object, string, bl);
    }

    @Override
    public void a(Boolean bl) {
        super.a(bl);
        zu_0.e(this.p.af.u());
    }

    @Override
    public void b(Object object) {
        this.a((Boolean)object);
    }
}

