/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.common.collect.ImmutableMap;
import manthe.Class281;
import manthe.Class335;
import manthe.Class341;

public class Class303
extends Class281 {
    public Class303(Object object) {
        super(object);
    }

    public Class341 f() {
        return new Class341(Class303.a.M().field_48.b(this.b));
    }

    public Object a(Class335 class335) {
        ImmutableMap immutableMap = Class303.a.M().field_48.a(this.b);
        if (immutableMap.containsKey(class335.a())) {
            return immutableMap.get(class335.a());
        }
        return null;
    }
}

