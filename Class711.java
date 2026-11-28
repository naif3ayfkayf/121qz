/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class711
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    private Class64 field_2;
    private Class228 field_3;
    private Class228 field_4;
    private Class228 field_5;
    private static String field_6;

    public Class711() {
        super(Class15.field_66);
        if (Class192.c() >= 23) {
            this.field_4 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_65, Integer.TYPE, Integer.TYPE});
            this.field_2 = this.b("potion", true, Class15.field_65);
        } else {
            this.field_3 = this.a("<init>", false, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
            this.field_5 = this.a("getPotionID", true, Integer.TYPE, new Class[0]);
        }
        this.field_0 = this.a("getAmplifier", true, Integer.TYPE, new Class[0]);
        this.field_1 = this.a("getDuration", true, Integer.TYPE, new Class[0]);
    }

    private int method_0(Object object) {
        return this.field_0.o(object, new Object[0]);
    }

    private Object method_1(int n, int n6, int n10) {
        return this.field_3.a(new Object[]{n, n6, n10});
    }

    private int method_2(Object object) {
        return this.field_5.o(object, new Object[0]);
    }

    private int method_3(Object object) {
        return this.field_1.o(object, new Object[0]);
    }

    public Object a(Object object, int n, int n6) {
        return this.field_4.a(new Object[]{object, n, n6});
    }

    private Object method_4(Object object) {
        return this.field_2.f(object);
    }

    static Object method_5(Class711 class711, int n, int n6, int n10) {
        return class711.method_1(n, n6, n10);
    }

    static int method_6(Class711 class711, Object object) {
        return class711.method_0(object);
    }

    static Object method_7(Class711 class711, Object object) {
        return class711.method_4(object);
    }

    static int method_8(Class711 class711, Object object) {
        return class711.method_2(object);
    }

    static int method_9(Class711 class711, Object object) {
        return class711.method_3(object);
    }

    public static void b(String string) {
        field_6 = string;
    }

    public static String d() {
        return field_6;
    }

    static {
        if (Class711.d() == null) {
            Class711.b("uLvNVc");
        }
    }
}

