/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class281;
import manthe.Class341;
import manthe.Class644;

public class Class357
extends Class281 {
    private static Class341 field_0;
    private static Class341 field_1;
    private static Class341 field_2;

    public Class357(Object object) {
        super(object);
    }

    public static Class341 f() {
        if (field_0 == null) {
            field_0 = new Class341(Class644.method_3(Class357.a.M().field_54));
        }
        return field_0;
    }

    public static Class341 h() {
        if (field_1 == null) {
            field_1 = new Class341(Class644.method_4(Class357.a.M().field_54));
        }
        return field_1;
    }

    public static Class341 g() {
        if (field_2 == null) {
            field_2 = new Class341(Class644.method_5(Class357.a.M().field_54));
        }
        return field_2;
    }
}

