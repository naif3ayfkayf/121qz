/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class48;
import manthe.Class761;
import manthe.Class938;

public class Class779
extends Class761 {
    private Object field_0;
    private Object field_1;
    private int field_2;
    private int field_3;
    private int field_4;
    private boolean field_5;

    public Class779(Object object, Object object2, int n, int n6, int n10) {
        this.field_0 = object;
        this.field_1 = object2;
        this.field_2 = n;
        this.field_3 = n6;
        this.field_4 = n10;
    }

    public boolean isResult() {
        return this.field_5;
    }

    @Override
    public boolean fire() {
        Class938.field_6.H().b(Class48.class).a(this);
        if (this.d()) {
            this.field_5 = Class938.field_6.M().field_191.field_3.h(this.field_0, this.field_1, this.field_2, this.field_3, this.field_4, Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(1.0f));
        }
        return super.fire();
    }
}

