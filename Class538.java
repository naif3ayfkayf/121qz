/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class538
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private final Class64 field_2 = this.b("rotateAngleX", true, Float.TYPE);
    private final Class64 field_3 = this.b("rotateAngleY", true, Float.TYPE);
    private final Class64 field_4 = this.b("rotateAngleZ", true, Float.TYPE);
    private final Class64 field_5 = this.b("offsetX", true, Float.TYPE);
    private final Class64 field_6 = this.b("offsetY", true, Float.TYPE);
    private final Class64 field_7 = this.b("offsetZ", true, Float.TYPE);
    private final Class64 field_8 = this.b("rotationPointX", true, Float.TYPE);
    private final Class64 field_9 = this.b("rotationPointY", true, Float.TYPE);
    private final Class64 field_10 = this.b("rotationPointZ", true, Float.TYPE);
    private static int field_11;

    public Class538() {
        super(Class15.field_112);
        this.field_0 = this.b("showModel", true, Boolean.TYPE);
        this.field_1 = this.b("isHidden", true, Boolean.TYPE);
    }

    private float method_0(Object object) {
        return this.field_2.b(object);
    }

    private float method_1(Object object) {
        return this.field_3.b(object);
    }

    private float method_2(Object object) {
        return this.field_4.b(object);
    }

    private float method_3(Object object) {
        return this.field_5.b(object);
    }

    private float method_4(Object object) {
        return this.field_6.b(object);
    }

    private float method_5(Object object) {
        return this.field_7.b(object);
    }

    private float method_6(Object object) {
        return this.field_8.b(object);
    }

    private float method_7(Object object) {
        return this.field_9.b(object);
    }

    private float method_8(Object object) {
        return this.field_10.b(object);
    }

    private void method_9(Object object, boolean bl) {
        this.field_0.a(object, bl);
    }

    private void method_10(Object object, boolean bl) {
        this.field_1.a(object, bl);
    }

    static float method_11(Class538 class538, Object object) {
        return class538.method_0(object);
    }

    static float method_12(Class538 class538, Object object) {
        return class538.method_1(object);
    }

    static float method_13(Class538 class538, Object object) {
        return class538.method_2(object);
    }

    static float method_14(Class538 class538, Object object) {
        return class538.method_3(object);
    }

    static float method_15(Class538 class538, Object object) {
        return class538.method_4(object);
    }

    static float method_16(Class538 class538, Object object) {
        return class538.method_5(object);
    }

    static float method_17(Class538 class538, Object object) {
        return class538.method_6(object);
    }

    static float method_18(Class538 class538, Object object) {
        return class538.method_7(object);
    }

    static float method_19(Class538 class538, Object object) {
        return class538.method_8(object);
    }

    static void method_20(Class538 class538, Object object, boolean bl) {
        class538.method_9(object, bl);
    }

    static void method_21(Class538 class538, Object object, boolean bl) {
        class538.method_10(object, bl);
    }

    public static void a(int n) {
        field_11 = n;
    }

    public static int f() {
        return field_11;
    }

    public static int e() {
        int n = Class538.f();
        if (n == 0) {
            return 18;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_22(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class538.f() != 0) {
            Class538.a(83);
        }
    }
}

