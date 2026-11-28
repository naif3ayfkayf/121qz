/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class473;
import manthe.Class489;
import manthe.Class64;

public class Class734
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    private final Class228 field_2;
    private final Class64 field_3 = this.b("loadedEntityList", true, List.class);
    private final Class64 field_4 = this.b("playerEntities", true, List.class);
    private final Class64 field_5 = this.b("loadedTileEntityList", true, List.class);
    private final Class64 field_6 = this.b("provider", true, Class15.field_13);
    private final Class64 field_7 = this.b("isRemote", true, Boolean.TYPE);
    private final Class228 field_8;
    private final Class228 field_9;
    private final Class228 field_10;
    private final Class228 field_11;
    private final Class228 field_12;
    private final Class228 field_13;
    private final Class228 field_14;
    private final Class228 field_15;
    private Class228 field_16;
    public Class228 field_17;
    public Class228 field_18;
    public Class228 field_19;
    public Class228 field_20;
    private Class228 field_21;
    private Class228 field_22;
    private Class228 field_23;
    private Class228 field_24;
    private static boolean field_25;

    public Class734() {
        super(Class15.field_12);
        this.field_0 = this.a("getEntitiesWithinAABBExcludingEntity", true, List.class, new Class[]{Class15.field_2, Class15.field_182});
        this.field_2 = this.a("func_147470_e", Class281.field_1, Boolean.TYPE, new Class[]{Class15.field_182});
        this.field_8 = this.a("removeEntity", true, Void.TYPE, new Class[]{Class15.field_2});
        this.field_11 = this.a("getChunkFromChunkCoords", true, Class15.field_127, new Class[]{Integer.TYPE, Integer.TYPE});
        this.field_13 = this.a("getChunkProvider", true, Class15.field_128, new Class[0]);
        this.field_17 = this.a("getEntityByID", true, Class15.field_2, new Class[]{Integer.TYPE});
        this.field_18 = this.a("onEntityAdded", true, Void.TYPE, new Class[]{Class15.field_2});
        this.field_19 = this.a("playSoundToNearExcept", true, Void.TYPE, new Class[]{Class15.field_3, String.class, Float.TYPE, Float.TYPE});
        this.field_15 = this.a("markBlockRangeForRenderUpdate", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
        if (Class192.c() == 13) {
            this.field_12 = this.a("getChunkFromBlockCoords", true, Class15.field_127, new Class[]{Integer.TYPE, Integer.TYPE});
            this.field_10 = this.a("checkChunksExist", true, Boolean.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
            this.field_21 = this.a("getBlock", true, Class15.field_40, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
            this.field_9 = this.a("func_147447_a", false, Class15.field_183, new Class[]{Class15.field_181, Class15.field_181, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE});
            this.field_24 = this.a("getBlockMetadata", true, Integer.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
            this.field_14 = this.a("blockExists", true, Boolean.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
            this.field_20 = this.a("updateLightByType", true, Boolean.TYPE, new Class[]{Class15.field_277, Integer.TYPE, Integer.TYPE, Integer.TYPE});
        } else {
            this.field_16 = this.a("isBlockLoaded", true, Boolean.TYPE, new Class[]{Class15.field_169});
            this.field_12 = this.a("getChunkFromBlockCoords", true, Class15.field_127, new Class[]{Class15.field_169});
            this.field_10 = this.a("func_175707_a", Class281.field_1, Boolean.TYPE, new Class[]{Class15.field_169, Class15.field_169});
            this.field_22 = this.a("getBlockState", true, Class15.field_171, new Class[]{Class15.field_169});
            this.field_23 = this.a("isFlammableWithin", true, Boolean.TYPE, new Class[]{Class15.field_182});
            this.field_9 = this.a("rayTraceBlocks", true, Class15.field_183, new Class[]{Class15.field_181, Class15.field_181, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE});
            this.field_14 = this.a("isValid", true, Boolean.TYPE, new Class[]{Class15.field_169});
            this.field_20 = this.a("checkLightFor", true, Boolean.TYPE, new Class[]{Class15.field_277, Class15.field_169});
        }
        this.field_1 = Class192.c() >= 23 ? this.a("getCollisionBoxes", true, List.class, new Class[]{Class15.field_2, Class15.field_182}) : this.a("getCollidingBoundingBoxes", true, List.class, new Class[]{Class15.field_2, Class15.field_182});
    }

    public Object c(Object object, Object object2) {
        return this.field_12.e(object, object2);
    }

    public Object b(Object object, int n, int n6) {
        return this.field_12.e(object, n, n6);
    }

    public boolean e(Object object, Object object2) {
        return this.field_16.h(object, object2);
    }

    public Object e(Object object) {
        return this.field_13.e(object, new Object[0]);
    }

    public Object a(Object object, Object object2, Object object3, boolean bl, boolean bl2, boolean bl3) {
        return this.field_9.e(object, object2, object3, bl, bl2, bl3);
    }

    public List b(Object object) {
        return (List)this.field_3.f(object);
    }

    public List c(Object object) {
        return (List)this.field_4.f(object);
    }

    public List d(Object object) {
        return (List)this.field_5.f(object);
    }

    public List a(Object object, Object object2, Object object3) {
        return (List)this.field_0.e(object, object2, object3);
    }

    public Object c(Object object, int n, int n6, int n10) {
        return this.field_21.e(object, n, n6, n10);
    }

    public Object a(Object object, Object object2) {
        return this.field_22.e(object, object2);
    }

    public List c(Object object, Object object2, Object object3) {
        return (List)this.field_1.e(object, object2, object3);
    }

    private boolean method_0(Object object, Object object2) {
        return this.field_2.h(object, object2);
    }

    private boolean method_1(Object object, Object object2) {
        return this.field_23.h(object, object2);
    }

    private void method_2(Object object, Object object2) {
        this.field_8.p(object, object2);
    }

    private Object method_3(Object object) {
        return this.field_6.f(object);
    }

    private boolean method_4(Object object, int n, int n6, int n10, int n11, int n12, int n13) {
        return this.field_10.h(object, n, n6, n10, n11, n12, n13);
    }

    private boolean method_5(Object object, Object object2, Object object3) {
        return this.field_10.h(object, object2, object3);
    }

    private Object method_6(Object object, int n, int n6) {
        return this.field_11.e(object, n, n6);
    }

    private int method_7(Object object, int n, int n6, int n10) {
        return this.field_24.o(object, n, n6, n10);
    }

    private boolean method_8(Object object, int n, int n6, int n10) {
        if (Class192.c() == 13) {
            return this.field_14.h(object, n, n6, n10);
        }
        return this.field_14.h(object, Class473.a(n, n6, n10).a());
    }

    private Object method_9(Object object, int n) {
        return this.field_17.e(object, n);
    }

    private boolean method_10(Object object) {
        return this.field_7.d(object);
    }

    private void method_11(Object object, int n, int n6, int n10, int n11, int n12, int n13) {
        this.field_15.p(object, n, n6, n10, n11, n12, n13);
    }

    static boolean method_12(Class734 class734, Object object, Object object2) {
        return class734.method_0(object, object2);
    }

    static boolean method_13(Class734 class734, Object object, Object object2) {
        return class734.method_1(object, object2);
    }

    static void method_14(Class734 class734, Object object, Object object2) {
        class734.method_2(object, object2);
    }

    static Object method_15(Class734 class734, Object object) {
        return class734.method_3(object);
    }

    static boolean method_16(Class734 class734, Object object, int n, int n6, int n10, int n11, int n12, int n13) {
        return class734.method_4(object, n, n6, n10, n11, n12, n13);
    }

    static boolean method_17(Class734 class734, Object object, Object object2, Object object3) {
        return class734.method_5(object, object2, object3);
    }

    static Object method_18(Class734 class734, Object object, int n, int n6) {
        return class734.method_6(object, n, n6);
    }

    static int method_19(Class734 class734, Object object, int n, int n6, int n10) {
        return class734.method_7(object, n, n6, n10);
    }

    static boolean method_20(Class734 class734, Object object, int n, int n6, int n10) {
        return class734.method_8(object, n, n6, n10);
    }

    static Object method_21(Class734 class734, Object object, int n) {
        return class734.method_9(object, n);
    }

    static boolean method_22(Class734 class734, Object object) {
        return class734.method_10(object);
    }

    static void method_23(Class734 class734, Object object, int n, int n6, int n10, int n11, int n12, int n13) {
        class734.method_11(object, n, n6, n10, n11, n12, n13);
    }

    public static void b(boolean bl) {
        field_25 = bl;
    }

    public static boolean d() {
        return field_25;
    }

    public static boolean e() {
        boolean bl = Class734.d();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_24(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class734.e()) {
            Class734.b(true);
        }
    }
}

