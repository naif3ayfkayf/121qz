/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class998 {
    private final int field_0;

    public Class998(int n) {
        this.field_0 = n;
    }

    public Class998(String string) {
        this.field_0 = string.length() - (string.indexOf(".") + 1);
    }

    public double a(double d3) {
        return Double.valueOf(this.b(d3));
    }

    public double a(Double d3) {
        return this.a((double)d3);
    }

    public String b(double d3) {
        String string = String.valueOf(d3).replaceAll(",", ".");
        if (string.contains("E")) {
            return string;
        }
        if (string.contains(".")) {
            int n = Math.min(string.indexOf(46) + this.field_0 + 1, string.length());
            return string.substring(0, n);
        }
        return string;
    }

    public String b(Double d3) {
        return this.b((double)d3);
    }

    public int a() {
        return this.field_0;
    }
}

