/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.UUID;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class630
extends Class489 {
    private final Class228 field_0 = this.a("getModifier", true, Class15.field_78, new Class[]{UUID.class});
    private final Class228 field_1 = this.a("applyModifier", true, Void.TYPE, new Class[]{Class15.field_78});
    private final Class228 field_2 = this.a("getAttributeValue", true, Double.TYPE, new Class[0]);
    private static String[] field_3;

    public Class630() {
        super(Class15.field_77);
    }

    private Object method_0(Object object, UUID uUID) {
        return this.field_0.e(object, uUID);
    }

    private void method_1(Object object, Object object2) {
        this.field_1.p(object, object2);
    }

    private double method_2(Object object) {
        return this.field_2.m(object, new Object[0]);
    }

    static Object method_3(Class630 class630, Object object, UUID uUID) {
        return class630.method_0(object, uUID);
    }

    static void method_4(Class630 class630, Object object, Object object2) {
        class630.method_1(object, object2);
    }

    static double method_5(Class630 class630, Object object) {
        return class630.method_2(object);
    }

    public static void b(String[] stringArray) {
        field_3 = stringArray;
    }

    public static String[] d() {
        return field_3;
    }

    static {
        if (Class630.d() != null) {
            Class630.b(new String[1]);
        }
    }
}

