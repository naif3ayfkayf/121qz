/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import java.util.Map;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class605
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    private final Class228 field_2;
    private final Class228 field_3;
    private final Class228 field_4;
    private final Class64 field_5;
    private final Class64 field_6 = this.b("maxDamage", true, Integer.TYPE);
    private Class228 field_7;
    private Class228 field_8;
    private Class64 field_9;

    public Class605() {
        super(Class15.field_27);
        this.field_0 = this.a("getUnlocalizedNameInefficiently", true, String.class, new Class[]{Class15.field_26});
        this.field_1 = this.a("getItemStackDisplayName", true, String.class, new Class[]{Class15.field_26});
        this.field_2 = this.b("getIdFromItem", true, Integer.TYPE, new Class[]{Class15.field_27});
        this.field_3 = this.b("getItemById", true, Class15.field_27, new Class[]{Integer.TYPE});
        if (Class192.c() == 13) {
            this.field_7 = this.a("getIconString", true, String.class, new Class[0]);
        } else {
            this.field_8 = this.b("getByNameOrId", true, Class15.field_27, new Class[]{String.class});
        }
        if (Class192.c() >= 23) {
            this.field_5 = this.a("REGISTRY", true, Class15.field_217);
            this.field_4 = this.a("getSubItems", true, Void.TYPE, new Class[]{Class15.field_273, Class15.field_228});
        } else {
            this.field_5 = this.a("itemRegistry", true, Class15.field_217);
            this.field_4 = this.a("getSubItems", true, Void.TYPE, new Class[]{Class15.field_27, Class15.field_273, List.class});
        }
        if (Class192.c() >= 15) {
            this.field_9 = this.a("BLOCK_TO_ITEM", true, Map.class);
        }
    }

    private Object method_0(String string) {
        return this.field_8.e(null, string);
    }

    private String method_1(Object object, Object object2) {
        return this.field_0.e(object, object2).toString();
    }

    private String method_2(Object object) {
        return this.field_7.e(object, new Object[0]).toString();
    }

    private String method_3(Object object, Object object2) {
        return this.field_1.e(object, object2).toString();
    }

    private int method_4(Object object) {
        return this.field_2.o(null, object);
    }

    private Object method_5(int n) {
        return this.field_3.e(null, n);
    }

    private Object method_6() {
        return this.field_5.f(null);
    }

    private void method_7(Object object, Object object2, Object object3, List list) {
        if (Class192.c() >= 23) {
            this.field_4.p(object, object3, list);
        } else {
            this.field_4.p(object, object2, object3, list);
        }
    }

    private Map method_8() {
        return (Map)this.field_9.f(null);
    }

    private int method_9(Object object) {
        return this.field_6.c(object);
    }

    static Object method_10(Class605 class605, String string) {
        return class605.method_0(string);
    }

    static int method_11(Class605 class605, Object object) {
        return class605.method_4(object);
    }

    static Object method_12(Class605 class605, int n) {
        return class605.method_5(n);
    }

    static Object method_13(Class605 class605) {
        return class605.method_6();
    }

    static String method_14(Class605 class605, Object object) {
        return class605.method_2(object);
    }

    static String method_15(Class605 class605, Object object, Object object2) {
        return class605.method_1(object, object2);
    }

    static String method_16(Class605 class605, Object object, Object object2) {
        return class605.method_3(object, object2);
    }

    static void method_17(Class605 class605, Object object, Object object2, Object object3, List list) {
        class605.method_7(object, object2, object3, list);
    }

    static Map method_18(Class605 class605) {
        return class605.method_8();
    }

    static int method_19(Class605 class605, Object object) {
        return class605.method_9(object);
    }
}

