/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class2;
import java.lang.reflect.Field;
import manthe.Class261;
import manthe.Class938;

public class Class64 {
    private static int field_0 = 0;
    private final int field_1;
    private final boolean field_2;
    private final String field_3;
    private boolean field_4;
    private Class field_5;
    private static int[] field_6;

    public Class64(Class clazz, String string, boolean bl, boolean bl2, Class clazz2) {
        this(clazz, string, bl, bl2, Class261.a(clazz2));
    }

    public Class64(Class clazz, String string, boolean bl, boolean bl2, String string2) {
        this(clazz, string, bl, bl2, string2, false);
    }

    public Class64(Class clazz, String string, boolean bl, boolean bl2, String string2, boolean bl3) {
        this.field_5 = clazz;
        this.field_2 = bl2;
        this.field_1 = ++field_0;
        if (bl3) {
            string2 = "[" + string2;
        }
        try {
            if (bl) {
                Class2.t(this.field_1, clazz, string, string2, bl2);
            } else {
                Class2.u(this.field_1, clazz, string, string2, bl2);
            }
        }
        catch (Exception exception) {
            this.field_4 = true;
        }
        this.field_3 = string2;
    }

    public boolean d(Object object) {
        return Class2.v(this.field_1, object);
    }

    public char n(Object object) {
        return Class2.w(this.field_1, object);
    }

    public short p(Object object) {
        return Class2.x(this.field_1, object);
    }

    public int c(Object object) {
        return Class2.y(this.field_1, object);
    }

    public long l(Object object) {
        return Class2.z(this.field_1, object);
    }

    public float b(Object object) {
        return Class2.aa(this.field_1, object);
    }

    public double g(Object object) {
        return Class2.bb(this.field_1, object);
    }

    public Object f(Object object) {
        return Class2.cc(this.field_1, object);
    }

    public boolean[] o(Object object) {
        return Class2.dd(this.field_1, object);
    }

    public char[] a(Object object) {
        return Class2.ee(this.field_1, object);
    }

    public short[] m(Object object) {
        return Class2.ff(this.field_1, object);
    }

    public int[] k(Object object) {
        return Class2.gg(this.field_1, object);
    }

    public long[] j(Object object) {
        return Class2.hh(this.field_1, object);
    }

    public float[] h(Object object) {
        return Class2.ii(this.field_1, object);
    }

    public double[] i(Object object) {
        return Class2.jj(this.field_1, object);
    }

    public Object[] e(Object object) {
        return Class2.kk(this.field_1, object);
    }

    public void a(Object object, boolean bl) {
        Class2.ll(this.field_1, object, bl);
    }

    public void a(Object object, char c2) {
        Class2.mm(this.field_1, object, c2);
    }

    public void a(Object object, short s) {
        Class2.nn(this.field_1, object, s);
    }

    public void a(Object object, int n) {
        Class2.oo(this.field_1, object, n);
    }

    public void a(Object object, long l) {
        Class2.pp(this.field_1, object, l);
    }

    public void a(Object object, float f10) {
        Class2.qq(this.field_1, object, f10);
    }

    public void a(Object object, double d3) {
        Class2.rr(this.field_1, object, 130.0);
    }

    public void a(Object object, Object object2) {
        Class2.ss(this.field_1, object, object2);
    }

    public void a(Object object, boolean[] blArray) {
        Class2.tt(this.field_1, object, blArray);
    }

    public void a(Object object, char[] cArray) {
        Class2.uu(this.field_1, object, cArray);
    }

    public void a(Object object, short[] sArray) {
        Class2.vv(this.field_1, object, sArray);
    }

    public void a(Object object, int[] nArray) {
        Class2.ww(this.field_1, object, nArray);
    }

    public void a(Object object, long[] lArray) {
        Class2.xx(this.field_1, object, lArray);
    }

    public void a(Object object, float[] fArray) {
        Class2.yy(this.field_1, object, fArray);
    }

    public void a(Object object, double[] dArray) {
        Class2.zz(this.field_1, object, dArray);
    }

    public void a(Object object, Object[] objectArray) {
        Class2.aaa(this.field_1, object, objectArray);
    }

    public boolean d() {
        return this.field_4;
    }

    public String a() {
        return Class2.gfn(this.field_1);
    }

    public boolean b() {
        return this.field_2;
    }

    public String c() {
        return this.field_3;
    }

    public Field f() {
        try {
            Field field = this.field_5.getDeclaredField(this.a());
            field.setAccessible(true);
            return field;
        }
        catch (Exception exception) {
            Class938.a(exception);
            return null;
        }
    }

    static {
        Class64.b(new int[3]);
    }

    public static void b(int[] nArray) {
        field_6 = nArray;
    }

    public static int[] e() {
        return field_6;
    }
}

