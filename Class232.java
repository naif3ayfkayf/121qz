/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1147;
import manthe.Class1149;
import manthe.Class1153;
import manthe.Class1157;
import manthe.Class1158;
import manthe.Class1160;
import manthe.Class1162;
import manthe.Class1165;
import manthe.Class1173;
import manthe.Class1177;
import manthe.Class1179;
import manthe.Class1183;
import manthe.Class1191;
import manthe.Class15;
import manthe.Class192;
import manthe.Class227;

public class Class232
extends Class227 {
    private boolean field_0;
    private static String field_1;

    public Class232() {
        Class1179.b(Class15.field_4);
        Class1179.b(Class15.field_2);
        Class1179.b(Class15.field_64);
        Class1179.b(Class15.field_182);
        Class1179.b(Class15.field_272);
        Class1179.b(Class15.field_233);
        Class1179.b(Class15.field_277);
        Class1179.b(Class15.field_14);
        Class1179.b(Class15.field_40);
        if (Class192.c() > 13) {
            Class1179.b(Class15.field_264);
            Class1179.b(Class15.field_231);
            Class1179.b(Class15.field_169);
            Class1179.b(Class15.field_170);
            Class1179.b(Class15.field_205);
            Class1179.b(Class15.field_204);
            Class1179.b(Class15.field_16);
            Class1179.b(Class15.field_171);
            Class1179.b(Class15.field_203);
            Class1179.b(Class15.field_265);
        } else {
            Class1179.b(Class15.field_44);
            Class1179.b(Class15.field_267);
        }
        this.a.add(new Class1173());
        this.a.add(new Class1153());
        this.a.add(new Class1157());
        if (Class192.c() == 13) {
            this.a.add(new Class1149(Class15.field_167));
        } else {
            this.a.add(new Class1149(Class15.field_4));
        }
    }

    public void e() {
        if (Class192.c() == 13) {
            this.a.add(new Class1191());
            this.a.add(new Class1183());
        } else {
            this.a.add(new Class1165());
            this.a.add(new Class1162());
            this.a.add(new Class1147());
            this.a.add(new Class1158());
            this.a.add(new Class1160());
            this.a.add(new Class1177());
        }
        this.a();
        this.field_0 = true;
    }

    public boolean d() {
        return this.field_0;
    }

    public static void b(String string) {
        field_1 = string;
    }

    public static String c() {
        return field_1;
    }

    static {
        if (Class232.c() == null) {
            Class232.b("kQHkt");
        }
    }
}

