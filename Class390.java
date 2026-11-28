/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Collection;
import manthe.Class192;
import manthe.Class350;
import manthe.Class378;
import manthe.Class402;
import manthe.Class404;
import manthe.Class422;
import manthe.Class424;
import manthe.Class441;
import manthe.Class490;
import manthe.Class492;
import manthe.Class498;
import manthe.Class507;
import manthe.Class646;

public class Class390
extends Class404 {
    private static int[] field_0;

    public Class390(Object object) {
        super(object);
    }

    public static Class350 aI() {
        return new Class350(Class646.method_36(Class390.a.M().field_12));
    }

    public static Class390 b(Class498 class498) {
        return new Class390(Class646.method_37(Class390.a.M().field_12, class498.a()));
    }

    public float az() {
        return Class646.method_38(Class390.a.M().field_12, this.b);
    }

    public void aC() {
        Class646.method_39(Class390.a.M().field_12, this.b);
    }

    public float aD() {
        return Class646.method_40(Class390.a.M().field_12, this.b);
    }

    public float aR() {
        return Class390.a.M().field_12.x(this.b);
    }

    public int aK() {
        return Class646.method_41(Class390.a.M().field_12, this.b);
    }

    public int aN() {
        return Class646.method_42(Class390.a.M().field_12, this.b);
    }

    public void e(int n) {
        Class646.method_43(Class390.a.M().field_12, this.b, n);
    }

    public Class490 m(float f10) {
        return new Class490(Class390.a.M().field_12.d(this.b, f10));
    }

    public Class490 o(float f10) {
        return new Class490(Class390.a.M().field_12.g(this.b, f10));
    }

    public boolean c(Class404 class404) {
        return Class390.a.M().field_12.f(this.b, class404.a());
    }

    public Class507 a(double d3, float f10) {
        return new Class507(Class390.a.M().field_12.a(this.b, d3, f10));
    }

    public boolean a(Class441 class441) {
        return Class646.method_44(Class390.a.M().field_12, this.b, class441.a());
    }

    public Class422 b(Class441 class441) {
        return new Class422(Class646.method_45(Class390.a.M().field_12, this.b, class441.a()));
    }

    public void aE() {
    }

    public float ay() {
        return Class646.method_46(Class390.a.M().field_12, this.b);
    }

    public void k(float f10) {
        Class646.method_47(Class390.a.M().field_12, this.b, f10);
    }

    public float aF() {
        return Class646.method_48(Class390.a.M().field_12, this.b);
    }

    public void n(float f10) {
        Class646.method_49(Class390.a.M().field_12, this.b, f10);
    }

    public Class424 aG() {
        return new Class424(Class646.method_50(Class390.a.M().field_12, this.b));
    }

    public void aO() {
        if (Class192.c() >= 23) {
            Class646.method_51(Class390.a.M().field_12, this.b, Class492.f().a());
            return;
        }
        Class646.method_52(Class390.a.M().field_12, this.b);
    }

    public Class402 a(Class378 class378) {
        return new Class402(Class646.method_53(Class390.a.M().field_12, this.b, class378.a()));
    }

    public Object aw() {
        return Class646.method_54(Class390.a.M().field_12, this.b);
    }

    public float aP() {
        return Class646.method_55(Class390.a.M().field_12, this.b);
    }

    public void r(float f10) {
        Class646.method_56(Class390.a.M().field_12, this.b, f10);
    }

    public float av() {
        return Class390.a.M().field_12.s(this.b);
    }

    public float ax() {
        return Class390.a.M().field_12.b(this.b);
    }

    public void a(Class422 class422) {
        Class646.method_57(Class390.a.M().field_12, this.b, class422.a());
    }

    public void f(int n) {
        if (Class192.c() >= 23) {
            Class646.method_58(Class390.a.M().field_12, this.b, Class441.a(n).a());
            return;
        }
        Class646.method_59(Class390.a.M().field_12, this.b, n);
    }

    public boolean aM() {
        return Class646.method_60(Class390.a.M().field_12, this.b);
    }

    public boolean aQ() {
        return Class646.method_61(Class390.a.M().field_12, this.b);
    }

    public float at() {
        return Class646.method_62(Class390.a.M().field_12, this.b);
    }

    public float aA() {
        return Class646.method_63(Class390.a.M().field_12, this.b);
    }

    public void l(float f10) {
        Class646.method_64(Class390.a.M().field_12, this.b, f10);
    }

    public float aL() {
        return Class646.method_65(Class390.a.M().field_12, this.b);
    }

    public void p(float f10) {
        Class646.method_66(Class390.a.M().field_12, this.b, f10);
    }

    public float au() {
        return Class646.method_67(Class390.a.M().field_12, this.b);
    }

    public void q(float f10) {
        Class646.method_68(Class390.a.M().field_12, this.b, f10);
    }

    public float aH() {
        return Class646.method_69(Class390.a.M().field_12, this.b);
    }

    public Collection aJ() {
        return (Collection)Class646.method_70(Class390.a.M().field_12, this.b);
    }

    public static void a(int[] nArray) {
        field_0 = nArray;
    }

    public static int[] aB() {
        return field_0;
    }

    static {
        if (Class390.aB() == null) {
            Class390.a(new int[4]);
        }
    }
}

