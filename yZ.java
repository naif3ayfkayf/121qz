/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import manthe.Y;
import manthe.al_0;
import manthe.d0_0;
import manthe.ds_2;
import manthe.oq;
import manthe.pJ;
import manthe.qY;
import manthe.zu_0;
import org.lwjgl.opengl.GL11;

public class yZ {
    private final ArrayBlockingQueue<oq> d = new ArrayBlockingQueue(20);
    private long c;
    private static String[] b;

    public void a(String string, String string2, long l) {
        this.a(new al_0(pJ.INFO, string, new qY(string2), 0.0, 0.0, l));
    }

    public void a(String string, String string2, pJ pJ2, long l) {
        this.a(new al_0(pJ2, string, new qY(string2, pJ2), 0.0, 0.0, l));
    }

    public void a(oq oq2) {
        if (!zu_0.T.F.u().booleanValue()) {
            return;
        }
        double d3 = oq2.e() + 16.0;
        for (oq oq3 : this.d) {
            d3 += oq3.e() + 2.0;
        }
        oq2.c(-130.0);
        oq2.d(0.0);
        oq2.a(-oq2.b());
        if (this.d.remainingCapacity() == 0) {
            this.d.remove();
        }
        this.d.add(oq2);
    }

    public void c() {
        int n = GL11.glGetInteger(3009);
        float f10 = GL11.glGetFloat(3010);
        GL11.glAlphaFunc(516, 0.0f);
        d0_0 d0_02 = d0_0.a(new ds_2(), ds_2.F(), ds_2.H());
        double d3 = -14.0;
        long l = System.currentTimeMillis() - this.c;
        this.c = System.currentTimeMillis();
        ArrayList<oq> arrayList = new ArrayList<oq>();
        float f11 = zu_0.ac();
        if (!zu_0.T.aa.u().booleanValue()) {
            f11 = 1.0f;
        }
        for (oq oq2 : this.d) {
            oq2.b(d3 -= oq2.e() + 2.0);
            int n6 = (int)(Math.abs(oq2.d() - oq2.a()) * 0.3);
            int n10 = (int)(Math.abs(oq2.f() - oq2.h()) * 0.3);
            double d4 = yZ.a(oq2.d(), oq2.a(), l, n6);
            double d5 = yZ.a(oq2.f(), oq2.h(), l, n10);
            oq2.d(d4);
            oq2.c(d5);
            oq2.a((float)d0_02.g() / f11, (float)d0_02.h() / f11);
            if (!oq2.g()) continue;
            arrayList.add(oq2);
        }
        Iterator<oq> iterator = arrayList.iterator();
        while (true) {
            oq oq2;
            if (!iterator.hasNext()) {
                GL11.glAlphaFunc((int)n, (float)f10);
                return;
            }
            oq2 = iterator.next();
            this.d.remove(oq2);
        }
    }

    public static double a(double d3, double d4, long l, double d5) {
        if (d3 == d4) {
            return d3;
        }
        double d6 = Math.max(d5 * (double)Math.max(1L, l) / 16.666666666666668, 0.1);
        return d4 + Y.a(d3 - d4, -d6, d6);
    }

    public static void b(String[] stringArray) {
        b = stringArray;
    }

    public static String[] b() {
        return b;
    }

    static {
        if (yZ.b() == null) {
            yZ.b(new String[2]);
        }
    }
}

