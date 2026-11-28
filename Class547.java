/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class547
extends Class489 {
    public Class228 field_0 = this.b("reverse", false, List.class, new Class[]{List.class});
    public Class228 field_1 = this.b("newArrayList", false, ArrayList.class, new Class[]{Iterable.class});

    public Class547() {
        super(Class15.field_282);
    }

    public List a(List list) {
        return (List)this.field_0.e(null, list);
    }

    public ArrayList a(Iterable iterable) {
        return (ArrayList)this.field_1.e(null, iterable);
    }
}

