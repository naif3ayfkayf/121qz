/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class532
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    private final Class228 field_2;
    private final Class228 field_3;
    private final Class228 field_4;
    private final Class228 field_5;
    private final Class228 field_6;
    private final Class228 field_7;
    public final Class228 field_8;
    private final Class64 field_9;
    private final Class64 field_10;
    private final Class64 field_11;
    private final Class64 field_12;
    private final Class64 field_13;
    private final Class64 field_14;
    private final Class64 field_15;
    private final Class64 field_16;
    private final Class64 field_17;
    private final Class64 field_18;
    private final Class64 field_19;
    private final Class64 field_20;
    private final Class64 field_21;
    private final Class64 field_22;
    private final Class64 field_23;
    private final Class64 field_24;
    private final Class64 field_25;
    private final Class64 field_26;
    private final Class64 field_27;
    private final Class64 field_28;
    private final Class64 field_29;
    private final Class64 field_30;
    public Class228 field_31;
    public Class228 field_32;
    public Class228 field_33;
    public Class228 field_34;
    private Class64 field_35;
    private Class64 field_36;
    private Class64 field_37;
    private Class64 field_38;
    private static String[] field_39;

    public Class532() {
        super(Class15.field_1);
        if (Class192.c() == 13) {
            this.field_9 = this.b("thePlayer", true, Class15.field_167);
            this.field_12 = this.b("fontRenderer", true, Class15.field_17);
        } else {
            this.field_9 = Class192.c() >= 23 ? this.b("player", true, Class15.field_4) : this.b("thePlayer", true, Class15.field_4);
            this.field_12 = this.b("fontRendererObj", true, Class15.field_17);
            this.field_36 = this.b("renderManager", true, Class15.field_33);
            this.field_37 = this.b("renderItem", true, Class15.field_196);
            this.field_35 = this.b("leftClickCounter", true, Integer.TYPE);
        }
        this.field_11 = Class192.c() >= 23 ? this.b("world", true, Class15.field_14) : this.b("theWorld", true, Class15.field_14);
        this.field_27 = this.a("debugFPS", true, Integer.TYPE);
        this.field_29 = this.b("inGameHasFocus", true, Boolean.TYPE);
        this.field_10 = this.b("currentScreen", true, Class15.field_5);
        this.field_13 = this.b("gameSettings", true, Class15.field_10);
        this.field_14 = this.b("renderViewEntity", true, Class192.c() == 13 ? Class15.field_15 : Class15.field_2);
        this.field_15 = this.b("playerController", true, Class15.field_19);
        this.field_16 = this.b("objectMouseOver", true, Class15.field_183);
        this.field_17 = this.b("pointedEntity", true, Class15.field_2);
        this.field_18 = this.b("entityRenderer", true, Class15.field_20);
        this.field_19 = this.b("displayHeight", true, Integer.TYPE);
        this.field_20 = this.b("displayWidth", true, Integer.TYPE);
        this.field_21 = this.b("timer", true, Class15.field_75);
        this.field_22 = this.b("renderGlobal", true, Class15.field_85);
        this.field_23 = this.b("rightClickDelayTimer", true, Integer.TYPE);
        this.field_24 = this.b("mouseHelper", true, Class15.field_126);
        this.field_25 = this.b("session", true, Class15.field_9);
        this.field_26 = this.b("ingameGUI", true, Class15.field_258);
        this.field_30 = this.b("myNetworkManager", true, Class15.field_68);
        if (Class192.c() <= 15) {
            this.field_38 = this.b("effectRenderer", true, Class15.field_234);
        }
        this.field_28 = this.b("currentServerData", true, Class15.field_275);
        this.field_0 = this.b("getMinecraft", true, Class15.field_1, new Class[0]);
        this.field_1 = this.a("shutdown", true, Void.TYPE, new Class[0]);
        this.field_33 = this.a("displayGuiScreen", true, Void.TYPE, new Class[]{Class15.field_5});
        this.field_2 = this.a("setIngameFocus", true, Void.TYPE, new Class[0]);
        this.field_3 = this.a("getTextureManager", true, Class15.field_49, new Class[0]);
        this.field_4 = this.a("getFramebuffer", true, Class15.field_51, new Class[0]);
        this.field_5 = this.b("getSystemTime", true, Long.TYPE, new Class[0]);
        this.field_31 = this.a("runTick", true, Void.TYPE, new Class[0]);
        this.field_32 = this.a("func_147116_af", Class281.field_1, Void.TYPE, new Class[0]);
        this.field_34 = this.a("isSingleplayer", true, Boolean.TYPE, new Class[0]);
        this.field_6 = this.a("getIntegratedServer", true, Class15.field_274, new Class[0]);
        this.field_7 = this.a("getNetHandler", true, Class15.field_63, new Class[0]);
        this.field_8 = this.a("func_147121_ag", Class281.field_1, Void.TYPE, new Class[0]);
    }

    public Object x(Object object) {
        return this.field_26.f(object);
    }

    public int g() {
        return this.field_27.c(null);
    }

    public Object f() {
        return this.field_0.e(null, new Object[0]);
    }

    public Object l(Object object) {
        return this.field_7.e(object, new Object[0]);
    }

    public Object y(Object object) {
        return this.field_6.e(object, new Object[0]);
    }

    public Object o(Object object) {
        return this.field_28.f(object);
    }

    public Object k(Object object) {
        return this.field_9.f(object);
    }

    public void t(Object object) {
        this.field_1.p(object, new Object[0]);
    }

    public Object F(Object object) {
        return this.field_10.f(object);
    }

    public void c(Object object, Object object2) {
        this.field_10.a(object, object2);
    }

    public Object s(Object object) {
        return this.field_11.f(object);
    }

    public void e(Object object, Object object2) {
        this.field_33.p(object, object2);
    }

    public Object G(Object object) {
        return this.field_12.f(object);
    }

    public Object i(Object object) {
        return this.field_13.f(object);
    }

    public Object c(Object object) {
        return this.field_14.f(object);
    }

    public void f(Object object, Object object2) {
        this.field_14.a(object, object2);
    }

    public Object e(Object object) {
        return this.field_15.f(object);
    }

    public Object m(Object object) {
        return this.field_16.f(object);
    }

    public void d(Object object, Object object2) {
        this.field_16.a(object, object2);
    }

    public Object E(Object object) {
        return this.field_17.f(object);
    }

    public void b(Object object, Object object2) {
        this.field_17.a(object, object2);
    }

    public Object b(Object object) {
        return this.field_18.f(object);
    }

    public int q(Object object) {
        return this.field_20.c(object);
    }

    public int d(Object object) {
        return this.field_19.c(object);
    }

    public void c(Object object, int n) {
        this.field_20.a(object, n);
    }

    public void b(Object object, int n) {
        this.field_19.a(object, n);
    }

    public Object r(Object object) {
        return this.field_36.f(object);
    }

    public void B(Object object) {
        this.field_2.p(object, new Object[0]);
    }

    public boolean u(Object object) {
        return this.field_29.d(object);
    }

    public Object w(Object object) {
        return this.field_3.e(object, new Object[0]);
    }

    public Object C(Object object) {
        return this.field_4.e(object, new Object[0]);
    }

    private Object method_0(Object object) {
        return this.field_37.f(object);
    }

    private Object method_1(Object object) {
        return this.field_21.f(object);
    }

    private Object method_2(Object object) {
        return this.field_22.f(object);
    }

    private int method_3(Object object) {
        return this.field_23.c(object);
    }

    private void method_4(Object object, int n) {
        this.field_23.a(object, n);
    }

    private long method_5() {
        return this.field_5.l(null, new Object[0]);
    }

    private Object method_6(Object object) {
        return this.field_24.f(object);
    }

    public boolean j(Object object) {
        return this.field_29.d(object);
    }

    private Object method_7(Object object) {
        return this.field_38.f(object);
    }

    private void method_8(Object object, Object object2) {
        this.field_25.a(object, object2);
    }

    private Object method_9(Object object) {
        return this.field_25.f(object);
    }

    private boolean method_10(Object object) {
        return this.field_34.h(object, new Object[0]);
    }

    private int method_11(Object object) {
        return this.field_35.c(object);
    }

    private void method_12(Object object, int n) {
        this.field_35.a(object, n);
    }

    private Object method_13(Object object) {
        return this.field_30.f(object);
    }

    static Object method_14(Class532 class532, Object object) {
        return class532.method_0(object);
    }

    static Object method_15(Class532 class532, Object object) {
        return class532.method_2(object);
    }

    static int method_16(Class532 class532, Object object) {
        return class532.method_3(object);
    }

    static void method_17(Class532 class532, Object object, int n) {
        class532.method_4(object, n);
    }

    static Object method_18(Class532 class532, Object object) {
        return class532.method_1(object);
    }

    static long method_19(Class532 class532) {
        return class532.method_5();
    }

    static Object method_20(Class532 class532, Object object) {
        return class532.method_6(object);
    }

    static Object method_21(Class532 class532, Object object) {
        return class532.method_7(object);
    }

    static Object method_22(Class532 class532, Object object) {
        return class532.method_9(object);
    }

    static void method_23(Class532 class532, Object object, Object object2) {
        class532.method_8(object, object2);
    }

    static boolean method_24(Class532 class532, Object object) {
        return class532.method_10(object);
    }

    static int method_25(Class532 class532, Object object) {
        return class532.method_11(object);
    }

    static void method_26(Class532 class532, Object object, int n) {
        class532.method_12(object, n);
    }

    static Object method_27(Class532 class532, Object object) {
        return class532.method_13(object);
    }

    public static void b(String[] stringArray) {
        field_39 = stringArray;
    }

    public static String[] d() {
        return field_39;
    }

    static {
        if (Class532.d() == null) {
            Class532.b(new String[5]);
        }
    }
}

