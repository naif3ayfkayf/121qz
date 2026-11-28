/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.P;
import manthe.kl_0;
import manthe.on;
import manthe.y5;
import manthe.zu_0;

/*
 * Renamed from manthe.ve
 */
public class ve_0
implements P {
    private final zu_0 c = on.p.H().b(zu_0.class);
    private static String[] b;

    @Override
    public void a(kl_0 kl_02) {
        this.c.W();
        Iterator<y5> iterator = on.p.H().f().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                on.p.r().c();
                return;
            }
            y5 y52 = iterator.next();
            y52.t();
        }
    }

    public static void b(String[] stringArray) {
        b = stringArray;
    }

    public static String[] b() {
        return b;
    }

    static {
        if (ve_0.b() != null) {
            ve_0.b(new String[4]);
        }
    }
}

