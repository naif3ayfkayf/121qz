/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class1006 {
    private String field_0 = null;
    private String field_1 = null;

    public Class1006(String string, String string2) {
        this.field_0 = string;
        this.field_1 = string2;
    }

    public Class1006(String string) {
        this.field_0 = string;
    }

    public boolean a(String string, String string2) {
        return this.field_0.equals(string) && (this.field_1 == null || this.field_1.equals(string2));
    }
}

