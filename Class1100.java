/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashSet;
import java.util.Iterator;
import manthe.Class108;
import manthe.Class15;
import manthe.Class424;
import manthe.Class455;

public class Class1100 {
    private final HashSet<Class108> field_0 = new HashSet();

    public Class1100() {
        this.method_0(new Class108(new String[]{"sword", "swords"}, null), Class15.field_43);
        this.method_0(new Class108(new String[]{"shovel", "shovels", "spade", "spades"}, null), Class15.field_122);
        this.method_0(new Class108(new String[]{"axe", "axes"}, null), Class15.field_81);
        this.method_0(new Class108(new String[]{"pickaxe", "pickaxes"}, null), Class15.field_121);
        this.method_0(new Class108(new String[]{"block", "blocks"}, null), Class15.field_86);
        this.method_0(new Class108(new String[]{"fists", "none", "fist", "hand"}, null), new Class[0]);
        this.method_0(new Class108(new String[]{"food", "foods"}, null), Class15.field_42);
    }

    private void method_0(Class108 class108, Class ... classArray) {
        class108.a(classArray);
        this.field_0.add(class108);
    }

    public boolean a(String string, Class424 class424) {
        Class455 class455 = null;
        if (class424.d()) {
            class455 = class424.k();
        }
        Iterator<Class108> iterator = this.field_0.iterator();
        block0: while (iterator.hasNext()) {
            Class108 class108 = iterator.next();
            String[] stringArray = class108.a();
            int n = stringArray.length;
            int n6 = 0;
            while (true) {
                if (n6 >= n) continue block0;
                String string2 = stringArray[n6];
                if (string2.equalsIgnoreCase(string)) {
                    if (class108.b().length == 0) {
                        if (class424.e()) {
                            return true;
                        }
                    } else {
                        for (Class clazz : class108.b()) {
                            if (class455 == null || !class455.a(clazz)) continue;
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

