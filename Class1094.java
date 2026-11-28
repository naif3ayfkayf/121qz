/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.util.Iterator;
import manthe.Class1007;
import manthe.Class1033;
import manthe.Class110;
import manthe.Class1105;
import manthe.Class1247;
import manthe.Class1255;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class197;
import manthe.Class218;
import manthe.Class846;
import manthe.Class928;
import manthe.Class936;
import manthe.Class938;
import manthe.Class945;

public class Class1094
extends Class1105 {
    private final Class1405 field_0;
    private final Class936 field_1;
    private boolean field_2;
    private String field_3;

    public Class1094(Class1405 class1405) {
        super(class1405.H(), null);
        this.field_0 = class1405;
        this.field_3 = class1405.H();
        this.b(this.field_0.M());
        this.field_1 = new Class928(this, class1405, this.W());
        Class1247 class1247 = this.W().a();
        this.W().a(new Class218(this, class1405, class1247));
        Class1516 class1516 = Class938.field_6.H().b(Class1516.class);
        this.a(new Class110(this, class1405, class1516));
        Iterator<Class945> iterator = this.field_0.K().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.Y().a(new Class1007(this, class1405));
                this.H.a(new Class1255(this, class1405));
                this.H.a(new Class197(this, class1405));
                this.l(true);
                return;
            }
            Class945 class945 = iterator.next();
            this.d(class945);
        }
    }

    private void method_0(String string, long l) {
        new Class846(this, string, l).start();
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
    }

    public void ae() {
        super.F();
    }

    @Override
    public void F() {
        if (this.field_0.n() && !Class1.ib() || this.field_0.p()) {
            return;
        }
        this.ae();
        if (this.field_0.p()) {
            return;
        }
        this.field_0.d(this.G());
    }

    @Override
    public boolean G() {
        return super.G();
    }

    @Override
    public void g(boolean bl) {
        this.field_0.d(bl);
    }

    public Class1405 ad() {
        return this.field_0;
    }

    public Class936 ac() {
        return this.field_1;
    }

    public void a(String string) {
        this.field_3 = string;
        this.W().z().a(string);
    }

    public void p(boolean bl) {
        this.H.a(bl);
    }

    static String method_1(Class1094 class1094) {
        return class1094.field_3;
    }

    static void method_2(Class1094 class1094, String string, long l) {
        class1094.method_0(string, l);
    }

    static Class936 method_3(Class1094 class1094) {
        return class1094.field_1;
    }

    static boolean method_4(Class1094 class1094) {
        return class1094.field_2;
    }

    static boolean method_5(Class1094 class1094, boolean bl) {
        class1094.field_2 = bl;
        return class1094.field_2;
    }

    static boolean method_6(Class1094 class1094) {
        return super.Z();
    }

    static boolean method_7(Class1094 class1094) {
        return super.Z();
    }

    static Class1033 method_8(Class1094 class1094) {
        return super.Y();
    }

    static Class1405 method_9(Class1094 class1094) {
        return class1094.field_0;
    }
}

