/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1179;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class270;
import manthe.Class727;
import manthe.Class743;
import manthe.Class745;
import manthe.Class938;

public class Class1173
extends Class1179 {
    public Class1173() {
        super(Class15.field_2);
    }

    private void method_0() {
        Class228 class228 = Class938.field_6.M().field_7.field_68;
        String string = Class192.c() >= 23 ? "$2, $3, $4" : "$1, $2, $3";
        String string2 = Class192.c() >= 23 ? "$2 = $event.getX();\n $3 = $event.getY();\n $4 = $event.getZ();" : "$1 = $event.getX();\n $2 = $event.getY();\n $3 = $event.getZ();";
        Class270 class270 = new Class270(class228, Class727.class);
        class270.b(string);
        class270.c(string2);
        class270.a(Class15.field_4);
        this.a(class270);
        class270 = new Class270(class228, Class743.class);
        class270.a(false);
        class270.b(string);
        class270.a(Class15.field_4);
        this.a(class270);
    }

    private void method_1() {
    }

    private void method_2() {
        Class228 class228 = Class938.field_6.M().field_7.field_67;
        this.a(class228, Class745.class, "$0, $1");
    }

    @Override
    public void c() {
        this.method_0();
        this.method_2();
    }
}

