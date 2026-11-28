/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashSet;
import java.util.Iterator;
import manthe.A5;
import manthe.CZ;
import manthe.fG;
import manthe.fk_0;

public class sD {
    private final HashSet<CZ> a = new HashSet();

    public sD() {
        this.a(new CZ(new String[]{"sword", "swords"}, null), A5.bO);
        this.a(new CZ(new String[]{"shovel", "shovels", "spade", "spades"}, null), A5.ay);
        this.a(new CZ(new String[]{"axe", "axes"}, null), A5.cW);
        this.a(new CZ(new String[]{"pickaxe", "pickaxes"}, null), A5.dW);
        this.a(new CZ(new String[]{"block", "blocks"}, null), A5.av);
        this.a(new CZ(new String[]{"fists", "none", "fist", "hand"}, null), new Class[0]);
        this.a(new CZ(new String[]{"food", "foods"}, null), A5.c0);
    }

    private void a(CZ cZ, Class ... classArray) {
        cZ.a(classArray);
        this.a.add(cZ);
    }

    public boolean a(String string, fG fG2) {
        fk_0 fk_02 = null;
        if (fG2.d()) {
            fk_02 = fG2.k();
        }
        Iterator<CZ> iterator = this.a.iterator();
        block0: while (iterator.hasNext()) {
            CZ cZ = iterator.next();
            String[] stringArray = cZ.a();
            int n = stringArray.length;
            int n6 = 0;
            while (true) {
                if (n6 >= n) continue block0;
                String string2 = stringArray[n6];
                if (string2.equalsIgnoreCase(string)) {
                    if (cZ.b().length == 0) {
                        if (fG2.e()) {
                            return true;
                        }
                    } else {
                        for (Class clazz : cZ.b()) {
                            if (fk_02 == null || !fk_02.a(clazz)) continue;
                            return true;
                        }
                    }
                }
                ++n6;
            }
            break;
        }
        return false;
    }
}

