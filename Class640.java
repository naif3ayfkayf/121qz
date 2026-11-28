/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class261;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class640
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    private final Class228 field_2;
    private final Class228 field_3;
    private Class228 field_4;
    private final Class64 field_5;

    public Class640() {
        super(Class15.field_105);
        if (Class192.c() >= 23) {
            this.field_0 = this.b("getEnchantmentLevel", true, Integer.TYPE, new Class[]{Class15.field_108, Class15.field_26});
            this.field_2 = this.b("getEnchantmentModifierDamage", true, Integer.TYPE, new Class[]{Iterable.class, Class15.field_114});
            this.field_4 = this.b("getDepthStriderModifier", true, Integer.TYPE, new Class[]{Class15.field_15});
            this.field_3 = this.b("applyEnchantmentModifierArray", true, Void.TYPE, new Class[]{Class15.field_106, Iterable.class});
            this.field_1 = this.b("getModifierForCreature", true, Float.TYPE, new Class[]{Class15.field_26, Class15.field_113});
        } else {
            if (Class192.c() > 13) {
                this.field_4 = this.b("getDepthStriderModifier", true, Integer.TYPE, new Class[]{Class15.field_2});
            }
            this.field_0 = this.b("getEnchantmentLevel", true, Integer.TYPE, new Class[]{Integer.TYPE, Class15.field_26});
            this.field_2 = this.b("getEnchantmentModifierDamage", true, Integer.TYPE, new Class[]{Class261.b(Class15.field_26), Class15.field_114});
            this.field_3 = this.b("applyEnchantmentModifierArray", true, Void.TYPE, new Class[]{Class15.field_106, Class261.b(Class15.field_26)});
            this.field_1 = this.b("func_152377_a", Class281.field_1, Float.TYPE, new Class[]{Class15.field_26, Class15.field_113});
        }
        this.field_5 = this.a(Class192.c() >= 23 ? "ENCHANTMENT_MODIFIER_DAMAGE" : "enchantmentModifierDamage", true, Class15.field_107);
    }

    private void method_0(Object object, Iterable iterable) {
        try {
            this.field_3.p(null, object, iterable);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void method_1(Object object, Object[] objectArray) {
        try {
            this.field_3.p(null, object, objectArray);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private float method_2(Object object, Object object2) {
        return this.field_1.f(null, object, object2);
    }

    private Object method_3() {
        return this.field_5.f(null);
    }

    private int method_4(Object object) {
        if (this.field_4 == null) {
            return 0;
        }
        return this.field_4.o(null, object);
    }

    private int method_5(int n, Object object) {
        return this.field_0.o(null, n, object);
    }

    private int method_6(Object object, Object object2) {
        return this.field_0.o(null, object, object2);
    }

    private int method_7(Object[] objectArray, Object object) {
        return this.field_2.o(null, objectArray, object);
    }

    private int method_8(Iterable iterable, Object object) {
        return this.field_2.o(null, iterable, object);
    }

    static int method_9(Class640 class640, Object object, Object object2) {
        return class640.method_6(object, object2);
    }

    static int method_10(Class640 class640, int n, Object object) {
        return class640.method_5(n, object);
    }

    static int method_11(Class640 class640, Object object) {
        return class640.method_4(object);
    }

    static float method_12(Class640 class640, Object object, Object object2) {
        return class640.method_2(object, object2);
    }

    static int method_13(Class640 class640, Iterable iterable, Object object) {
        return class640.method_8(iterable, object);
    }

    static int method_14(Class640 class640, Object[] objectArray, Object object) {
        return class640.method_7(objectArray, object);
    }

    static Object method_15(Class640 class640) {
        return class640.method_3();
    }

    static void method_16(Class640 class640, Object object, Iterable iterable) {
        class640.method_0(object, iterable);
    }

    static void method_17(Class640 class640, Object object, Object[] objectArray) {
        class640.method_1(object, objectArray);
    }
}

