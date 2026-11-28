/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public abstract class Class407<T> {
    private long field_0 = Long.MAX_VALUE;
    private boolean field_1;
    private long field_2;
    private static String[] field_3;

    public Class407(double d3) {
        this.field_2 = (long)(d3 * 1000.0);
    }

    public abstract T f();

    public void g() {
        this.field_0 = System.currentTimeMillis();
        this.field_1 = false;
    }

    public void b() {
        this.field_0 = System.currentTimeMillis();
        this.field_1 = true;
    }

    public void c() {
        double d3 = this.l();
        if (d3 == 0.0) {
            this.g();
            return;
        }
        if (d3 == 100.0) {
            this.b();
            return;
        }
        if (this.field_1) {
            this.field_1 = false;
            return;
        }
        this.field_1 = true;
    }

    public void m() {
        this.field_0 = 0L;
        this.field_1 = false;
    }

    public void e() {
        this.field_0 = 0L;
        this.field_1 = true;
    }

    public double l() {
        long l = System.currentTimeMillis() - this.field_0;
        double d3 = Math.min((double)l / (double)this.field_2 * 100.0, 100.0);
        if (d3 < 0.0) {
            d3 = 0.0;
        }
        if (this.field_1) {
            return 100.0 - d3;
        }
        return d3;
    }

    public boolean d() {
        double d3 = this.l();
        return d3 != 0.0 && d3 != 100.0;
    }

    public boolean j() {
        return this.l() == 100.0;
    }

    public boolean k() {
        return !this.field_1 && this.l() != 0.0;
    }

    public boolean a() {
        return this.field_1;
    }

    public long h() {
        return this.field_2;
    }

    public static void b(String[] stringArray) {
        field_3 = stringArray;
    }

    public static String[] i() {
        return field_3;
    }

    static {
        if (Class407.i() == null) {
            Class407.b(new String[3]);
        }
    }
}

