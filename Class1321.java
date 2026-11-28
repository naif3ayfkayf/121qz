/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import manthe.Class1297;
import manthe.Class1316;
import manthe.Class248;

public abstract class Class1321
extends Class1316
implements Class248 {
    private boolean field_0 = true;
    List<Class1297> field_1 = new ArrayList<Class1297>();

    public Class1321() {
        this.a(Class1321.b.field_14);
        this.c(300.0);
        this.a(100.0);
        this.a(false);
        this.W().e(false);
        this.W().b("wrap");
    }

    @Override
    public void n() {
        this.field_0 = !this.field_0;
        this.method_0();
    }

    private void method_0() {
        Iterator<Class1297> iterator = this.al().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.M();
                return;
            }
            Class1297 class1297 = iterator.next();
            class1297.a(!this.field_0);
        }
    }

    @Override
    public boolean m() {
        return this.field_0;
    }

    public void b(Class1297 ... class1297Array) {
        Collections.addAll(this.al(), class1297Array);
        this.a(class1297Array);
        this.method_0();
    }

    public List<Class1297> al() {
        return this.field_1;
    }
}

