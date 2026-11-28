/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class674
extends Class489 {
    private Class228 field_0;
    private Class228 field_1;

    public Class674() {
        super(Class15.field_188);
        if (Class192.c() > 13) {
            this.field_1 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_2, Class15.field_172});
        } else {
            this.field_0 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_2, Integer.TYPE});
        }
    }

    public Object a(Object object, int n) {
        return this.field_0.a(new Object[]{object, n});
    }

    public Object a(Object object, Object object2) {
        return this.field_1.a(new Object[]{object, object2});
    }
}

