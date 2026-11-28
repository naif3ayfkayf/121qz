/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Set;
import manthe.Class456;
import manthe.Class697;

public class Class428
extends Class456 {
    public Class428(Object object) {
        super(object);
    }

    public short a(String string) {
        return Class697.method_3(Class428.a.M().field_113, this.b, string);
    }

    public Set<String> f() {
        return Class697.method_4(Class428.a.M().field_113, this.b).keySet();
    }

    public Class456 b(String string) {
        return new Class428(Class697.method_5(Class428.a.M().field_113, this.b, string));
    }
}

