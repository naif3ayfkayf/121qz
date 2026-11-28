/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1020;
import manthe.Class1204;
import manthe.Class1283;
import manthe.Class1297;
import manthe.Class1301;
import manthe.Class1357;
import manthe.Class1359;
import manthe.Class1374;
import manthe.Class210;
import manthe.Class938;

public class Class1302
extends Class1283<Class1301> {
    public Class1302(Class1301 class1301) {
        super(class1301);
        this.a(new Class1359(this, "allowedicon", class1301.R()).a(new Class1204(this, class1301)));
        this.ak();
    }

    public void ak() {
        this.J();
        Class1357 class1357 = new Class1357("Block name / ID");
        this.a((Class1297)class1357, new Object[0]);
        Iterator<Class1020> iterator = Class938.field_6.d().c().iterator();
        while (iterator.hasNext()) {
            Class1020 class1020 = iterator.next();
            Class1374 class1374 = new Class1374(class1020);
            class1374.a(new Class210(this, class1020));
            this.a((Class1297)class1374, new Object[0]);
        }
        return;
    }
}

