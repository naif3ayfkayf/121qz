/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class951 {
    private double field_0;
    private double field_1;

    public Class951(double d3, double d4) {
        this.field_0 = d3;
        this.field_1 = d4;
    }

    public double b() {
        return this.field_1;
    }

    public double a() {
        return this.field_0;
    }

    public String toString() {
        return String.format("[%s, %s]", this.field_0, this.field_1);
    }
}

