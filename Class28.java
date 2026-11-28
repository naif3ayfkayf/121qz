/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class28 {
    long field_0;
    private static String field_1;

    public Class28() {
        this.d();
    }

    public long c() {
        return System.currentTimeMillis() - this.field_0;
    }

    public boolean a(long l) {
        return this.c() >= l;
    }

    public void d() {
        this.field_0 = System.currentTimeMillis();
    }

    public void b(long l) {
        this.field_0 = System.currentTimeMillis() + l;
    }

    public long a() {
        return this.field_0;
    }

    public static void b(String string) {
        field_1 = string;
    }

    public static String b() {
        return field_1;
    }

    static {
        if (Class28.b() != null) {
            Class28.b("a0RAtb");
        }
    }
}

