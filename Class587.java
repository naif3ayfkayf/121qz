/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;
import manthe.Class938;

public class Class587
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    public final Class64 field_2;
    private Class228 field_3;
    private Class228 field_4;
    public Class228 field_5;
    public Class228 field_6;
    public Class64 field_7 = this.b("posX", true, Float.TYPE);
    public Class64 field_8 = this.b("posY", true, Float.TYPE);
    public Class64 field_9 = this.b("alpha", true, Float.TYPE);
    public Class64 field_10;

    public Class587() {
        super(Class15.field_17);
        if (Class192.c() == 13) {
            this.field_3 = this.a("drawStringWithShadow", true, Integer.TYPE, new Class[]{String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE});
            this.field_0 = this.a("drawString", true, Integer.TYPE, new Class[]{String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE});
        } else {
            this.field_4 = this.a("drawStringWithShadow", true, Integer.TYPE, new Class[]{String.class, Float.TYPE, Float.TYPE, Integer.TYPE});
            this.field_0 = this.a("func_78276_b", Class938.field_6.h(), Integer.TYPE, new Class[]{String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE});
        }
        this.field_2 = this.b("locationFontTexture", true, Class15.field_52);
        this.field_1 = this.a("getStringWidth", true, Integer.TYPE, new Class[]{String.class});
        this.field_5 = this.a("renderStringAtPos", true, Void.TYPE, new Class[]{String.class, Boolean.TYPE});
        this.field_6 = this.a("renderDefaultChar", true, Float.TYPE, new Class[]{Integer.TYPE, Boolean.TYPE});
        this.field_10 = this.b("boldStyle", true, Boolean.TYPE);
    }

    public float c(Object object) {
        return this.field_7.b(object);
    }

    public float b(Object object) {
        return this.field_8.b(object);
    }

    public void c(Object object, float f10) {
        this.field_7.a(object, f10);
    }

    public void a(Object object, float f10) {
        this.field_8.a(object, f10);
    }

    public void b(Object object, float f10) {
        this.field_9.a(object, f10);
    }

    public int a(Object object, String string, int n, int n6, int n10) {
        return this.field_3.o(object, string, n, n6, n10);
    }

    public int a(Object object, String string, float f10, float f11, int n) {
        return this.field_4.o(object, string, Float.valueOf(f10), Float.valueOf(f11), n);
    }

    public int b(Object object, String string, int n, int n6, int n10) {
        return this.field_0.o(object, string, n, n6, n10);
    }

    public int a(Object object, String string) {
        return this.field_1.o(object, string);
    }

    public int d(Object object) {
        return 10;
    }

    public Object a(Object object) {
        return this.field_2.f(object);
    }
}

