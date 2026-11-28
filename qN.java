/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class qN {
    private final int a;

    public qN(int n) {
        this.a = n;
    }

    public qN(String string) {
        this.a = string.length() - (string.indexOf(".") + 1);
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
            int n = Math.min(string.indexOf(46) + this.a + 1, string.length());
            return string.substring(0, n);
        }
        return string;
    }

    public String b(Double d3) {
        return this.b((double)d3);
    }

    public int a() {
        return this.a;
    }
}

