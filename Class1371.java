/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1307;
import manthe.Class1323;
import manthe.Class1418;
import manthe.Class158;
import manthe.Class33;
import manthe.Class471;
import manthe.Class590;
import manthe.Class859;
import manthe.Class884;
import manthe.Class938;
import manthe.Class970;

public class Class1371
extends Class1297 {
    private Class33 field_0;
    private List<String> field_1;
    private String field_2;
    private boolean field_3;
    private Class471 field_4;
    private Class590 field_5;
    private Class1323 field_6;
    private Class1307 field_7;
    private double field_8;

    public Class1371(Class33 class33) {
        this.field_4 = new Class471(0.15, Class1371.b.field_15, Class1371.b.field_16);
        this.field_5 = new Class590(0.15, 0.0, 16.0);
        this.field_6 = new Class1323("Download", 0.7, Class1371.b.field_0);
        this.field_7 = new Class1307("newcopy", 0.8, Class1371.b.field_0);
        this.field_0 = class33;
        long l = ChronoUnit.DAYS.between(new Date(class33.t()).toInstant(), new Date().toInstant());
        this.field_2 = l < 1L ? "<1d" : (l > 99L ? ">99d" : l + "d");
        if (Class938.field_6.l().a(class33.l()) != null) {
            this.field_6.b("Update");
        }
        this.field_6.a(Class1371.b.field_15);
        this.field_7.a(Class1371.b.field_15);
        this.field_6.c(new Class884(this, class33));
        this.field_6.a("Download this profile");
        this.field_7.c(new Class158(this, class33));
        this.field_7.a("Copy this profiles UUID");
        this.a(this.field_6, this.field_7);
    }

    @Override
    public void a() {
        double d3;
        Class859 class859 = this.e(0.8);
        Class859 class8592 = this.e(0.7);
        double d4 = 6.0;
        this.field_8 = this.c() + this.f() - 15.0 - this.field_5.o();
        Class970.a(this.d() + 1.0, this.c() + 1.0, this.e() - 2.0, this.f() - 2.0, this.field_4.q());
        Class970.a(this.d() + 1.5, this.c() + 1.5, this.e() - 3.0, this.f() - 3.0, Class1371.b.field_15);
        if (this.field_5.o().doubleValue() != this.field_5.n()) {
            this.field_6.a(false);
            this.field_7.a(false);
            d3 = this.field_8 + d4 / 4.0;
            double d5 = (this.e() - 3.0) / 2.0;
            String string = "" + this.field_0.m();
            double d6 = this.d() + 10.0 + d4 / 2.0;
            Class970.a("newdownload", d6, d3, d4, d4, Class1371.b.field_20);
            class8592.a(string, d6 += d4 / 2.0, this.field_8, Class1371.b.field_20);
            class8592.b("|", this.d() + d5, this.field_8, Class1371.b.field_20);
            double d7 = this.d() + d5 + 5.0 + d4;
            Class970.a("newlastupdate", d7, d3, d4, d4, Class1371.b.field_20);
            class8592.a(this.field_2, d7 += 6.0, this.field_8, Class1371.b.field_20);
        }
        if (this.field_5.o().doubleValue() != this.field_5.p()) {
            this.field_6.a(true);
            this.field_7.a(true);
            d3 = (this.e() - 20.0) / 11.0;
            this.field_6.c(this.d() + 7.5);
            this.field_6.a(this.field_8 + 20.0 - 4.0 - 10.0);
            this.field_6.d(16.0);
            this.field_6.b(d3 * 8.0);
            this.field_7.c(this.d() + 12.5 + this.field_6.e());
            this.field_7.a(this.field_8 + 20.0 - 4.0 - 10.0);
            this.field_7.d(16.0);
            this.field_7.b(d3 * 3.0);
        }
        if (this.field_1 == null) {
            this.field_1 = this.method_0(class859, this.field_0.r(), new ArrayList<String>());
            StringBuilder stringBuilder = new StringBuilder();
            for (String string : this.field_1) {
                stringBuilder.append(string.replaceAll("\n", ""));
            }
        }
        double d8 = this.c() + 15.0;
        Iterator<String> iterator = this.field_1.iterator();
        while (iterator.hasNext()) {
            String string = iterator.next();
            class859.a(string, this.d() + 10.0, d8, this.field_3 ? Class1371.b.field_18 : Class1371.b.field_19);
            d8 += class859.a(string) + 5.0;
        }
        return;
    }

    private List<String> method_0(Class859 class859, String string, List<String> list) {
        if (list.size() >= 3) {
            list.set(2, list.get(2) + "...");
            return list;
        }
        if (class859.b(string) < this.e() - 20.0) {
            list.add(string);
            return list;
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (string.contains(" ")) {
            for (String string2 : string.split(" ")) {
                string2 = string2 + " ";
                StringBuilder stringBuilder2 = new StringBuilder();
                if (class859.b(stringBuilder2.append(stringBuilder.toString()).append(string2).toString()) > this.e() - 20.0) {
                    list.add(stringBuilder.toString());
                    return this.method_0(class859, string.substring(string.indexOf(stringBuilder.toString()) + stringBuilder.length()), list);
                }
                stringBuilder.append(string2);
            }
        } else {
            for (byte by : string.getBytes()) {
                String string3 = new String(new byte[]{by});
                StringBuilder stringBuilder3 = new StringBuilder();
                if (class859.b(stringBuilder3.append(stringBuilder.toString()).append(string3).toString()) > this.e() - 20.0) {
                    list.add(stringBuilder.toString());
                    return this.method_0(class859, string.substring(string.indexOf(stringBuilder.toString()) + stringBuilder.length()), list);
                }
                stringBuilder.append(string3);
            }
        }
        return list;
    }

    @Override
    public void C() {
        super.C();
        if (this.field_5.o().doubleValue() != this.field_5.n() && this.field_5.o().doubleValue() != this.field_5.p()) {
            double d3 = this.field_5.o() / 16.0;
            Color color = Class1418.a(Class1371.b.field_15, (int)(255.0 * d3));
            Class970.c(this.d() + 2.0, this.field_8 - 5.0, this.e() - 4.0, 12.0, color);
            color = Class1418.a(Class1371.b.field_15, (int)(255.0 * (1.0 - d3)));
            Class970.c(this.d() + 2.0, this.field_6.c(), this.e() - 4.0, this.field_6.f(), color);
        }
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_3 && !this.x()) {
            this.field_4.c();
            this.field_5.c();
            this.field_3 = false;
        }
    }

    @Override
    public void i() {
        if (!this.field_3) {
            this.field_4.c();
            this.field_5.c();
        }
        this.field_3 = true;
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public double g() {
        return 68.75;
    }

    @Override
    public double h() {
        return 73.33333333333333;
    }
}

