/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import manthe.Class1003;
import manthe.Class1516;
import manthe.Class193;
import manthe.Class282;
import manthe.Class336;
import manthe.Class45;
import manthe.Class939;
import manthe.Class956;
import org.lwjgl.opengl.GL11;

public class Class1434 {
    private final ArrayBlockingQueue<Class939> field_0 = new ArrayBlockingQueue(20);
    private long field_1;
    private static String[] field_2;

    public void a(String string, String string2, long l) {
        this.a(new Class45(Class956.INFO, string, new Class1003(string2), 0.0, 0.0, l));
    }

    public void a(String string, String string2, Class956 class956, long l) {
        this.a(new Class45(class956, string, new Class1003(string2, class956), 0.0, 0.0, l));
    }

    public void a(Class939 class939) {
        if (!Class1516.field_2.field_16.u().booleanValue()) {
            return;
        }
        double d3 = class939.e() + 16.0;
        for (Class939 class9392 : this.field_0) {
            d3 += class9392.e() + 2.0;
        }
        class939.c(-130.0);
        class939.d(0.0);
        class939.a(-class939.b());
        if (this.field_0.remainingCapacity() == 0) {
            this.field_0.remove();
        }
        this.field_0.add(class939);
    }

    public void c() {
        int n = GL11.glGetInteger(3009);
        float f10 = GL11.glGetFloat(3010);
        GL11.glAlphaFunc(516, 0.0f);
        Class282 class282 = Class282.a(new Class336(), Class336.F(), Class336.H());
        double d3 = -14.0;
        long l = System.currentTimeMillis() - this.field_1;
        this.field_1 = System.currentTimeMillis();
        ArrayList<Class939> arrayList = new ArrayList<Class939>();
        float f11 = Class1516.ac();
        if (!Class1516.field_2.field_9.u().booleanValue()) {
            f11 = 1.0f;
        }
        for (Class939 class939 : this.field_0) {
            class939.b(d3 -= class939.e() + 2.0);
            int n6 = (int)(Math.abs(class939.d() - class939.a()) * 0.3);
            int n10 = (int)(Math.abs(class939.f() - class939.h()) * 0.3);
            double d4 = Class1434.a(class939.d(), class939.a(), l, n6);
            double d5 = Class1434.a(class939.f(), class939.h(), l, n10);
            class939.d(d4);
            class939.c(d5);
            class939.a((float)class282.g() / f11, (float)class282.h() / f11);
            if (!class939.g()) continue;
            arrayList.add(class939);
        }
        Iterator<Class939> iterator = arrayList.iterator();
        while (true) {
            Class939 class939;
            if (!iterator.hasNext()) {
                GL11.glAlphaFunc((int)n, (float)f10);
                return;
            }
            class939 = iterator.next();
            this.field_0.remove(class939);
        }
    }

    public static double a(double d3, double d4, long l, double d5) {
        if (d3 == d4) {
            return d3;
        }
        double d6 = Math.max(d5 * (double)Math.max(1L, l) / 16.666666666666668, 0.1);
        return d4 + Class193.a(d3 - d4, -d6, d6);
    }

    public static void b(String[] stringArray) {
        field_2 = stringArray;
    }

    public static String[] b() {
        return field_2;
    }

    static {
        if (Class1434.b() == null) {
            Class1434.b(new String[2]);
        }
    }
}

