/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashMap;
import manthe.Class198;
import manthe.Class244;
import manthe.Class424;
import manthe.Class455;
import manthe.Class938;

public class Class177 {
    static HashMap<Class198, Class244> field_0 = new HashMap();
    private static String[] field_1;

    private static void method_0(Class424 class424, Class198 class198) {
        Class244 class244 = new Class244();
        Class244.method_2(class244, class424);
        field_0.put(class198, class244);
    }

    public static void a(int n, int n6) {
        Class198 class198 = new Class198(n, n6);
        if (!field_0.containsKey(class198)) {
            Class455 class455 = Class455.a(n);
            if (class455.e()) {
                return;
            }
            Class424 class424 = Class424.a(class455);
            class424.a(n6);
            Class177.method_0(class424, class198);
        }
    }

    public static void a(Class424 class424, float f10, float f11, int n, int n6, float f12) {
        try {
            Class455 class455 = class424.k();
            Class198 class198 = new Class198(class455.h(), class424.m());
            Class177.a(class455.h(), class424.m());
            field_0.get(class198).method_0(f10, f11, n, n6, f12);
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }

    public static void a(int n, int n6, float f10, float f11, int n10, int n11) {
        Class198 class198 = new Class198(n, n6);
        if (!field_0.containsKey(class198)) {
            Class424 class424 = Class424.a(Class455.a(n));
            class424.a(n6);
            Class177.a(class424, f10, f11, n10, n11, 1.0f);
        } else {
            field_0.get(class198).method_0(f10, f11, n10, n11, 1.0f);
        }
    }

    public static void a(int n, float f10, float f11, int n6, int n10) {
        Class177.a(n, 0, f10, f11, n6, n10);
    }

    static {
        Class177.b(new String[4]);
    }

    public static void b(String[] stringArray) {
        field_1 = stringArray;
    }

    public static String[] b() {
        return field_1;
    }
}

