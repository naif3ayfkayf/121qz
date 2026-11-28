/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1014;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1067;
import manthe.Class1090;
import manthe.Class130;
import manthe.Class139;
import manthe.Class945;
import manthe.Class969;

public class Class1063
extends Class1025 {
    private final Class1030 field_0;
    private final List<Class945> field_1 = new ArrayList<Class945>();
    private final Class1067 field_2 = new Class1067("test", true);
    private double field_3;

    public Class1063() {
        super("GUI", false);
        this.field_0 = new Class1030(false);
        this.field_0.b(250.0);
        this.aj().b(this.field_0);
        this.field_2.b(5.0);
        this.field_2.z().e(0.5);
        this.field_2.a(new Class139(this));
        this.aj().b(this.field_2);
        this.aj().a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.field_3 = 88.0;
        this.c(88.0);
        this.b(20.0);
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        double d3 = this.q();
        double d4 = 0.0;
        for (Class945 object : this.field_1) {
            Class945 class945;
            double d5;
            if (!(object instanceof Class1090) || !((d5 = ((Class1014)(class945 = (Class1090)object)).q()) > d4)) continue;
            d4 = d5;
        }
        if (d4 > 130.0) {
            d3 = d4;
        }
        if (this.field_0.z()) {
            this.c(this.field_3);
        } else {
            this.c(this.field_3 - 5.0);
        }
        int n = 0;
        for (Class945 class945 : this.field_1) {
            if (class945.e()) continue;
            ++n;
        }
        if (n == 0) {
            this.field_2.a(false);
        } else {
            this.field_2.a(true);
            this.field_2.z().a(n + " hidden frames");
        }
        this.field_2.c(this.q() - 3.0);
    }

    public void e(Class945 class945) {
        this.field_1.add(class945);
    }

    public void al() {
        Class1090 class1090;
        double d3 = 0.0;
        for (Class945 class945 : this.field_1) {
            if (!(class945 instanceof Class1090)) continue;
            class1090 = (Class1090)class945;
            double d4 = class1090.q();
            if (d4 > d3) {
                d3 = d4;
            }
            this.field_0.d(class945);
        }
        if (d3 > this.field_3) {
            this.field_3 = d3;
        }
        Iterator<Class945> iterator = this.field_1.iterator();
        while (true) {
            Class945 class945;
            if (!iterator.hasNext()) {
                this.c(this.field_3);
                return;
            }
            class945 = iterator.next();
            if (!(class945 instanceof Class1090)) continue;
            class1090 = (Class1090)class945;
            class1090.c(this.field_3 - 0.0 + 1.0);
        }
    }

    @Override
    public boolean ag() {
        return false;
    }
}

