/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.a;
import java.util.ArrayList;
import manthe.V;
import manthe.cy_0;
import manthe.eQ;
import manthe.ek_0;
import manthe.hP;
import org.lwjgl.opengl.GL11;

public class e3
extends cy_0 {
    public e3(Object object) {
        super(object);
    }

    private static boolean o() {
        return V.c() == 13 || a.a.iv();
    }

    public static void b(int n) {
        if (V.c() == 13) {
            GL11.glBindTexture(3553, (int)n);
            return;
        }
        int n6 = hP.c(e3.a.M().b7);
        ek_0 ek_02 = e3.h().get(n6);
        if (n != ek_02.f()) {
            ek_02.a(n);
            GL11.glBindTexture(3553, (int)n);
        }
    }

    public static void i() {
        if (e3.o()) {
            GL11.glDisable(3008);
            return;
        }
        hP.m(e3.a.M().b7);
    }

    public static void n() {
        if (e3.o()) {
            GL11.glEnable(2896);
            return;
        }
        hP.b(e3.a.M().b7);
    }

    public static void l() {
        if (e3.o()) {
            GL11.glDisable(2896);
            return;
        }
        hP.j(e3.a.M().b7);
    }

    public static void a(boolean bl) {
        if (e3.o()) {
            GL11.glDepthMask((boolean)bl);
            return;
        }
        hP.a(e3.a.M().b7, bl);
    }

    public static void g() {
        if (e3.o()) {
            GL11.glEnable(2929);
            return;
        }
        hP.e(e3.a.M().b7);
    }

    public static void u() {
        if (e3.o()) {
            GL11.glDisable(2929);
            return;
        }
        hP.f(e3.a.M().b7);
    }

    public static void r() {
        if (V.c() == 13) {
            GL11.glEnable(3042);
            return;
        }
        e3.s().f().a(true);
    }

    public static void f() {
        if (V.c() == 13) {
            GL11.glDisable(3042);
            return;
        }
        e3.s().f().a(false);
    }

    public static void a(int n, int n6, int n10, int n11) {
        if (e3.o()) {
            GL11.glBlendFunc((int)n, (int)n6);
            return;
        }
        hP.a(e3.a.M().b7, n, n6, n10, n11);
    }

    public static void p() {
        if (e3.o()) {
            GL11.glEnable(3553);
            return;
        }
        hP.h(e3.a.M().b7);
    }

    public static void j() {
        if (e3.o()) {
            GL11.glDisable(3553);
            return;
        }
        hP.g(e3.a.M().b7);
    }

    public static void a(float f10, float f11, float f12, float f13) {
        if (e3.o()) {
            GL11.glColor4f((float)f10, (float)f11, (float)f12, (float)f13);
            return;
        }
        hP.a(e3.a.M().b7, f10, f11, f12, f13);
    }

    public static void k() {
        if (e3.o()) {
            GL11.glEnable(3008);
            return;
        }
        hP.a(e3.a.M().b7);
    }

    public static void a(int n) {
        if (e3.o()) {
            return;
        }
        hP.a(e3.a.M().b7, n);
    }

    public static int q() {
        return GL11.glGetInteger(32873);
    }

    public static void t() {
        if (e3.o()) {
            GL11.glEnable(2884);
            return;
        }
        hP.l(e3.a.M().b7);
    }

    public static void m() {
        if (e3.o()) {
            GL11.glDisable(2884);
            return;
        }
        hP.i(e3.a.M().b7);
    }

    public static ArrayList<ek_0> h() {
        ArrayList<ek_0> arrayList = new ArrayList<ek_0>();
        Object[] objectArray = hP.k(e3.a.M().b7);
        int n = objectArray.length;
        int n6 = 0;
        while (n6 < n) {
            Object object = objectArray[n6];
            arrayList.add(new ek_0(object));
            ++n6;
        }
        return arrayList;
    }

    public static eQ s() {
        return new eQ(hP.d(e3.a.M().b7));
    }
}

