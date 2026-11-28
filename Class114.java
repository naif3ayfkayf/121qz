/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashMap;
import manthe.Class281;
import manthe.Class336;
import manthe.Class925;
import manthe.Class938;
import manthe.Class972;

public class Class114 {
    static HashMap<Class925, Class972> field_0 = new HashMap();
    private static Class281[] field_1;

    private static void method_0(Class925 class925) {
        Class972 class972 = new Class972();
        class972.method_1(class925.field_0, class925.a());
        field_0.put(class925, class972);
    }

    public static void a(String string, int n) {
        Class925 class925 = new Class925(string, n);
        if (!field_0.containsKey(class925)) {
            Class114.method_0(class925);
        }
    }

    public static void a(String string, float f10, float f11, int n) {
        try {
            Class925 class925 = new Class925(string, n);
            Class114.a(string, n);
            int n6 = Class336.m().c(string);
            int n10 = Class336.m().b(string);
            field_0.get(class925).method_0(f10, f11, n6, n10);
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }

    static {
        Class114.b(new Class281[2]);
    }

    public static void b(Class281[] class281Array) {
        field_1 = class281Array;
    }

    public static Class281[] b() {
        return field_1;
    }
}

