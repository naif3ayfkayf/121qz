/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1000;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1031;
import manthe.Class1049;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1103;
import manthe.Class1122;
import manthe.Class122;
import manthe.Class130;
import manthe.Class204;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;

public class Class1077
extends Class1025 {
    private final static double field_0 = 20.0;
    private final static double field_1 = 18.0;
    public final Class1030 field_2;
    private final Class1066 field_3;
    private final Class1066 field_4;
    private final Class1122 field_5;
    private final Class1067 field_6;

    public Class1077() {
        super("Friends", false);
        this.aj().a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(0.0, 3.0, 5000, 1, new Class969(0, 2, 2, 2)));
        class1066.c(125.0);
        this.d(class1066);
        this.field_3 = new Class1066(false);
        this.field_3.a(new Class130(0.0, 1.0, 5000, 1, new Class969(2, 0, 1, 0)));
        this.field_3.b((Class945)Class938.field_6.N().field_4.c());
        this.field_3.b((Class945)Class938.field_6.N().field_5.c());
        this.field_3.b((Class945)Class938.field_6.N().field_1.c());
        this.field_3.b((Class945)Class938.field_6.N().field_2.c());
        this.field_3.b((Class945)Class938.field_6.N().field_3.c());
        class1066.b(this.field_3);
        this.field_4 = new Class1049(this, false);
        this.field_6 = new Class1067("Add", false);
        this.field_6.b(12.0);
        this.field_6.c(20.0);
        this.field_6.a(new Class1000(this));
        this.field_5 = new Class1103(this, 33);
        this.field_5.b(12.0);
        this.field_5.a("<username> [alias]");
        this.field_4.a(new Class130(1.0, 1.0, 1, 2, new Class969(0, 0, 1, 0)));
        this.field_4.b(this.field_5);
        this.field_4.b(this.field_6);
        class1066.b(this.field_4);
        this.field_2 = new Class1030(false);
        this.field_2.b(130.0);
        class1066.b(this.field_2);
        this.c(120.0);
        this.b(20.0);
    }

    @Override
    public void c(double d3) {
        double d4 = d3 - 0.0;
        this.a(this.aj(), new Class122(this, d4));
        this.field_5.c(d4 - 20.0);
        this.field_6.c(20.0);
        Iterator<Class945> iterator = this.field_2.A().v().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                super.c(d3 + 6.0);
                return;
            }
            Class945 class945 = iterator.next();
            Class1066 class1066 = (Class1066)class945;
            Class945 class9452 = class1066.v().get(0);
            Class945 class9453 = class1066.v().get(1);
            class9452.c(d4 - 18.0 - 5.0);
            class9453.c(18.0);
        }
    }

    public void a(Class204 class204) {
        Class1066 class1066 = new Class1066(false);
        class1066.c(103.0);
        class1066.a(new Class130(1.0, 1.0, 2, 2, new Class969(0, 0, 0, 0)));
        new Class1031(class1066, class204);
        this.field_2.d(class1066);
    }

    public void b(Class204 class204) {
        Class1066 class1066 = null;
        Class1066 class10662 = this.field_2.A();
        String string = null;
        for (Class945 class945 : class10662.v()) {
            Class1066 class10663 = (Class1066)class945;
            Class1031 class1031 = (Class1031)class10663.v().get(0);
            string = class1031.H();
            if (!string.equals(class204.a())) continue;
            class1066 = class10663;
            break;
        }
        if (class1066 != null) {
            Class938.field_6.N().e().remove(class204);
            class10662.a((Class945)class1066);
        }
    }

    static Class1122 method_0(Class1077 class1077) {
        return class1077.field_5;
    }

    static Class1067 method_1(Class1077 class1077) {
        return class1077.field_6;
    }
}

