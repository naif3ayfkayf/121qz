/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class474;
import manthe.Class938;

public class Class227 {
    protected List<Class474> field_0 = new ArrayList<Class474>();

    public void a() {
        Iterator<Class474> iterator = this.field_0.iterator();
        while (iterator.hasNext()) {
            Class474 class474 = iterator.next();
            if (class474.e()) continue;
            try {
                class474.c();
                class474.d();
                class474.a();
            }
            catch (Exception exception) {
                Class938.a("Error transforming " + class474.f().getName());
                Class938.a(exception);
                continue;
            }
            break;
        }
        return;
    }

    public void b() {
        Iterator<Class474> iterator = this.field_0.iterator();
        while (iterator.hasNext()) {
            Class474 class474 = iterator.next();
            class474.b();
        }
        return;
    }
}

