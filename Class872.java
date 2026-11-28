/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Objects;

public class Class872 {
    private final int field_0;
    private final int field_1;
    private final int field_2;
    private static String field_3;

    public Class872(int n, int n6, int n10) {
        this.field_0 = n;
        this.field_1 = n6;
        this.field_2 = n10;
    }

    public int d() {
        return this.field_0;
    }

    public int e() {
        return this.field_1;
    }

    public int c() {
        return this.field_2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        Class872 class872 = (Class872)object;
        return this.field_0 == class872.field_0 && this.field_1 == class872.field_1 && this.field_2 == class872.field_2;
    }

    public int hashCode() {
        return Objects.hash(this.field_0, this.field_1, this.field_2);
    }

    public static void b(String string) {
        field_3 = string;
    }

    public static String b() {
        return field_3;
    }

    static {
        if (Class872.b() != null) {
            Class872.b("sf1MAb");
        }
    }
}

