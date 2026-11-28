/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1179;
import manthe.Class15;
import manthe.Class228;
import manthe.Class270;
import manthe.Class731;
import manthe.Class774;
import manthe.Class938;

public class Class1153
extends Class1179 {
    public Class1153() {
        super(Class15.field_68);
    }

    private void method_0() {
        Class270 class270;
        Class228 class228 = Class938.field_6.M().field_75.field_5;
        Class228 class2282 = Class938.field_6.M().field_75.field_6;
        if (!class228.a()) {
            class270 = new Class270(class228, Class731.class);
            class270.b("$0, $2");
            class270.c("$2 = (" + Class15.field_64.getName() + ") $event.getPacketInstance();");
            this.a(class270);
        }
        class270 = new Class270(class2282, Class774.class);
        class270.b("$0, $1");
        class270.c("$1 = (" + Class15.field_64.getName() + ") $event.getPacketInstance();");
        this.a(class270);
    }

    @Override
    public void c() {
        this.method_0();
    }
}

