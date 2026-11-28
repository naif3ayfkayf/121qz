/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class958 {
    public static Class958 field_0 = Class958.method_0("mojang", "Mojang");
    public static Class958 field_1 = Class958.method_0("thealtening", "TheAltening");
    private String field_2;
    private String field_3;

    static Class958 method_0(String string, String string2) {
        return new Class958(string, string2);
    }

    private Class958(String string, String string2) {
        this.field_2 = string;
        this.field_3 = string2;
    }

    public String a() {
        return this.field_2;
    }

    public String b() {
        return this.field_3;
    }
}

