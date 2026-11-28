/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Collection;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class646
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private final Class64 field_2;
    private final Class64 field_3;
    private final Class64 field_4;
    private final Class64 field_5;
    private final Class64 field_6;
    private final Class64 field_7;
    private final Class64 field_8;
    private final Class64 field_9 = this.b("prevRenderYawOffset", true, Float.TYPE);
    private final Class64 field_10 = this.b("prevRotationYawHead", true, Float.TYPE);
    private final Class64 field_11;
    private final Class64 field_12;
    private final Class64 field_13;
    private final Class64 field_14;
    private final Class228 field_15;
    private final Class228 field_16;
    private final Class228 field_17;
    private final Class228 field_18;
    private final Class228 field_19;
    private final Class228 field_20;
    private final Class228 field_21;
    private final Class228 field_22;
    private final Class228 field_23;
    private final Class228 field_24;
    private final Class228 field_25;
    private final Class228 field_26;
    private final Class228 field_27;
    private final Class228 field_28;
    private final Class228 field_29;
    private final Class228 field_30;
    private final Class228 field_31;
    private final Class228 field_32;
    private final Class228 field_33;
    private final Class228 field_34;
    private Class228 field_35;

    public Class646() {
        super(Class15.field_15);
        this.field_0 = this.b("moveForward", true, Float.TYPE);
        this.field_1 = this.b("moveStrafing", true, Float.TYPE);
        if (Class192.c() >= 23) {
            this.field_2 = this.a("SPRINTING_SPEED_BOOST", true, Class15.field_78);
            this.field_22 = this.a("getHeldItemMainhand", true, Class15.field_26, new Class[0]);
            this.field_23 = this.a("swingArm", true, Void.TYPE, new Class[]{Class15.field_224});
            this.field_26 = this.a("removePotionEffect", true, Void.TYPE, new Class[]{Class15.field_65});
        } else {
            this.field_2 = this.a("sprintingSpeedBoostModifier", true, Class15.field_78);
            this.field_22 = this.a("getHeldItem", true, Class15.field_26, new Class[0]);
            this.field_23 = this.a("swingItem", true, Void.TYPE, new Class[0]);
            this.field_26 = this.a("removePotionEffect", true, Void.TYPE, new Class[]{Integer.TYPE});
        }
        this.field_3 = this.b("rotationYawHead", true, Float.TYPE);
        this.field_4 = this.b("isSwingInProgress", true, Boolean.TYPE);
        this.field_12 = this.b("deathTime", true, Integer.TYPE);
        this.field_15 = this.a("getHealth", true, Float.TYPE, new Class[0]);
        this.field_33 = this.a("getAbsorptionAmount", true, Float.TYPE, new Class[0]);
        this.field_17 = this.a("getLook", true, Class15.field_181, new Class[]{Float.TYPE});
        this.field_18 = this.a("canEntityBeSeen", true, Boolean.TYPE, new Class[]{Class15.field_2});
        this.field_20 = this.a("isPotionActive", true, Boolean.TYPE, new Class[]{Class15.field_65});
        this.field_21 = this.a("getActivePotionEffect", true, Class15.field_66, new Class[]{Class15.field_65});
        this.field_30 = this.a("getActivePotionEffects", true, Collection.class, new Class[0]);
        this.field_32 = this.a("getAttributeMap", true, Class15.field_198, new Class[0]);
        this.field_31 = this.a("updatePotionEffects", true, Void.TYPE, new Class[0]);
        this.field_34 = this.a("onLivingUpdate", true, Void.TYPE, new Class[0]);
        this.field_24 = this.a("getEntityAttribute", true, Class15.field_77, new Class[]{Class15.field_79});
        this.field_25 = this.a("addPotionEffect", true, Void.TYPE, new Class[]{Class15.field_66});
        this.field_27 = this.a("isOnLadder", true, Boolean.TYPE, new Class[0]);
        this.field_28 = this.a("getMaxHealth", true, Float.TYPE, new Class[0]);
        this.field_29 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_12});
        this.field_11 = this.b("jumpMovementFactor", true, Float.TYPE);
        this.field_5 = this.b("limbSwing", true, Float.TYPE);
        this.field_6 = this.b("limbSwingAmount", true, Float.TYPE);
        this.field_7 = this.b("prevLimbSwingAmount", true, Float.TYPE);
        this.field_8 = this.b("renderYawOffset", true, Float.TYPE);
        this.field_13 = this.b("jumpTicks", true, Integer.TYPE);
        this.field_14 = this.b("hurtTime", true, Integer.TYPE);
        if (Class192.c() == 13) {
            this.field_16 = this.a("getPosition", true, Class15.field_181, new Class[]{Float.TYPE});
            this.field_19 = this.a("rayTrace", true, Class15.field_183, new Class[]{Double.TYPE, Float.TYPE});
        } else {
            this.field_16 = new Class228(Class15.field_2, "getPositionEyes", true, false, Class15.field_181, Float.TYPE);
            this.field_19 = new Class228(Class15.field_2, "rayTrace", true, false, Class15.field_183, Double.TYPE, Float.TYPE);
        }
    }

    private float method_0(Object object) {
        return this.field_15.f(object, new Object[0]);
    }

    private int method_1(Object object) {
        return this.field_12.c(object);
    }

    private void method_2(Object object, int n) {
        this.field_13.a(object, n);
    }

    private int method_3(Object object) {
        return this.field_14.c(object);
    }

    private float method_4(Object object) {
        return this.field_11.b(object);
    }

    private void method_5(Object object) {
        this.field_34.p(object, new Object[0]);
    }

    public Object d(Object object, float f10) {
        return this.field_16.e(object, Float.valueOf(f10));
    }

    public Object g(Object object, float f10) {
        return this.field_17.e(object, Float.valueOf(f10));
    }

    public boolean f(Object object, Object object2) {
        return this.field_18.h(object, object2);
    }

    public Object a(Object object, double d3, float f10) {
        return this.field_19.e(object, 130.0, Float.valueOf(f10));
    }

    private boolean method_6(Object object, Object object2) {
        return this.field_20.h(object, object2);
    }

    private Object method_7(Object object, Object object2) {
        return this.field_21.e(object, object2);
    }

    private Object method_8(Object object) {
        return this.field_30.e(object, new Object[0]);
    }

    private float method_9(Object object) {
        return this.field_1.b(object);
    }

    private void method_10(Object object, float f10) {
        this.field_1.a(object, f10);
    }

    private float method_11(Object object) {
        return this.field_0.b(object);
    }

    private void method_12(Object object, float f10) {
        this.field_0.a(object, f10);
    }

    private Object method_13(Object object) {
        return this.field_22.e(object, new Object[0]);
    }

    private void method_14(Object object) {
        this.field_23.p(object, new Object[0]);
    }

    private void method_15(Object object, Object object2) {
        this.field_23.p(object, object2);
    }

    private Object method_16(Object object, Object object2) {
        return this.field_24.e(object, object2);
    }

    private Object method_17(Object object) {
        return this.field_32.e(object, new Object[0]);
    }

    private Object method_18() {
        return this.field_2.f(null);
    }

    private float method_19(Object object) {
        return this.field_3.b(object);
    }

    private void method_20(Object object, float f10) {
        this.field_3.a(object, f10);
    }

    public float s(Object object) {
        return this.field_9.b(object);
    }

    public float b(Object object) {
        return this.field_10.b(object);
    }

    private void method_21(Object object, Object object2) {
        this.field_25.p(object, object2);
    }

    private void method_22(Object object, int n) {
        this.field_26.p(object, n);
    }

    private void method_23(Object object, Object object2) {
        this.field_26.p(object, object2);
    }

    private void method_24(Object object) {
        this.field_31.p(object, new Object[0]);
    }

    private boolean method_25(Object object) {
        return this.field_4.d(object);
    }

    private boolean method_26(Object object) {
        return this.field_27.h(object, new Object[0]);
    }

    private float method_27(Object object) {
        return this.field_28.f(object, new Object[0]);
    }

    private float method_28(Object object) {
        return this.field_5.b(object);
    }

    private void method_29(Object object, float f10) {
        this.field_5.a(object, f10);
    }

    private float method_30(Object object) {
        return this.field_6.b(object);
    }

    private void method_31(Object object, float f10) {
        this.field_6.a(object, f10);
    }

    private float method_32(Object object) {
        return this.field_7.b(object);
    }

    private void method_33(Object object, float f10) {
        this.field_7.a(object, f10);
    }

    private float method_34(Object object) {
        return this.field_8.b(object);
    }

    private Object method_35(Object object) {
        return this.field_29.a(object);
    }

    public float x(Object object) {
        return this.field_33.f(object, new Object[0]);
    }

    static Object method_36(Class646 class646) {
        return class646.method_18();
    }

    static Object method_37(Class646 class646, Object object) {
        return class646.method_35(object);
    }

    static float method_38(Class646 class646, Object object) {
        return class646.method_4(object);
    }

    static void method_39(Class646 class646, Object object) {
        class646.method_5(object);
    }

    static float method_40(Class646 class646, Object object) {
        return class646.method_0(object);
    }

    static int method_41(Class646 class646, Object object) {
        return class646.method_1(object);
    }

    static int method_42(Class646 class646, Object object) {
        return class646.method_3(object);
    }

    static void method_43(Class646 class646, Object object, int n) {
        class646.method_2(object, n);
    }

    static boolean method_44(Class646 class646, Object object, Object object2) {
        return class646.method_6(object, object2);
    }

    static Object method_45(Class646 class646, Object object, Object object2) {
        return class646.method_7(object, object2);
    }

    static float method_46(Class646 class646, Object object) {
        return class646.method_9(object);
    }

    static void method_47(Class646 class646, Object object, float f10) {
        class646.method_10(object, f10);
    }

    static float method_48(Class646 class646, Object object) {
        return class646.method_11(object);
    }

    static void method_49(Class646 class646, Object object, float f10) {
        class646.method_12(object, f10);
    }

    static Object method_50(Class646 class646, Object object) {
        return class646.method_13(object);
    }

    static void method_51(Class646 class646, Object object, Object object2) {
        class646.method_15(object, object2);
    }

    static void method_52(Class646 class646, Object object) {
        class646.method_14(object);
    }

    static Object method_53(Class646 class646, Object object, Object object2) {
        return class646.method_16(object, object2);
    }

    static Object method_54(Class646 class646, Object object) {
        return class646.method_17(object);
    }

    static float method_55(Class646 class646, Object object) {
        return class646.method_19(object);
    }

    static void method_56(Class646 class646, Object object, float f10) {
        class646.method_20(object, f10);
    }

    static void method_57(Class646 class646, Object object, Object object2) {
        class646.method_21(object, object2);
    }

    static void method_58(Class646 class646, Object object, Object object2) {
        class646.method_23(object, object2);
    }

    static void method_59(Class646 class646, Object object, int n) {
        class646.method_22(object, n);
    }

    static boolean method_60(Class646 class646, Object object) {
        return class646.method_25(object);
    }

    static boolean method_61(Class646 class646, Object object) {
        return class646.method_26(object);
    }

    static float method_62(Class646 class646, Object object) {
        return class646.method_27(object);
    }

    static float method_63(Class646 class646, Object object) {
        return class646.method_28(object);
    }

    static void method_64(Class646 class646, Object object, float f10) {
        class646.method_29(object, f10);
    }

    static float method_65(Class646 class646, Object object) {
        return class646.method_30(object);
    }

    static void method_66(Class646 class646, Object object, float f10) {
        class646.method_31(object, f10);
    }

    static float method_67(Class646 class646, Object object) {
        return class646.method_32(object);
    }

    static void method_68(Class646 class646, Object object, float f10) {
        class646.method_33(object, f10);
    }

    static float method_69(Class646 class646, Object object) {
        return class646.method_34(object);
    }

    static Object method_70(Class646 class646, Object object) {
        return class646.method_8(object);
    }
}

