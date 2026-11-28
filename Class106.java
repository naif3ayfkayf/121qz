/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import manthe.Class66;

public class Class106
implements Class66 {
    public static Class106 field_0 = new Class106("None", -2914273);
    public static Class106 field_1 = new Class106("Combat", "Combat advantage modules", -2745594);
    public static Class106 field_2 = new Class106("Utility", -14970556);
    public static Class106 field_3 = new Class106("Render", "All kinds of visual goodies", -7926107);
    public static Class106 field_4 = new Class106("Blatant", "Modules which are typically used for blatant cheaters", -2419323);
    public static Class106 field_5 = new Class106("World", -12170992);
    public static Class106 field_6 = new Class106("Minigames", -666558);
    public static Class106 field_7 = new Class106("Favorite", 0);
    private static List<Class106> field_8 = new ArrayList<Class106>();
    private final String field_9;
    private final String field_10;
    private final int field_11;

    private Class106(String string, String string2, int n) {
        this.field_9 = string;
        this.field_10 = string2;
        this.field_11 = n;
    }

    private Class106(String string, int n) {
        this(string, "", n);
    }

    public static List<Class106> b() {
        return field_8;
    }

    public static void a() {
        field_8.clear();
        field_8 = null;
        field_0 = null;
        field_1 = null;
        field_2 = null;
        field_3 = null;
        field_4 = null;
        field_5 = null;
        field_7 = null;
    }

    @Override
    public String H() {
        return this.field_9;
    }

    public String toString() {
        return this.field_9;
    }

    public int c() {
        return this.field_11;
    }

    public String d() {
        return this.field_10;
    }

    static {
        field_8.add(field_7);
        field_8.add(field_1);
        field_8.add(field_4);
        field_8.add(field_3);
        field_8.add(field_2);
        field_8.add(field_5);
        field_8.add(field_6);
        field_8.add(field_0);
    }
}

