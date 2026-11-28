/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Objects;
import manthe.Class1267;
import manthe.Class455;

class Class1186 {
    int field_0;
    int field_1;
    private boolean field_2;

    private Class1186(int n, int n6) {
        this.field_0 = n;
        this.field_1 = n6;
        this.field_2 = n == 0 || Class455.a(n).e();
    }

    boolean method_0() {
        return this.field_2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        Class1186 class1186 = (Class1186)object;
        return this.field_0 == class1186.field_0 && this.field_1 == class1186.field_1;
    }

    public int hashCode() {
        return Objects.hash(this.field_0, this.field_1);
    }

    public String toString() {
        return "BlockData{id=" + this.field_0 + ", meta=" + this.field_1 + '}';
    }

    Class1186(int n, int n6, Class1267 class1267) {
        this(n, n6);
    }
}

