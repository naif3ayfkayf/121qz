/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class303;
import manthe.Class328;
import manthe.Class335;
import manthe.Class341;
import manthe.Class473;
import manthe.Class498;
import manthe.Class509;
import manthe.Class562;

public class Class292
extends Class341 {
    public Class292(Object object) {
        super(object);
    }

    public boolean b(Class498 class498, int n, int n6, int n10) {
        if (Class192.c() == 13) {
            return true;
        }
        Class473 class473 = Class473.a(n, n6, n10);
        Class303 class303 = class498.a(class473);
        Class303 class3032 = new Class303(Class292.a.M().field_47.a(this.b, class303.a(), class498.a(), class473.a()));
        Object object = class3032.a(Class292.i());
        if (object != null) {
            return object.toString().equals("foot");
        }
        return true;
    }

    public Class509 c(Class498 class498, int n, int n6, int n10) {
        Class473 class473 = Class473.a(n, n6, n10);
        Class303 class303 = class498.a(class473);
        Class303 class3032 = new Class303(Class292.a.M().field_47.a(this.b, class303.a(), class498.a(), class473.a()));
        Object object = class3032.a(Class328.i());
        return new Class509(object);
    }

    public static Class335 i() {
        return new Class335(Class562.method_1(Class292.a.M().field_196));
    }
}

