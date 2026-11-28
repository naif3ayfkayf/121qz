/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public final class Class956
extends Enum<Class956> {
    public final static Class956 INFO = new Class956("Info", -1);
    public final static Class956 WARNING = new Class956("Warning", -1277652);
    public final static Class956 ALERT = new Class956("Alert", -380360);
    private String field_0;
    private String field_1;
    private int field_2;
    private final static Class956[] b;
    private static String[] field_3;

    public static Class956[] values() {
        return (Class956[])b.clone();
    }

    public static Class956 valueOf(String string) {
        return Enum.valueOf(Class956.class, string);
    }

    private Class956(String string2, int n6) {
        this.field_0 = string2;
        this.field_2 = n6;
        this.field_1 = "noti_" + string2.toLowerCase();
    }

    public String d() {
        return this.field_0;
    }

    public int a() {
        return this.field_2;
    }

    public String c() {
        return this.field_1;
    }

    static {
        Class956.b(null);
        b = new Class956[]{INFO, WARNING, ALERT};
    }

    public static void b(String[] stringArray) {
        field_3 = stringArray;
    }

    public static String[] b() {
        return field_3;
    }
}

