/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;

public class Class556
extends Class489 {
    public Class228 field_0;
    public Class228 field_1;

    public Class556() {
        super(Class15.field_16);
        if (Class192.c() >= 23) {
            this.field_0 = this.a("func_187493_a", Class281.field_1, Boolean.TYPE, new Class[]{Class15.field_231, Class15.field_265, Class15.field_171, Class15.field_169, Class15.field_203, Boolean.TYPE, Long.TYPE});
            this.field_1 = this.a("func_187498_b", Class281.field_1, Boolean.TYPE, new Class[]{Class15.field_231, Class15.field_265, Class15.field_171, Class15.field_169, Class15.field_203, Boolean.TYPE, Long.TYPE});
        } else {
            this.field_0 = this.a("func_178267_a", Class281.field_1, Boolean.TYPE, new Class[]{Class15.field_231, Class15.field_265, Class15.field_171, Class15.field_169, Class15.field_203, Boolean.TYPE});
            this.field_1 = Class281.field_1 ? this.a("a", false, Boolean.TYPE, new Class[]{Class15.field_231, Class15.field_265, Class15.field_40, Class15.field_169, Class15.field_203, Boolean.TYPE}) : this.a("renderModelAmbientOcclusion", true, Boolean.TYPE, new Class[]{Class15.field_231, Class15.field_265, Class15.field_40, Class15.field_169, Class15.field_203, Boolean.TYPE});
        }
    }

    public boolean a(Object object, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, boolean bl, long l) {
        if (Class192.c() >= 23) {
            return this.field_1.h(object, object2, object3, object5, object6, object7, bl, l);
        }
        if (Class281.field_1) {
            return this.field_1.h(object, object2, object3, object4, object6, object7, bl);
        }
        return this.field_1.h(object, object2, object3, object4, object6, object7, bl);
    }
}

