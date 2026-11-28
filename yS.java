/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.AV;

final class yS
implements Comparator<AV> {
    yS() {
    }

    public int a(AV aV, AV aV2) {
        if (aV.m() == aV2.m()) {
            return 0;
        }
        return aV.m() > aV2.m() ? -1 : 1;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((AV)object, (AV)object2);
    }
}

