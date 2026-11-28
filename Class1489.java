/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class106;
import manthe.Class1405;
import manthe.Class204;
import manthe.Class500;
import manthe.Class736;
import manthe.Class739;
import manthe.Class938;

public class Class1489
extends Class1405 {
    public Class1489() {
        super("Friends", 0, 0, Class106.field_0, null);
    }

    @Override
    public void k() {
        this.z();
    }

    @Override
    public void a(Class739 class739) {
        if (!Class938.field_6.N().field_3.u().booleanValue()) {
            return;
        }
        Class204 class204 = Class938.field_6.N().a(class739.getUserName(), false);
        if (Class938.field_6.N().field_3.u().booleanValue()) {
            if (class204 != null && class204.c()) {
                class739.setDisplayName(class204.e());
            }
        } else {
            class739.setDisplayName(class739.getDisplayName());
        }
    }

    @Override
    public void a(Class736 class736) {
        if (!Class938.field_6.N().field_3.u().booleanValue()) {
            return;
        }
        Iterator<Class204> iterator = Class938.field_6.N().e().iterator();
        while (iterator.hasNext()) {
            Class204 class204 = iterator.next();
            if (!class204.c() || !class736.getMessage().g().toLowerCase().contains(class204.a().toLowerCase())) continue;
            String string = class736.getMessage().f();
            int n = string.toLowerCase().indexOf(class204.a().toLowerCase());
            while (n >= 0) {
                String string2 = string.substring(n, n + class204.a().toLowerCase().length());
                string = string.replaceAll(string2, class204.b());
                n = string.toLowerCase().indexOf(class204.a());
            }
            class736.setMessage(Class500.b(string));
        }
        return;
    }
}

