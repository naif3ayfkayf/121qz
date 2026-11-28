/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1134;
import manthe.Class1226;
import manthe.Class1452;
import manthe.Class931;
import manthe.Class945;

public abstract class Class936
implements Runnable {
    private final Class1452 field_0;
    private final Class945 field_1;
    private Class1226 field_2 = new Class1226(this, null);
    private Class931 field_3 = new Class931(this, null);

    public Class936(Class1452 class1452, Class945 class945) {
        this.field_0 = class1452;
        this.field_1 = class945;
    }

    @Override
    public void run() {
        if (!this.field_3.isAlive()) {
            this.field_3 = new Class931(this, null);
            this.field_3.start();
        } else {
            this.field_2 = new Class1226(this, null);
            this.field_2.start();
        }
    }

    public boolean c() {
        return this.field_3.isAlive() || this.field_2.isAlive();
    }

    public abstract void b();

    public String a() {
        if (this.field_1 == null) {
            return "";
        }
        if (this.field_1 instanceof Class1067) {
            return ((Class1067)this.field_1).z().E();
        }
        if (this.field_1 instanceof Class1072) {
            return ((Class1072)this.field_1).E();
        }
        if (this.field_1 instanceof Class1066) {
            return ((Class1072)((Class1066)this.field_1).v().get(0)).E();
        }
        if (this.field_1 instanceof Class1134) {
            return ((Class1134)this.field_1).a().z().E();
        }
        return "";
    }

    public void a(String string) {
        if (this.field_1 == null) {
            return;
        }
        if (this.field_1 instanceof Class1067) {
            ((Class1067)this.field_1).z().a(string);
        } else if (this.field_1 instanceof Class1072) {
            ((Class1072)this.field_1).a(string);
        } else if (this.field_1 instanceof Class1066) {
            ((Class1072)((Class1066)this.field_1).v().get(0)).a(string);
        } else if (this.field_1 instanceof Class1134) {
            ((Class1134)this.field_1).a().z().a(string);
        }
    }

    static Class1452 method_0(Class936 class936) {
        return class936.field_0;
    }

    static Class931 method_1(Class936 class936) {
        return class936.field_3;
    }

    static Class945 method_2(Class936 class936) {
        return class936.field_1;
    }
}

