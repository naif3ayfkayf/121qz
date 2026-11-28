/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import manthe.Class1020;
import manthe.Class1282;
import manthe.Class1302;
import manthe.Class1516;
import manthe.Class245;
import manthe.Class279;
import manthe.Class725;
import manthe.Class859;
import manthe.Class938;
import manthe.Class970;

public class Class1301
extends Class1282 {
    private String field_0;
    private Class1302 field_1;
    Class245 field_2 = Class938.field_6.d();

    public Class1301() {
        this.c(new Class279(this));
        this.field_0 = "Search blocks";
        this.field_1 = new Class1302(this);
        Class1516.T().add(this.field_1);
    }

    @Override
    public void a() {
        this.o();
        this.field_1.n();
        Class859 class859 = this.e(0.9);
        Class859 class8592 = this.e(0.75);
        Color color = Class1301.b.field_14;
        Color color2 = this.P() ? Class1301.b.field_18 : (this.O() ? Class1301.b.field_18 : Class1301.b.field_19);
        Color color3 = Class1301.b.field_20;
        float f10 = (float)(this.c() + this.f() / 2.0) - 3.0f;
        double d3 = class859.a(this.field_0);
        double d4 = this.c() + this.f() / 2.0 - d3 / 2.0 - 2.5;
        double d5 = d4 + 7.5;
        Class970.a(this.d() + 5.0, this.c() + 2.5, this.e() - 10.0, this.f() - 5.0, this.O() ? b.e() : this.N().q());
        Class970.a(this.d() + 5.0 + 0.5, this.c() + 2.5 + 0.5, this.e() - 10.0 - 1.0, this.f() - 5.0 - 1.0, color);
        class859.a(this.field_0, this.d() + 15.0 + 8.0, d4, color2);
        class859.a("" + this.method_1(), this.d() + this.e() - 10.0 - class859.b("10"), d4, color2);
        class8592.a(this.method_0(class8592, this.e() - 35.0), this.d() + 15.0 + 8.0, d5, color3);
        Class725.a(color2, (float)this.d() + 10.0f + 0.5f, f10, "newallowedlist", 6.0f, 6.0f, false);
        Class725.a(Class1301.b.field_0, (float)this.d() + 10.0f + 0.5f, f10, "newallowed", 6.0f, 6.0f, false);
    }

    private String method_0(Class859 class859, double d3) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Class1020 class1020 : this.field_2.c()) {
            if (!class1020.a()) continue;
            if (stringBuilder.toString().length() < 1) {
                stringBuilder.append(class1020.i());
                continue;
            }
            String string = ", " + class1020.i();
            StringBuilder stringBuilder2 = new StringBuilder();
            if (class859.b(stringBuilder2.append((Object)stringBuilder).append(string).toString()) < 130.0) {
                stringBuilder.append(string);
                continue;
            }
            stringBuilder.append("...");
            break;
        }
        if (stringBuilder.length() < 1) {
            stringBuilder.append("None");
        }
        return stringBuilder.toString();
    }

    private int method_1() {
        int n = 0;
        Iterator<Class1020> iterator = this.field_2.c().iterator();
        while (iterator.hasNext()) {
            Class1020 class1020 = iterator.next();
            if (!class1020.a()) continue;
            ++n;
        }
        return n;
    }

    public String R() {
        return this.field_0;
    }

    static Class1302 method_2(Class1301 class1301) {
        return class1301.field_1;
    }
}

