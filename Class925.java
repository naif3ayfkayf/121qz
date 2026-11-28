/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Objects;

class Class925 {
    String field_0;
    int field_1;

    public Class925(String string, int n) {
        this.field_0 = string;
        this.field_1 = n;
    }

    public String b() {
        return this.field_0;
    }

    public int a() {
        return this.field_1;
    }

    public boolean equals(Object object) {
        if (!(object instanceof Class925)) {
            return false;
        }
        return ((Class925)object).b().equals(this.b()) && ((Class925)object).a() == this.a();
    }

    public int hashCode() {
        return Objects.hash(this.b(), this.a());
    }
}

