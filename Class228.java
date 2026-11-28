/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class2;
import java.lang.reflect.Method;
import manthe.Class261;
import manthe.Class938;

public class Class228 {
    private static int field_0 = 0;
    private final int field_1;
    private final Class field_2;
    private final boolean field_3;
    private String field_4;
    private boolean field_5;
    private Class[] field_6;

    public Class228(Class clazz, String string, boolean bl, boolean bl2, Class clazz2, Class ... classArray) {
        this.field_6 = classArray;
        this.field_3 = bl2;
        this.field_1 = ++field_0;
        this.field_2 = clazz;
        try {
            this.field_4 = Class261.a(clazz2, classArray);
            if (bl) {
                Class2.a(this.field_1, clazz, string, this.field_4, bl2);
            } else {
                Class2.b(this.field_1, clazz, string, this.field_4, bl2);
            }
        }
        catch (Exception exception) {
            this.field_5 = true;
        }
    }

    public Class228(Class clazz, String string, boolean bl, boolean bl2, String string2) {
        this.field_6 = new Class[0];
        this.field_3 = bl2;
        this.field_1 = ++field_0;
        this.field_2 = clazz;
        try {
            this.field_4 = "()" + string2;
            if (bl) {
                Class2.a(this.field_1, clazz, string, string2, bl2);
            } else {
                Class2.b(this.field_1, clazz, string, string2, bl2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void p(Object object, Object ... objectArray) {
        Class2.c(this.field_1, object, objectArray);
    }

    public boolean h(Object object, Object ... objectArray) {
        return Class2.d(this.field_1, object, objectArray);
    }

    public char s(Object object, Object ... objectArray) {
        return Class2.e(this.field_1, object, objectArray);
    }

    public short b(Object object, Object ... objectArray) {
        return Class2.f(this.field_1, object, objectArray);
    }

    public int o(Object object, Object ... objectArray) {
        return Class2.g(this.field_1, object, objectArray);
    }

    public long l(Object object, Object ... objectArray) {
        return Class2.h(this.field_1, object, objectArray);
    }

    public float f(Object object, Object ... objectArray) {
        return Class2.i(this.field_1, object, objectArray);
    }

    public double m(Object object, Object ... objectArray) {
        return Class2.j(this.field_1, object, objectArray);
    }

    public byte k(Object object, Object ... objectArray) {
        return Class2.ddd(this.field_1, object, objectArray);
    }

    public Object e(Object object, Object ... objectArray) {
        return Class2.k(this.field_1, object, objectArray);
    }

    public boolean[] q(Object object, Object ... objectArray) {
        return Class2.l(this.field_1, object, objectArray);
    }

    public char[] d(Object object, Object ... objectArray) {
        return Class2.m(this.field_1, object, objectArray);
    }

    public short[] r(Object object, Object ... objectArray) {
        return Class2.n(this.field_1, object, objectArray);
    }

    public int[] j(Object object, Object ... objectArray) {
        return Class2.o(this.field_1, object, objectArray);
    }

    public long[] c(Object object, Object ... objectArray) {
        return Class2.p(this.field_1, object, objectArray);
    }

    public float[] n(Object object, Object ... objectArray) {
        return Class2.q(this.field_1, object, objectArray);
    }

    public double[] i(Object object, Object ... objectArray) {
        return Class2.r(this.field_1, object, objectArray);
    }

    public Object[] g(Object object, Object ... objectArray) {
        return Class2.s(this.field_1, object, objectArray);
    }

    public void a(Object object, Object ... objectArray) {
        Class2.bbb(this.field_1, object, objectArray);
    }

    public Object a(Object ... objectArray) {
        return Class2.ccc(this.field_1, this.field_2, objectArray);
    }

    public boolean a() {
        return this.field_5;
    }

    public String d() {
        return Class2.gmn(this.field_1);
    }

    public String b() {
        return this.field_4;
    }

    public boolean c() {
        return this.field_3;
    }

    public Method e() {
        try {
            return this.field_2.getDeclaredMethod(this.d(), this.field_6);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            Class938.a(noSuchMethodException);
            return null;
        }
    }
}

