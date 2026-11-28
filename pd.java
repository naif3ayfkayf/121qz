/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class pd {
    public int d;
    public int c;
    public int a;
    public int e;
    private static String[] b;

    public pd(int n, int n6, int n10, int n11) {
        this.d = n;
        this.c = n6;
        this.a = n10;
        this.e = n11;
    }

    public void a(int n, int n6, int n10, int n11) {
        this.d = n;
        this.c = n6;
        this.a = n10;
        this.e = n11;
    }

    public boolean equals(Object object) {
        if (!(object instanceof pd)) {
            return false;
        }
        pd pd2 = (pd)object;
        return this.d == pd2.d && this.c == pd2.c && this.a == pd2.a && this.e == pd2.e;
    }

    public int hashCode() {
        int n = this.c + this.a;
        int n6 = this.e + this.d;
        int n10 = n * (n + 1) / 2 + this.c;
        int n11 = n6 * (n6 + 1) / 2 + this.d;
        int n12 = n10 + n11;
        return n12 * (n12 + 1) / 2 + n11;
    }

    public static void b(String[] stringArray) {
        b = stringArray;
    }

    public static String[] b() {
        return b;
    }

    static {
        if (pd.b() == null) {
            pd.b(new String[2]);
        }
    }
}

