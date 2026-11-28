/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Random;
import java.util.UUID;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class627
extends Class489 {
    public final Class64 field_0 = this.b("entityId", true, Integer.TYPE);
    public final Class64 field_1 = this.b("posX", true, Double.TYPE);
    public final Class64 field_2 = this.b("posY", true, Double.TYPE);
    public final Class64 field_3 = this.b("posZ", true, Double.TYPE);
    public final Class64 field_4 = this.b("motionX", true, Double.TYPE);
    public final Class64 field_5 = this.b("motionY", true, Double.TYPE);
    public final Class64 field_6 = this.b("motionZ", true, Double.TYPE);
    public final Class64 field_7 = this.b("rotationYaw", true, Float.TYPE);
    public final Class64 field_8 = this.b("rotationPitch", true, Float.TYPE);
    public final Class64 field_9 = this.b("onGround", true, Boolean.TYPE);
    public final Class64 field_10 = this.b("isDead", true, Boolean.TYPE);
    public final Class64 field_11 = this.b("ticksExisted", true, Integer.TYPE);
    public final Class64 field_12;
    public final Class64 field_13 = this.b("lastTickPosX", true, Double.TYPE);
    public final Class64 field_14 = this.b("lastTickPosY", true, Double.TYPE);
    public final Class64 field_15 = this.b("lastTickPosZ", true, Double.TYPE);
    public final Class64 field_16;
    public final Class64 field_17 = this.b("height", true, Float.TYPE);
    public final Class64 field_18;
    public final Class64 field_19;
    public final Class64 field_20;
    public final Class64 field_21;
    public final Class64 field_22;
    public final Class64 field_23;
    public final Class64 field_24;
    public final Class64 field_25;
    public final Class64 field_26;
    public final Class64 field_27;
    public final Class64 field_28;
    public final Class64 field_29;
    public final Class64 field_30;
    public final Class64 field_31;
    private final Class64 field_32;
    private final Class64 field_33;
    private final Class64 field_34;
    private final Class64 field_35;
    private final Class64 field_36;
    private final Class64 field_37;
    private final Class64 field_38;
    private final Class64 field_39;
    private final Class228 field_40;
    private final Class228 field_41;
    private final Class228 field_42;
    private final Class228 field_43;
    private final Class228 field_44;
    private final Class228 field_45;
    private final Class228 field_46;
    private final Class228 field_47;
    private final Class228 field_48;
    private final Class228 field_49;
    private final Class228 field_50;
    private final Class228 field_51;
    private final Class228 field_52;
    private final Class228 field_53;
    private final Class228 field_54;
    private final Class228 field_55;
    private final Class228 field_56;
    private final Class228 field_57;
    private final Class228 field_58;
    public Class228 field_59;
    public Class228 field_60;
    public Class228 field_61;
    public Class228 field_62;
    public Class228 field_63;
    public Class228 field_64;
    public Class228 field_65;
    public Class228 field_66;
    public Class228 field_67;
    public Class228 field_68;
    public Class228 field_69;
    public Class228 field_70;
    public Class228 field_71;
    public Class228 field_72;
    private Class228 field_73;
    private Class64 field_74;
    private Class64 field_75;
    private Class228 field_76;
    private Class228 field_77;
    private Class228 field_78;
    private Class228 field_79;
    private Class228 field_80;
    private Class228 field_81;
    private Class64 field_82;
    private Class64 field_83;
    private Class64 field_84;
    private static int field_85;

    public Class627() {
        super(Class15.field_2);
        this.field_16 = this.b("width", true, Float.TYPE);
        this.field_18 = this.b("prevRotationYaw", true, Float.TYPE);
        this.field_19 = this.b("prevRotationPitch", true, Float.TYPE);
        this.field_35 = this.b("prevPosX", true, Double.TYPE);
        this.field_36 = this.b("prevPosY", true, Double.TYPE);
        this.field_37 = this.b("prevPosZ", true, Double.TYPE);
        this.field_20 = this.b("boundingBox", true, Class15.field_182);
        this.field_21 = this.b("ridingEntity", true, Class15.field_2);
        this.field_22 = this.b("rand", true, Random.class);
        this.field_24 = this.b("noClip", true, Boolean.TYPE);
        this.field_25 = this.b("isInWeb", true, Boolean.TYPE);
        this.field_12 = this.b("fallDistance", true, Float.TYPE);
        this.field_23 = this.b("hurtResistantTime", true, Integer.TYPE);
        this.field_39 = this.b("entityUniqueID", true, UUID.class);
        if (Class192.c() == 13) {
            this.field_82 = this.b("field_70135_K", false, Boolean.TYPE);
            this.field_83 = this.b("yOffset", true, Float.TYPE);
            this.field_84 = this.b("ySize", true, Float.TYPE);
            this.field_77 = this.a("updateFallState", true, Void.TYPE, new Class[]{Double.TYPE, Boolean.TYPE});
            this.field_81 = this.a("func_145780_a", false, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Class15.field_40});
            this.field_49 = this.a("func_145748_c_", false, Class15.field_199, new Class[0]);
            this.field_51 = this.a("copyDataFrom", true, Void.TYPE, new Class[]{Class15.field_2, Boolean.TYPE});
        } else {
            if (Class192.c() < 23) {
                this.field_77 = this.a("updateFallState", true, Void.TYPE, new Class[]{Double.TYPE, Boolean.TYPE, Class15.field_40, Class15.field_169});
            }
            this.field_80 = this.a("playStepSound", true, Void.TYPE, new Class[]{Class15.field_169, Class15.field_40});
            this.field_49 = this.a("getDisplayName", true, Class15.field_199, new Class[0]);
            this.field_51 = this.a("copyDataFromOld", true, Void.TYPE, new Class[]{Class15.field_2});
            this.field_66 = this.a("getEntityBoundingBox", true, Class15.field_182, new Class[0]);
        }
        if (Class192.c() >= 23) {
            this.field_26 = this.b("world", true, Class15.field_12);
            this.field_68 = this.a("func_70091_d", false, Void.TYPE, new Class[]{Class15.field_233, Double.TYPE, Double.TYPE, Double.TYPE});
        } else {
            this.field_26 = this.b("worldObj", true, Class15.field_12);
            this.field_74 = this.b("fire", true, Integer.TYPE);
            this.field_75 = this.b("fireResistance", true, Integer.TYPE);
            this.field_78 = this.a("playSound", true, Void.TYPE, new Class[]{String.class, Float.TYPE, Float.TYPE});
            this.field_79 = this.a("getSwimSound", true, String.class, new Class[0]);
            this.field_68 = this.a("moveEntity", true, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
        }
        this.field_27 = this.b("stepHeight", true, Float.TYPE);
        this.field_28 = this.b("isCollidedHorizontally", true, Boolean.TYPE);
        this.field_29 = this.b("isCollidedVertically", true, Boolean.TYPE);
        this.field_30 = this.b("isCollided", true, Boolean.TYPE);
        this.field_38 = this.b("prevDistanceWalkedModified", true, Float.TYPE);
        this.field_32 = this.b("distanceWalkedModified", true, Float.TYPE);
        this.field_33 = this.b("distanceWalkedOnStepModified", true, Float.TYPE);
        this.field_34 = this.b("nextStepDistance", true, Integer.TYPE);
        this.field_31 = Class192.c() >= 23 ? this.b("serverPosY", true, Long.TYPE) : this.b("serverPosY", true, Integer.TYPE);
        this.field_60 = this.a("getDistanceToEntity", true, Float.TYPE, new Class[]{Class15.field_2});
        this.field_61 = this.a("isSprinting", true, Boolean.TYPE, new Class[0]);
        this.field_58 = this.a("isBurning", true, Boolean.TYPE, new Class[0]);
        this.field_62 = this.a("isInvisible", true, Boolean.TYPE, new Class[0]);
        this.field_63 = this.a("isRiding", true, Boolean.TYPE, new Class[0]);
        this.field_71 = this.a("isSneaking", true, Boolean.TYPE, new Class[0]);
        this.field_59 = this.a(Class192.c() == 13 ? "getCommandSenderName" : "getName", true, String.class, new Class[0]);
        this.field_64 = this.a("canBeCollidedWith", true, Boolean.TYPE, new Class[0]);
        this.field_65 = this.a("getCollisionBorderSize", true, Float.TYPE, new Class[0]);
        this.field_57 = this.a("isOffsetPositionInLiquid", true, Boolean.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
        if (!Class281.field_1) {
            this.field_76 = this.a("canRiderInteract", false, Boolean.TYPE, new Class[0]);
        }
        this.field_70 = this.a("setVelocity", true, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
        this.field_40 = this.a("getEyeHeight", true, Float.TYPE, new Class[0]);
        this.field_41 = this.a("canTriggerWalking", true, Boolean.TYPE, new Class[0]);
        this.field_42 = this.a("isInWater", true, Boolean.TYPE, new Class[0]);
        this.field_43 = Class192.c() > 13 ? this.a("isInLava", true, Boolean.TYPE, new Class[0]) : this.a("handleLavaMovement", true, Boolean.TYPE, new Class[0]);
        this.field_44 = this.a("func_145775_I", Class281.field_1, Void.TYPE, new Class[0]);
        this.field_45 = this.a("isWet", true, Boolean.TYPE, new Class[0]);
        this.field_46 = this.a("dealFireDamage", true, Void.TYPE, new Class[]{Integer.TYPE});
        this.field_47 = this.a("setFire", true, Void.TYPE, new Class[]{Integer.TYPE});
        this.field_48 = this.a("setFlag", true, Void.TYPE, new Class[]{Integer.TYPE, Boolean.TYPE});
        this.field_50 = this.a("getUniqueID", true, UUID.class, new Class[0]);
        this.field_52 = this.a("setPositionAndRotation", true, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE});
        this.field_53 = this.a("setAngles", true, Void.TYPE, new Class[]{Float.TYPE, Float.TYPE});
        this.field_54 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_12});
        this.field_55 = this.a("setInvisible", true, Void.TYPE, new Class[]{Boolean.TYPE});
        this.field_56 = this.a("setPosition", true, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
        this.field_67 = this.a("setSprinting", true, Void.TYPE, new Class[]{Boolean.TYPE});
        this.field_69 = this.a("setSneaking", true, Void.TYPE, new Class[]{Boolean.TYPE});
        this.field_72 = this.a("onUpdate", true, Void.TYPE, new Class[0]);
        this.field_73 = this.a("moveFlying", true, Void.TYPE, new Class[]{Float.TYPE, Float.TYPE, Float.TYPE});
    }

    private void method_0(Object object, double d3, double d4, double d5) {
        this.field_70.p(object, 130.0, d4, d5);
    }

    private boolean method_1(Object object, double d3, double d4, double d5) {
        return this.field_57.h(object, 130.0, d4, d5);
    }

    private void method_2(Object object, Object object2, double d3, double d4, double d5) {
        this.field_68.p(object, object2, d3, d4, d5);
    }

    private void method_3(Object object, double d3, double d4, double d5) {
        this.field_68.p(object, 130.0, d4, d5);
    }

    private void method_4(Object object, float f10, float f11, float f12) {
        this.field_73.p(object, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12));
    }

    private int method_5(Object object) {
        return this.field_0.c(object);
    }

    private double method_6(Object object) {
        return this.field_1.g(object);
    }

    private double method_7(Object object) {
        return this.field_2.g(object);
    }

    private double method_8(Object object) {
        return this.field_3.g(object);
    }

    private double method_9(Object object) {
        return this.field_4.g(object);
    }

    private double method_10(Object object) {
        return this.field_5.g(object);
    }

    private double method_11(Object object) {
        return this.field_6.g(object);
    }

    private void method_12(Object object, double d3) {
        this.field_4.a(object, 130.0);
    }

    private void method_13(Object object, double d3) {
        this.field_5.a(object, 130.0);
    }

    private void method_14(Object object, double d3) {
        this.field_6.a(object, 130.0);
    }

    private void method_15(Object object, float f10) {
        this.field_7.a(object, f10);
    }

    private void method_16(Object object, float f10) {
        this.field_8.a(object, f10);
    }

    private void method_17(Object object, float f10) {
        this.field_18.a(object, f10);
    }

    private void method_18(Object object, float f10) {
        this.field_19.a(object, f10);
    }

    private float method_19(Object object) {
        return this.field_7.b(object);
    }

    private float method_20(Object object) {
        return this.field_8.b(object);
    }

    private float method_21(Object object) {
        return this.field_18.b(object);
    }

    private float method_22(Object object) {
        return this.field_19.b(object);
    }

    private String method_23(Object object) {
        return (String)this.field_59.e(object, new Object[0]);
    }

    private float method_24(Object object, Object object2) {
        return this.field_60.f(object, object2);
    }

    private boolean method_25(Object object) {
        return this.field_9.d(object);
    }

    private void method_26(Object object, boolean bl) {
        this.field_9.a(object, bl);
    }

    private float method_27(Object object) {
        return this.field_12.b(object);
    }

    private void method_28(Object object, float f10) {
        this.field_12.a(object, f10);
    }

    private int method_29(Object object) {
        return this.field_23.c(object);
    }

    private boolean method_30(Object object) {
        return this.field_10.d(object);
    }

    private int method_31(Object object) {
        return this.field_11.c(object);
    }

    private boolean method_32(Object object) {
        return this.field_61.h(object, new Object[0]);
    }

    private boolean method_33(Object object) {
        return this.field_71.h(object, new Object[0]);
    }

    private boolean method_34(Object object) {
        return this.field_62.h(object, new Object[0]);
    }

    private boolean method_35(Object object) {
        return this.field_63.h(object, new Object[0]);
    }

    private boolean method_36(Object object) {
        return this.field_58.h(object, new Object[0]);
    }

    private double method_37(Object object) {
        return this.field_13.g(object);
    }

    private void method_38(Object object, double d3) {
        this.field_13.a(object, 130.0);
    }

    private double method_39(Object object) {
        return this.field_14.g(object);
    }

    private void method_40(Object object, double d3) {
        this.field_14.a(object, 130.0);
    }

    private double method_41(Object object) {
        return this.field_15.g(object);
    }

    private void method_42(Object object, double d3) {
        this.field_15.a(object, 130.0);
    }

    private float method_43(Object object) {
        return this.field_17.b(object);
    }

    private float method_44(Object object) {
        return this.field_16.b(object);
    }

    private Object method_45(Object object) {
        return this.field_20.f(object);
    }

    private boolean method_46(Object object) {
        return this.field_64.h(object, new Object[0]);
    }

    private float method_47(Object object) {
        return this.field_65.f(object, new Object[0]);
    }

    private Object method_48(Object object) {
        return this.field_21.f(object);
    }

    private boolean method_49(Object object) {
        return this.field_76.h(object, new Object[0]);
    }

    private float method_50(Object object) {
        return this.field_40.f(object, new Object[0]);
    }

    private Random method_51(Object object) {
        return (Random)this.field_22.f(object);
    }

    private boolean method_52(Object object) {
        return this.field_24.d(object);
    }

    private void method_53(Object object, boolean bl) {
        this.field_24.a(object, bl);
    }

    private void method_54(Object object, double d3) {
        this.field_1.a(object, 130.0);
    }

    private void method_55(Object object, double d3) {
        this.field_2.a(object, 130.0);
    }

    private void method_56(Object object, double d3) {
        this.field_3.a(object, 130.0);
    }

    private float method_57(Object object) {
        return this.field_83.b(object);
    }

    private float method_58(Object object) {
        return this.field_84.b(object);
    }

    private void method_59(Object object, float f10) {
        this.field_84.a(object, f10);
    }

    private boolean method_60(Object object) {
        return this.field_25.d(object);
    }

    private void method_61(Object object, boolean bl) {
        this.field_25.a(object, bl);
    }

    private Object method_62(Object object) {
        return this.field_26.f(object);
    }

    private boolean method_63(Object object) {
        return this.field_82.d(object);
    }

    private float method_64(Object object) {
        return this.field_27.b(object);
    }

    private void method_65(Object object, float f10) {
        this.field_27.a(object, f10);
    }

    private boolean method_66(Object object) {
        return this.field_28.d(object);
    }

    private boolean method_67(Object object) {
        return this.field_29.d(object);
    }

    private void method_68(Object object, boolean bl) {
        this.field_28.a(object, bl);
    }

    private void method_69(Object object, boolean bl) {
        this.field_29.a(object, bl);
    }

    private void method_70(Object object, boolean bl) {
        this.field_30.a(object, bl);
    }

    private void method_71(Object object, double d3, boolean bl) {
        this.field_77.p(object, 130.0, bl);
    }

    private void method_72(Object object, double d3, boolean bl, Object object2, Object object3) {
        this.field_77.p(object, 130.0, bl, object2, object3);
    }

    private boolean method_73(Object object) {
        return this.field_41.h(object, new Object[0]);
    }

    private float method_74(Object object) {
        return this.field_32.b(object);
    }

    private float method_75(Object object) {
        return this.field_33.b(object);
    }

    private void method_76(Object object, float f10) {
        this.field_32.a(object, f10);
    }

    private float method_77(Object object) {
        return this.field_38.b(object);
    }

    private void method_78(Object object, float f10) {
        this.field_38.a(object, f10);
    }

    private void method_79(Object object, float f10) {
        this.field_33.a(object, f10);
    }

    private int method_80(Object object) {
        return this.field_34.c(object);
    }

    private void method_81(Object object, int n) {
        this.field_34.a(object, n);
    }

    private boolean method_82(Object object) {
        return this.field_42.h(object, new Object[0]);
    }

    private boolean method_83(Object object) {
        return this.field_43.h(object, new Object[0]);
    }

    private void method_84(Object object, String string, float f10, float f11) {
        this.field_78.p(object, string, Float.valueOf(f10), Float.valueOf(f11));
    }

    private String method_85(Object object) {
        return (String)this.field_79.e(object, new Object[0]);
    }

    private void method_86(Object object, int n, int n6, int n10, Object object2) {
        this.field_81.p(object, n, n6, n10, object2);
    }

    private void method_87(Object object) {
        this.field_44.p(object, new Object[0]);
    }

    private boolean method_88(Object object) {
        return this.field_45.h(object, new Object[0]);
    }

    private void method_89(Object object, int n) {
        this.field_46.p(object, n);
    }

    private int method_90(Object object) {
        return this.field_74.c(object);
    }

    private void method_91(Object object, int n) {
        this.field_74.a(object, n);
    }

    private void method_92(Object object, int n) {
        this.field_47.p(object, n);
    }

    private int method_93(Object object) {
        return this.field_75.c(object);
    }

    private void method_94(Object object, Object object2) {
        this.field_20.a(object, object2);
    }

    private void method_95(Object object, Object object2, Object object3) {
        this.field_80.p(object, object2, object3);
    }

    private double method_96(Object object) {
        return this.field_35.g(object);
    }

    private double method_97(Object object) {
        return this.field_36.g(object);
    }

    private double method_98(Object object) {
        return this.field_37.g(object);
    }

    private void method_99(Object object, double d3) {
        this.field_35.a(object, 130.0);
    }

    private void method_100(Object object, double d3) {
        this.field_36.a(object, 130.0);
    }

    private void method_101(Object object, double d3) {
        this.field_37.a(object, 130.0);
    }

    private void method_102(Object object, int n, boolean bl) {
        this.field_48.p(object, n, bl);
    }

    private Object method_103(Object object) {
        return this.field_49.e(object, new Object[0]);
    }

    private UUID method_104(Object object) {
        return (UUID)this.field_50.e(object, new Object[0]);
    }

    private void method_105(Object object, UUID uUID) {
        this.field_39.a(object, uUID);
    }

    private void method_106(Object object, Object object2, boolean bl) {
        if (Class192.c() >= 15) {
            this.field_51.p(object, object2);
        } else {
            this.field_51.p(object, object2, bl);
        }
    }

    private void method_107(Object object, double d3, double d4, double d5, float f10, float f11) {
        this.field_52.p(object, 130.0, d4, d5, Float.valueOf(f10), Float.valueOf(f11));
    }

    private void method_108(Object object, float f10, float f11) {
        this.field_53.p(object, Float.valueOf(f10), Float.valueOf(f11));
    }

    private Object method_109(Object object) {
        return this.field_54.a(object);
    }

    private Object method_110(Object object) {
        return this.field_66.e(object, new Object[0]);
    }

    private void method_111(Object object, boolean bl) {
        this.field_55.p(object, bl);
    }

    private void method_112(Object object, double d3, double d4, double d5) {
        this.field_56.p(object, 130.0, d4, d5);
    }

    private void method_113(Object object, boolean bl) {
        this.field_69.p(object, bl);
    }

    private long method_114(Object object) {
        return Class192.c() >= 23 ? this.field_31.l(object) : (long)this.field_31.c(object);
    }

    private void method_115(Object object, Object object2) {
        this.field_21.a(object, object2);
    }

    static Object method_116(Class627 class627, Object object) {
        return class627.method_109(object);
    }

    static String method_117(Class627 class627, Object object) {
        return class627.method_23(object);
    }

    static int method_118(Class627 class627, Object object) {
        return class627.method_5(object);
    }

    static double method_119(Class627 class627, Object object) {
        return class627.method_6(object);
    }

    static void method_120(Class627 class627, Object object, double d3) {
        class627.method_54(object, 130.0);
    }

    static double method_121(Class627 class627, Object object) {
        return class627.method_7(object);
    }

    static void method_122(Class627 class627, Object object, double d3) {
        class627.method_55(object, 130.0);
    }

    static double method_123(Class627 class627, Object object) {
        return class627.method_8(object);
    }

    static void method_124(Class627 class627, Object object, double d3) {
        class627.method_56(object, 130.0);
    }

    static double method_125(Class627 class627, Object object) {
        return class627.method_9(object);
    }

    static void method_126(Class627 class627, Object object, double d3) {
        class627.method_12(object, 130.0);
    }

    static double method_127(Class627 class627, Object object) {
        return class627.method_10(object);
    }

    static void method_128(Class627 class627, Object object, double d3) {
        class627.method_13(object, 130.0);
    }

    static double method_129(Class627 class627, Object object) {
        return class627.method_11(object);
    }

    static void method_130(Class627 class627, Object object, double d3) {
        class627.method_14(object, 130.0);
    }

    static float method_131(Class627 class627, Object object) {
        return class627.method_19(object);
    }

    static void method_132(Class627 class627, Object object, float f10) {
        class627.method_15(object, f10);
    }

    static float method_133(Class627 class627, Object object) {
        return class627.method_20(object);
    }

    static void method_134(Class627 class627, Object object, float f10) {
        class627.method_16(object, f10);
    }

    static float method_135(Class627 class627, Object object) {
        return class627.method_21(object);
    }

    static void method_136(Class627 class627, Object object, float f10) {
        class627.method_17(object, f10);
    }

    static float method_137(Class627 class627, Object object) {
        return class627.method_22(object);
    }

    static void method_138(Class627 class627, Object object, float f10) {
        class627.method_18(object, f10);
    }

    static float method_139(Class627 class627, Object object, Object object2) {
        return class627.method_24(object, object2);
    }

    static boolean method_140(Class627 class627, Object object) {
        return class627.method_25(object);
    }

    static void method_141(Class627 class627, Object object, boolean bl) {
        class627.method_26(object, bl);
    }

    static boolean method_142(Class627 class627, Object object) {
        return class627.method_36(object);
    }

    static boolean method_143(Class627 class627, Object object) {
        return class627.method_30(object);
    }

    static int method_144(Class627 class627, Object object) {
        return class627.method_31(object);
    }

    static boolean method_145(Class627 class627, Object object) {
        return class627.method_33(object);
    }

    static void method_146(Class627 class627, Object object, boolean bl) {
        class627.method_113(object, bl);
    }

    static boolean method_147(Class627 class627, Object object) {
        return class627.method_32(object);
    }

    static boolean method_148(Class627 class627, Object object) {
        return class627.method_34(object);
    }

    static void method_149(Class627 class627, Object object, boolean bl) {
        class627.method_111(object, bl);
    }

    static boolean method_150(Class627 class627, Object object) {
        return class627.method_35(object);
    }

    static double method_151(Class627 class627, Object object) {
        return class627.method_37(object);
    }

    static void method_152(Class627 class627, Object object, double d3) {
        class627.method_38(object, 130.0);
    }

    static double method_153(Class627 class627, Object object) {
        return class627.method_39(object);
    }

    static void method_154(Class627 class627, Object object, double d3) {
        class627.method_40(object, 130.0);
    }

    static double method_155(Class627 class627, Object object) {
        return class627.method_41(object);
    }

    static void method_156(Class627 class627, Object object, double d3) {
        class627.method_42(object, 130.0);
    }

    static float method_157(Class627 class627, Object object) {
        return class627.method_43(object);
    }

    static float method_158(Class627 class627, Object object) {
        return class627.method_44(object);
    }

    static Object method_159(Class627 class627, Object object) {
        return class627.method_45(object);
    }

    static void method_160(Class627 class627, Object object, Object object2) {
        class627.method_94(object, object2);
    }

    static boolean method_161(Class627 class627, Object object) {
        return class627.method_46(object);
    }

    static float method_162(Class627 class627, Object object) {
        return class627.method_47(object);
    }

    static Object method_163(Class627 class627, Object object) {
        return class627.method_48(object);
    }

    static void method_164(Class627 class627, Object object, Object object2) {
        class627.method_115(object, object2);
    }

    static boolean method_165(Class627 class627, Object object) {
        return class627.method_49(object);
    }

    static float method_166(Class627 class627, Object object) {
        return class627.method_50(object);
    }

    static Random method_167(Class627 class627, Object object) {
        return class627.method_51(object);
    }

    static boolean method_168(Class627 class627, Object object) {
        return class627.method_52(object);
    }

    static void method_169(Class627 class627, Object object, boolean bl) {
        class627.method_53(object, bl);
    }

    static float method_170(Class627 class627, Object object) {
        return class627.method_57(object);
    }

    static float method_171(Class627 class627, Object object) {
        return class627.method_58(object);
    }

    static void method_172(Class627 class627, Object object, float f10) {
        class627.method_59(object, f10);
    }

    static boolean method_173(Class627 class627, Object object) {
        return class627.method_60(object);
    }

    static void method_174(Class627 class627, Object object, boolean bl) {
        class627.method_61(object, bl);
    }

    static Object method_175(Class627 class627, Object object) {
        return class627.method_62(object);
    }

    static float method_176(Class627 class627, Object object) {
        return class627.method_27(object);
    }

    static void method_177(Class627 class627, Object object, float f10) {
        class627.method_28(object, f10);
    }

    static int method_178(Class627 class627, Object object) {
        return class627.method_29(object);
    }

    static boolean method_179(Class627 class627, Object object) {
        return class627.method_63(object);
    }

    static float method_180(Class627 class627, Object object) {
        return class627.method_64(object);
    }

    static void method_181(Class627 class627, Object object, float f10) {
        class627.method_65(object, f10);
    }

    static void method_182(Class627 class627, Object object, boolean bl) {
        class627.method_68(object, bl);
    }

    static void method_183(Class627 class627, Object object, boolean bl) {
        class627.method_69(object, bl);
    }

    static void method_184(Class627 class627, Object object, boolean bl) {
        class627.method_70(object, bl);
    }

    static boolean method_185(Class627 class627, Object object) {
        return class627.method_66(object);
    }

    static boolean method_186(Class627 class627, Object object) {
        return class627.method_67(object);
    }

    static void method_187(Class627 class627, Object object, double d3, boolean bl) {
        class627.method_71(object, 130.0, bl);
    }

    static void method_188(Class627 class627, Object object, double d3, boolean bl, Object object2, Object object3) {
        class627.method_72(object, 130.0, bl, object2, object3);
    }

    static boolean method_189(Class627 class627, Object object) {
        return class627.method_73(object);
    }

    static float method_190(Class627 class627, Object object) {
        return class627.method_74(object);
    }

    static void method_191(Class627 class627, Object object, float f10) {
        class627.method_76(object, f10);
    }

    static float method_192(Class627 class627, Object object) {
        return class627.method_77(object);
    }

    static void method_193(Class627 class627, Object object, float f10) {
        class627.method_78(object, f10);
    }

    static float method_194(Class627 class627, Object object) {
        return class627.method_75(object);
    }

    static void method_195(Class627 class627, Object object, float f10) {
        class627.method_79(object, f10);
    }

    static int method_196(Class627 class627, Object object) {
        return class627.method_80(object);
    }

    static void method_197(Class627 class627, Object object, int n) {
        class627.method_81(object, n);
    }

    static boolean method_198(Class627 class627, Object object) {
        return class627.method_82(object);
    }

    static boolean method_199(Class627 class627, Object object) {
        return class627.method_83(object);
    }

    static void method_200(Class627 class627, Object object, String string, float f10, float f11) {
        class627.method_84(object, string, f10, f11);
    }

    static String method_201(Class627 class627, Object object) {
        return class627.method_85(object);
    }

    static void method_202(Class627 class627, Object object, int n, int n6, int n10, Object object2) {
        class627.method_86(object, n, n6, n10, object2);
    }

    static void method_203(Class627 class627, Object object) {
        class627.method_87(object);
    }

    static boolean method_204(Class627 class627, Object object) {
        return class627.method_88(object);
    }

    static void method_205(Class627 class627, Object object, int n) {
        class627.method_89(object, n);
    }

    static int method_206(Class627 class627, Object object) {
        return class627.method_90(object);
    }

    static void method_207(Class627 class627, Object object, int n) {
        class627.method_92(object, n);
    }

    static void method_208(Class627 class627, Object object, int n) {
        class627.method_91(object, n);
    }

    static int method_209(Class627 class627, Object object) {
        return class627.method_93(object);
    }

    static void method_210(Class627 class627, Object object, Object object2, Object object3) {
        class627.method_95(object, object2, object3);
    }

    static double method_211(Class627 class627, Object object) {
        return class627.method_96(object);
    }

    static void method_212(Class627 class627, Object object, double d3) {
        class627.method_99(object, 130.0);
    }

    static double method_213(Class627 class627, Object object) {
        return class627.method_97(object);
    }

    static void method_214(Class627 class627, Object object, double d3) {
        class627.method_100(object, 130.0);
    }

    static double method_215(Class627 class627, Object object) {
        return class627.method_98(object);
    }

    static void method_216(Class627 class627, Object object, double d3) {
        class627.method_101(object, 130.0);
    }

    static void method_217(Class627 class627, Object object, int n, boolean bl) {
        class627.method_102(object, n, bl);
    }

    static Object method_218(Class627 class627, Object object) {
        return class627.method_103(object);
    }

    static UUID method_219(Class627 class627, Object object) {
        return class627.method_104(object);
    }

    static void method_220(Class627 class627, Object object, UUID uUID) {
        class627.method_105(object, uUID);
    }

    static void method_221(Class627 class627, Object object, Object object2, boolean bl) {
        class627.method_106(object, object2, bl);
    }

    static void method_222(Class627 class627, Object object, double d3, double d4, double d5, float f10, float f11) {
        class627.method_107(object, 130.0, d4, d5, f10, f11);
    }

    static void method_223(Class627 class627, Object object, float f10, float f11) {
        class627.method_108(object, f10, f11);
    }

    static Object method_224(Class627 class627, Object object) {
        return class627.method_110(object);
    }

    static void method_225(Class627 class627, Object object, double d3, double d4, double d5) {
        class627.method_112(object, 130.0, d4, d5);
    }

    static long method_226(Class627 class627, Object object) {
        return class627.method_114(object);
    }

    static void method_227(Class627 class627, Object object, Object object2, double d3, double d4, double d5) {
        class627.method_2(object, object2, d3, d4, d5);
    }

    static void method_228(Class627 class627, Object object, double d3, double d4, double d5) {
        class627.method_3(object, 130.0, d4, d5);
    }

    static void method_229(Class627 class627, Object object, float f10, float f11, float f12) {
        class627.method_4(object, f10, f11, f12);
    }

    static void method_230(Class627 class627, Object object, double d3, double d4, double d5) {
        class627.method_0(object, 130.0, d4, d5);
    }

    static boolean method_231(Class627 class627, Object object, double d3, double d4, double d5) {
        return class627.method_1(object, 130.0, d4, d5);
    }

    public static void a(int n) {
        field_85 = n;
    }

    public static int d() {
        return field_85;
    }

    public static int e() {
        int n = Class627.d();
        if (n == 0) {
            return 125;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_232(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class627.d() == 0) {
            Class627.a(16);
        }
    }
}

