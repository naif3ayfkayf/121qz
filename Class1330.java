/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1062;
import manthe.Class1278;
import manthe.Class1283;
import manthe.Class1297;
import manthe.Class135;
import manthe.Class1353;
import manthe.Class1359;
import manthe.Class1360;
import manthe.Class1435;
import manthe.Class166;
import manthe.Class46;
import manthe.Class842;
import manthe.Class922;

public class Class1330
extends Class1283<Class1278> {
    public Class1330(Class1278 class1278) {
        super(class1278);
        this.a(new Class1359(this, class1278.S() ? "blockedicon" : "allowedicon", class1278.R()).a(new Class1435(this, class1278)));
        this.ak();
    }

    public void ak() {
        block4: {
            Iterator<Class842> iterator;
            block5: {
                Iterator<Class1062> iterator2;
                block3: {
                    block2: {
                        this.J();
                        this.a(new Class1297[]{new Class1353(this, "Add entry...")});
                        if (!(((Class1278)this.m()).Q() instanceof Class166)) break block2;
                        iterator2 = ((Class166)((Class1278)this.m()).Q()).t().iterator();
                        break block3;
                    }
                    if (!(((Class1278)this.m()).Q() instanceof Class135)) break block4;
                    iterator = ((Class135)((Class1278)this.m()).Q()).s().iterator();
                    break block5;
                }
                while (iterator2.hasNext()) {
                    Class1062 class1062 = iterator2.next();
                    this.a((Class1297)new Class1360(((Class1278)this.m()).S() ? Class1330.b.field_2 : Class1330.b.field_0, class1062.V()).a(new Class46(this, class1062)).a(class1062), new Object[0]);
                }
                break block4;
            }
            while (iterator.hasNext()) {
                Class842 class842 = iterator.next();
                String string = class842.d() + (class842.b() < 0 ? "" : ":" + class842.b());
                this.a((Class1297)new Class1360(((Class1278)this.m()).S() ? Class1330.b.field_2 : Class1330.b.field_0, string).a(new Class922(this, class842)).a(class842), new Object[0]);
            }
        }
    }
}

