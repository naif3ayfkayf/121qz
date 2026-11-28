/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class15;
import manthe.Class318;
import manthe.Class424;
import manthe.Class428;
import manthe.Class456;
import manthe.Class938;

public class Class1125
extends Class1129 {
    public Class1125() {
        super(Class15.field_250, 0);
    }

    @Override
    public void a(Object object) {
        Class318 class318 = new Class318(object);
        if (Class938.field_6.t().field_31.u().booleanValue()) {
            Class424 class424 = class318.i();
            if (class424.e() || class424.i().e() || class318.j() == null) {
                return;
            }
            for (String string : class424.i().f()) {
                if (string.equals("display") || string.equals("Unbreakable") || string.equals("HideFlags") || string.equals("overrideMeta") || string.equals("AttributeModifiers")) continue;
                Class456 class456 = class424.i().b(string);
                class318.j().add("");
                if (class456.a(Class15.field_111)) {
                    Class428 class428 = new Class428(class456);
                    class318.j().add("\u00a79" + string);
                    for (String string2 : class428.f()) {
                        Class456 class4562 = class428.b(string2);
                        if (class4562.a(Class15.field_111) || class4562.a(Class15.field_110)) continue;
                        class318.j().add(string2 + ": " + class4562.toString());
                    }
                    continue;
                }
                class318.j().add(string + ": " + class456.toString());
            }
        }
    }
}

