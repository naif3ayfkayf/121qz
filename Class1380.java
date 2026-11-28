/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1316;
import manthe.Class248;
import manthe.Class250;

public abstract class Class1380
extends Class1297 {
    private Class1316 field_0;
    private static String field_1;

    public Class1380(Class1316 class1316) {
        this.field_0 = class1316;
    }

    public Class1316 l() {
        return this.field_0;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }

    @Override
    public void b(Class1217 class1217) {
        if (class1217.c().equals((Object)Class250.RIGHT_CLICK) && this.field_0 instanceof Class248) {
            ((Class248)((Object)this.field_0)).n();
            return;
        }
        super.b(class1217);
    }

    public static void b(String string) {
        field_1 = string;
    }

    public static String m() {
        return field_1;
    }

    static {
        if (Class1380.m() != null) {
            Class1380.b("AnaCTc");
        }
    }
}

