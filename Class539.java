/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class539
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    private final Class228 field_2;
    private final Class228 field_3;
    private final Class228 field_4;
    private final Class228 field_5;
    private final Class228 field_6;
    private final Class228 field_7;
    private final Class228 field_8;
    private final Class228 field_9;
    private final Class64 field_10 = this.b("width", true, Integer.TYPE);
    private final Class64 field_11 = this.b("height", true, Integer.TYPE);
    private static boolean field_12;

    public Class539() {
        super(Class15.field_5);
        this.field_0 = this.a("initGui", true, Void.TYPE, new Class[0]);
        this.field_1 = this.a("onGuiClosed", true, Void.TYPE, new Class[0]);
        this.field_2 = this.a("updateScreen", true, Void.TYPE, new Class[0]);
        this.field_3 = this.a("keyTyped", true, Void.TYPE, new Class[]{Character.TYPE, Integer.TYPE});
        this.field_4 = this.a("mouseClicked", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
        this.field_9 = this.a("doesGuiPauseGame", true, Boolean.TYPE, new Class[0]);
        this.field_5 = Class192.c() == 13 ? this.a("mouseMovedOrUp", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE}) : this.a("mouseReleased", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
        this.field_6 = this.a("handleMouseInput", true, Void.TYPE, new Class[0]);
        this.field_7 = this.a("drawScreen", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Float.TYPE});
        this.field_8 = this.a("drawDefaultBackground", true, Void.TYPE, new Class[0]);
    }

    public boolean d(Object object) {
        return this.field_9.h(object, new Object[0]);
    }

    public void e(Object object) {
        this.field_0.a(object, new Object[0]);
    }

    public void a(Object object) {
        this.field_1.a(object, new Object[0]);
    }

    public void f(Object object) {
        this.field_2.a(object, new Object[0]);
    }

    public void a(Object object, char c2, int n) {
        this.field_3.a(object, new Object[]{Character.valueOf(c2), n});
    }

    public void a(Object object, int n, int n6, int n10) {
        this.field_4.a(object, new Object[]{n, n6, n10});
    }

    public void b(Object object, int n, int n6, int n10) {
        this.field_5.a(object, new Object[]{n, n6, n10});
    }

    public void h(Object object) {
        this.field_6.a(object, new Object[0]);
    }

    public void a(Object object, int n, int n6, float f10) {
        this.field_7.a(object, new Object[]{n, n6, Float.valueOf(f10)});
    }

    private int method_0(Object object) {
        return this.field_10.c(object);
    }

    private int method_1(Object object) {
        return this.field_11.c(object);
    }

    private void method_2(Object object) {
        this.field_8.p(object, new Object[0]);
    }

    static int method_3(Class539 class539, Object object) {
        return class539.method_0(object);
    }

    static int method_4(Class539 class539, Object object) {
        return class539.method_1(object);
    }

    static void method_5(Class539 class539, Object object) {
        class539.method_2(object);
    }

    public static void b(boolean bl) {
        field_12 = bl;
    }

    public static boolean f() {
        return field_12;
    }

    public static boolean e() {
        boolean bl = Class539.f();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_6(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class539.e()) {
            Class539.b(true);
        }
    }
}

