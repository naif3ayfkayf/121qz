/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class193;
import manthe.Class303;
import manthe.Class473;
import manthe.Class48;
import manthe.Class761;
import manthe.Class938;

public class Class811
extends Class761 {
    private Object field_0;
    private Object field_1;
    private Object field_2;
    private Object field_3;
    private Object field_4;
    private Object field_5;
    private boolean field_6;
    private boolean field_7;

    public Class811(Object object, Object object2, Object object3, Object object4, Object object5, Object object6, boolean bl) {
        this.field_0 = object;
        this.field_1 = object2;
        this.field_2 = object3;
        this.field_3 = object4;
        this.field_4 = object5;
        this.field_5 = object6;
        this.field_6 = bl;
    }

    public boolean getResult() {
        return this.field_7;
    }

    @Override
    public boolean fire() {
        if (!Class938.field_6.H().a(Class48.class)) {
            return super.fire();
        }
        Class938.field_6.H().b(Class48.class).a(this);
        if (this.d()) {
            try {
                long l = Class192.c() >= 23 ? Class193.a(new Class473(this.field_4)) : 0L;
                this.field_7 = Class938.field_6.M().field_190.a(this.field_0, this.field_1, this.field_2, new Class303(this.field_3).f().a(), this.field_3, this.field_4, this.field_5, this.field_6, l);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return super.fire();
    }
}

