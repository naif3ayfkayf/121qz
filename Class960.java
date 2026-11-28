/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class106;
import manthe.Class1060;
import manthe.Class1247;
import manthe.Class1405;
import manthe.Class1452;
import manthe.Class1473;
import manthe.Class169;
import manthe.Class66;
import manthe.Class938;

class Class960
implements Class1247 {
    final Class1060 field_0;

    Class960(Class1060 class1060) {
        this.field_0 = class1060;
    }

    @Override
    public void a(int n, int n6, int n10) {
        Class66 class66;
        Iterator<Class66> iterator = Class938.field_6.H().e().iterator();
        block0: while (true) {
            if (iterator.hasNext()) {
                class66 = iterator.next();
                if ((((Class1405)class66).Q() != Class106.field_0 || class66 instanceof Class1473) && ((Class1405)class66).N()) {
                    ((Class1405)class66).d(false);
                }
                ((Class1452)((Object)class66)).c().clear();
                if (((Class1405)class66).P() != 0) {
                    ((Class1452)((Object)class66)).c().add(((Class1405)class66).P());
                }
                if (((Class1405)class66).l() != null && ((Class1405)class66).l().Y() != null) {
                    ((Class1405)class66).l().Y().g(((Class1405)class66).v());
                }
            } else {
                iterator = Class938.field_6.o().a().iterator();
                break;
            }
            Iterator<Class169> iterator2 = ((Class1405)class66).r().iterator();
            while (true) {
                if (!iterator2.hasNext()) continue block0;
                Class169 class169 = iterator2.next();
                if (class169.b() == null) continue;
                class169.q();
            }
            break;
        }
        while (iterator.hasNext()) {
            class66 = (Class169)iterator.next();
            if (((Class169)class66).b() == null) continue;
            ((Class169)class66).q();
        }
        return;
    }
}

