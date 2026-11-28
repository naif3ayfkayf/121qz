/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class228;
import manthe.Class281;

public class Class270 {
    static int field_0 = 0;
    private final Class228 field_1;
    private final Class field_2;
    private boolean field_3 = true;
    private String field_4 = null;
    private String field_5 = "";
    private String field_6;
    private String field_7;
    private Class field_8;
    private static Class281[] field_9;

    public Class270(Class228 class228, Class clazz) {
        this.field_1 = class228;
        this.field_2 = clazz;
    }

    public String b() {
        String string;
        String string2 = "event" + ++field_0;
        String string3 = "res" + string2;
        String string4 = this.field_2.getName() + " " + string2 + " = new " + this.field_2.getName() + "(" + (this.field_4 == null ? "" : this.field_4) + ");\n";
        String string5 = string = "boolean " + string3 + " = " + string2 + ".fire();";
        string5 = string5 + "if(" + string3 + ") { return " + this.field_5.replace("$event", string2) + "; } ";
        if (this.field_7 != null) {
            string5 = "if (" + this.field_7 + ") { " + string5 + " }";
        }
        string4 = string4 + string5;
        if (this.field_6 != null) {
            string4 = string4 + this.field_6.replace("$event", string2);
        }
        if (this.field_8 != null) {
            string4 = "if($0 instanceof " + this.field_8.getName() + ") { " + string4 + " }";
        }
        string4 = "{ " + string4 + " }";
        return string4;
    }

    public void b(String string) {
        this.field_4 = string;
    }

    public void a(String string) {
        this.field_5 = string;
    }

    public void c(String string) {
        this.field_6 = string;
    }

    public boolean c() {
        return this.field_3;
    }

    public void a(boolean bl) {
        this.field_3 = bl;
    }

    public Class e() {
        return this.field_2;
    }

    public Class228 a() {
        return this.field_1;
    }

    public void a(Class clazz) {
        this.field_8 = clazz;
    }

    public void d(String string) {
        this.field_7 = string;
    }

    static {
        Class270.b(new Class281[3]);
    }

    public static void b(Class281[] class281Array) {
        field_9 = class281Array;
    }

    public static Class281[] d() {
        return field_9;
    }
}

