/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class636
extends Class489 {
    private final Class228 field_0 = this.a("<init>", false, Void.TYPE, new Class[0]);
    private final Class64 field_1 = this.b("isCreativeMode", true, Boolean.TYPE);
    private final Class64 field_2 = this.b("disableDamage", true, Boolean.TYPE);
    private final Class64 field_3 = this.b("allowFlying", true, Boolean.TYPE);
    private final Class64 field_4 = this.b("allowEdit", true, Boolean.TYPE);
    private final Class64 field_5 = this.b("isFlying", true, Boolean.TYPE);
    private final Class228 field_6;
    private final Class228 field_7;
    private final Class228 field_8;
    private final Class228 field_9 = this.a("getWalkSpeed", true, Float.TYPE, new Class[0]);
    private static boolean field_10;

    public Class636() {
        super(Class15.field_103);
        this.field_8 = this.a("setPlayerWalkSpeed", true, Void.TYPE, new Class[]{Float.TYPE});
        this.field_7 = this.a("getFlySpeed", true, Float.TYPE, new Class[0]);
        this.field_6 = this.a("setFlySpeed", true, Void.TYPE, new Class[]{Float.TYPE});
    }

    private Object method_0() {
        return this.field_0.a(new Object[0]);
    }

    private boolean method_1(Object object) {
        return this.field_1.d(object);
    }

    private boolean method_2(Object object) {
        return this.field_2.d(object);
    }

    private boolean method_3(Object object) {
        return this.field_3.d(object);
    }

    private void method_4(Object object, boolean bl) {
        this.field_3.a(object, bl);
    }

    private boolean method_5(Object object) {
        return this.field_4.d(object);
    }

    private boolean method_6(Object object) {
        return this.field_5.d(object);
    }

    private void method_7(Object object, boolean bl) {
        this.field_5.a(object, bl);
    }

    private float method_8(Object object) {
        return this.field_9.f(object, new Object[0]);
    }

    private void method_9(Object object, float f10) {
        this.field_8.p(object, Float.valueOf(f10));
    }

    private float method_10(Object object) {
        return this.field_7.f(object, new Object[0]);
    }

    private void method_11(Object object, float f10) {
        this.field_6.p(object, Float.valueOf(f10));
    }

    static Object method_12(Class636 class636) {
        return class636.method_0();
    }

    static boolean method_13(Class636 class636, Object object) {
        return class636.method_1(object);
    }

    static boolean method_14(Class636 class636, Object object) {
        return class636.method_2(object);
    }

    static boolean method_15(Class636 class636, Object object) {
        return class636.method_3(object);
    }

    static void method_16(Class636 class636, Object object, boolean bl) {
        class636.method_4(object, bl);
    }

    static boolean method_17(Class636 class636, Object object) {
        return class636.method_5(object);
    }

    static boolean method_18(Class636 class636, Object object) {
        return class636.method_6(object);
    }

    static void method_19(Class636 class636, Object object, boolean bl) {
        class636.method_7(object, bl);
    }

    static float method_20(Class636 class636, Object object) {
        return class636.method_8(object);
    }

    static void method_21(Class636 class636, Object object, float f10) {
        class636.method_9(object, f10);
    }

    static float method_22(Class636 class636, Object object) {
        return class636.method_10(object);
    }

    static void method_23(Class636 class636, Object object, float f10) {
        class636.method_11(object, f10);
    }

    public static void b(boolean bl) {
        field_10 = bl;
    }

    public static boolean d() {
        return field_10;
    }

    public static boolean e() {
        boolean bl = Class636.d();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_24(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class636.e()) {
            Class636.b(true);
        }
    }
}

