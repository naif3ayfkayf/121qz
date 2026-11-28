/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.List;
import manthe.Class1282;
import manthe.Class1330;
import manthe.Class144;
import manthe.Class1516;
import manthe.Class225;
import manthe.Class725;
import manthe.Class859;
import manthe.Class914;
import manthe.Class970;

public class Class1278
extends Class1282 {
    private String field_0;
    private boolean field_1;
    private Class144 field_2;
    private Class1330 field_3;

    public Class1278(Class144 class144) {
        this.field_2 = class144;
        this.a(class144);
        this.c(new Class225(this));
        boolean bl = this.field_1 = class144.H().contains("blacklist") || class144.H().contains("blocked");
        this.field_0 = class144.H().contains("whitelist") ? "Whitelist" : (class144.H().contains("blacklist") ? "Blacklist" : (class144.H().contains("allowed") ? "Allowed items" : (class144.H().contains("blocked") ? "Blocked items" : class144.H().substring(0, 1).toUpperCase() + class144.H().substring(1).replaceAll("-", " "))));
        this.field_3 = new Class1330(this);
        Class1516.T().add(this.field_3);
    }

    @Override
    public void a() {
        this.o();
        this.field_3.n();
        Class859 class859 = this.e(0.9);
        Class859 class8592 = this.e(0.75);
        Color color = Class1278.b.field_14;
        Color color2 = this.P() ? Class1278.b.field_18 : (this.O() ? Class1278.b.field_18 : Class1278.b.field_19);
        Color color3 = Class1278.b.field_20;
        float f10 = (float)(this.c() + this.f() / 2.0) - 3.0f;
        double d3 = class859.a(this.field_2.H());
        double d4 = this.c() + this.f() / 2.0 - d3 / 2.0 - 2.5;
        double d5 = d4 + 7.5;
        Class970.a(this.d() + 5.0, this.c() + 2.5, this.e() - 10.0, this.f() - 5.0, this.O() ? b.e() : this.N().q());
        Class970.a(this.d() + 5.0 + 0.5, this.c() + 2.5 + 0.5, this.e() - 10.0 - 1.0, this.f() - 5.0 - 1.0, color);
        class859.a(this.field_0, this.d() + 15.0 + 8.0, d4, color2);
        class859.a("" + this.method_1(), this.d() + this.e() - 10.0 - class859.b("10"), d4, color2);
        class8592.a(this.method_0(class8592, this.e() - 35.0), this.d() + 15.0 + 8.0, d5, color3);
        if (this.field_1) {
            Class725.a(color2, (float)this.d() + 10.0f + 0.5f, f10, "newblockedlist", 6.0f, 6.0f, false);
            Class725.a(Class1278.b.field_2, (float)this.d() + 10.0f - 0.5f, f10, "newblocked", 6.0f, 6.0f, false);
        } else {
            Class725.a(color2, (float)this.d() + 10.0f + 0.5f, f10, "newallowedlist", 6.0f, 6.0f, false);
            Class725.a(Class1278.b.field_0, (float)this.d() + 10.0f + 0.5f, f10, "newallowed", 6.0f, 6.0f, false);
        }
    }

    private String method_0(Class859 class859, double d3) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Object e10 : (List)this.field_2.n()) {
            if (e10 instanceof Class914 && !((Class914)e10).G()) continue;
            if (stringBuilder.toString().length() < 1) {
                stringBuilder.append(e10.toString());
                continue;
            }
            String string = ", " + e10.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            if (class859.b(stringBuilder2.append(stringBuilder.toString()).append(string).toString()) < 130.0) {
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
        return ((List)this.field_2.n()).size();
    }

    public String R() {
        return this.field_0;
    }

    public Class144 Q() {
        return this.field_2;
    }

    public boolean S() {
        return this.field_1;
    }

    static Class1330 method_2(Class1278 class1278) {
        return class1278.field_3;
    }
}

