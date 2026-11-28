/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Objects;

class oS {
    String a;
    int b;

    public oS(String string, int n) {
        this.a = string;
        this.b = n;
    }

    public String b() {
        return this.a;
    }

    public int a() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (!(object instanceof oS)) {
            return false;
        }
        return ((oS)object).b().equals(this.b()) && ((oS)object).a() == this.a();
    }

    public int hashCode() {
        return Objects.hash(this.b(), this.a());
    }
}

