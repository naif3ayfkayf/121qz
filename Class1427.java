/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class1408;
import manthe.Class938;

public class Class1427
extends Class1408 {
    private final Class133 field_0 = Class133.a((Object)this, "Re-enable", false, "Re-enables all previously enabled modules upon pressing bind a second time");
    private final List<Class1405> field_1 = new ArrayList<Class1405>();
    private boolean field_2 = false;

    public Class1427() {
        super("Panic", "Disables all currently enabled modules");
        this.a(this.field_0);
    }

    @Override
    public void s() {
        this.d(false);
        if (this.field_0.u().booleanValue()) {
            boolean bl = this.field_2 = !this.field_2;
            if (!this.field_2) {
                Iterator<Class1405> iterator = this.field_1.iterator();
                while (true) {
                    if (!iterator.hasNext()) {
                        this.field_1.clear();
                        return;
                    }
                    Class1405 class1405 = iterator.next();
                    class1405.d(true);
                }
            }
        } else {
            this.field_2 = false;
        }
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (!class1405.N() || class1405 == this) continue;
            class1405.d(false);
            if (!this.field_0.u().booleanValue()) continue;
            this.field_1.add(class1405);
        }
        return;
    }

    @Override
    public void a(Class1405 class1405) {
        if (class1405 != this) {
            this.field_2 = false;
            this.field_1.clear();
        }
    }
}

