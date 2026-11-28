/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.util.ArrayList;
import manthe.Class192;
import manthe.Class281;
import manthe.Class370;
import manthe.Class391;
import manthe.Class552;
import org.lwjgl.opengl.GL11;

public class Class347
extends Class281 {
    public Class347(Object object) {
        super(object);
    }

    private static boolean method_0() {
        return Class192.c() == 13 || Class1.iv();
    }

    public static void b(int n) {
        if (Class192.c() == 13) {
            GL11.glBindTexture(3553, (int)n);
            return;
        }
        int n6 = Class552.method_20(Class347.a.M().field_53);
        Class391 class391 = Class347.h().get(n6);
        if (n != class391.f()) {
            class391.a(n);
            GL11.glBindTexture(3553, (int)n);
        }
    }

    public static void i() {
        if (Class347.method_0()) {
            GL11.glDisable(3008);
            return;
        }
        Class552.method_21(Class347.a.M().field_53);
    }

    public static void n() {
        if (Class347.method_0()) {
            GL11.glEnable(2896);
            return;
        }
        Class552.method_22(Class347.a.M().field_53);
    }

    public static void l() {
        if (Class347.method_0()) {
            GL11.glDisable(2896);
            return;
        }
        Class552.method_23(Class347.a.M().field_53);
    }

    public static void a(boolean bl) {
        if (Class347.method_0()) {
            GL11.glDepthMask((boolean)bl);
            return;
        }
        Class552.method_24(Class347.a.M().field_53, bl);
    }

    public static void g() {
        if (Class347.method_0()) {
            GL11.glEnable(2929);
            return;
        }
        Class552.method_25(Class347.a.M().field_53);
    }

    public static void u() {
        if (Class347.method_0()) {
            GL11.glDisable(2929);
            return;
        }
        Class552.method_26(Class347.a.M().field_53);
    }

    public static void r() {
        if (Class192.c() == 13) {
            GL11.glEnable(3042);
            return;
        }
        Class347.s().f().a(true);
    }

    public static void f() {
        if (Class192.c() == 13) {
            GL11.glDisable(3042);
            return;
        }
        Class347.s().f().a(false);
    }

    public static void a(int n, int n6, int n10, int n11) {
        if (Class347.method_0()) {
            GL11.glBlendFunc((int)n, (int)n6);
            return;
        }
        Class552.method_27(Class347.a.M().field_53, n, n6, n10, n11);
    }

    public static void p() {
        if (Class347.method_0()) {
            GL11.glEnable(3553);
            return;
        }
        Class552.method_28(Class347.a.M().field_53);
    }

    public static void j() {
        if (Class347.method_0()) {
            GL11.glDisable(3553);
            return;
        }
        Class552.method_29(Class347.a.M().field_53);
    }

    public static void a(float f10, float f11, float f12, float f13) {
        if (Class347.method_0()) {
            GL11.glColor4f((float)f10, (float)f11, (float)f12, (float)f13);
            return;
        }
        Class552.method_30(Class347.a.M().field_53, f10, f11, f12, f13);
    }

    public static void k() {
        if (Class347.method_0()) {
            GL11.glEnable(3008);
            return;
        }
        Class552.method_31(Class347.a.M().field_53);
    }

    public static void a(int n) {
        if (Class347.method_0()) {
            return;
        }
        Class552.method_32(Class347.a.M().field_53, n);
    }

    public static int q() {
        return GL11.glGetInteger(32873);
    }

    public static void t() {
        if (Class347.method_0()) {
            GL11.glEnable(2884);
            return;
        }
        Class552.method_33(Class347.a.M().field_53);
    }

    public static void m() {
        if (Class347.method_0()) {
            GL11.glDisable(2884);
            return;
        }
        Class552.method_34(Class347.a.M().field_53);
    }

    public static ArrayList<Class391> h() {
        ArrayList<Class391> arrayList = new ArrayList<Class391>();
        Object[] objectArray = Class552.method_35(Class347.a.M().field_53);
        int n = objectArray.length;
        int n6 = 0;
        while (n6 < n) {
            Object object = objectArray[n6];
            arrayList.add(new Class391(object));
            ++n6;
        }
        return arrayList;
    }

    public static Class370 s() {
        return new Class370(Class552.method_36(Class347.a.M().field_53));
    }
}

