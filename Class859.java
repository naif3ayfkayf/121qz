/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.awt.Color;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1516;
import manthe.Class336;
import manthe.Class347;
import manthe.Class970;
import org.lwjgl.opengl.GL11;

public class Class859 {
    private static int field_0 = 0;
    private final int field_1;
    private final int field_2;
    private final int field_3;
    private static boolean field_4;

    public Class859(String string, int n) {
        this.field_1 = n;
        this.field_3 = field_0++;
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_2 = string != null ? Class1.mf(this.field_3, n, string) : 0;
    }

    public void a(String string, double d3, double d4, int n, boolean bl) {
        if (Class1516.ag()) {
            double d5;
            double d6 = d5 = Class1516.field_2.field_9.u() != false ? 1.0 : (double)Class336.s().x();
            if (d5 == 0.0) {
                d5 = 3.0;
            }
            if (!bl) {
                d5 = 1.0;
            }
            int n6 = GL11.glGetInteger(32873);
            boolean bl2 = GL11.glIsEnabled(3042);
            boolean bl3 = GL11.glIsEnabled(3553);
            boolean bl4 = GL11.glIsEnabled(2896);
            boolean bl5 = GL11.glIsEnabled(3008);
            if (!bl2) {
                Class347.r();
            }
            if (!bl3) {
                Class347.p();
            }
            if (bl4) {
                Class347.l();
            }
            if (!bl5) {
                Class347.k();
            }
            if (n6 != this.field_2) {
                Class347.b(this.field_2);
            }
            double d7 = 0.5 / d5;
            double d8 = 1.0 / d7;
            GL11.glScaled((double)d7, (double)d7, (double)d7);
            Class1.ds(this.field_3, string, 130.0 * d8, d4 * d8, n);
            GL11.glScaled((double)d8, (double)d8, (double)d8);
            if (n6 != this.field_2) {
                Class347.b(n6);
            }
            if (!bl5) {
                Class347.i();
            }
            if (bl4) {
                Class347.n();
            }
            if (!bl2) {
                Class347.f();
            }
            if (!bl3) {
                Class347.j();
            }
        } else {
            double d10;
            double d11 = d10 = Class1516.field_2.field_9.u() != false ? 1.0 : (double)Class336.s().x();
            if (d10 == 0.0) {
                d10 = 3.0;
            }
            Class970.a(new Color(n));
            if ((double)this.field_1 >= 15.0 * d10) {
                Class336.m().c(string, 130.0, d4, n);
            } else {
                Class336.m().a(string, 130.0, d4, n, 0.5);
            }
        }
    }

    public void c(String string, double d3, double d4, int n, boolean bl) {
        String string2 = "";
        char[] cArray = string.toCharArray();
        int n6 = 0;
        while (true) {
            if (n6 >= cArray.length) {
                this.a(string2, 130.0, d4, n, bl);
                return;
            }
            char c2 = cArray[n6];
            if (c2 == '\u00a7') {
                ++n6;
            } else {
                string2 = string2 + c2;
            }
            ++n6;
        }
    }

    public void a(String string, double d3, double d4, Color color) {
        this.a(string, 130.0, d4, color.getRGB(), true);
    }

    public void c(String string, double d3, double d4, int n) {
        this.a(string, 130.0, d4, n, true);
    }

    public void a(String string, double d3, double d4, int n) {
        if (Class1516.ag()) {
            this.c(string, 130.5, d4 + 0.5, Integer.MIN_VALUE, true);
            this.a(string, 130.0, d4, n, true);
        } else {
            Class336.m().d(string, 130.0, d4, n);
        }
    }

    public void b(String string, double d3, double d4, int n, boolean bl) {
        if (Class1516.ag()) {
            this.c(string, 130.5, d4 + 0.5, Integer.MIN_VALUE, bl);
            this.a(string, 130.0, d4, n, bl);
        } else {
            Class336.m().d(string, 130.0, d4, n);
        }
    }

    public void c(String string, double d3, double d4, Color color) {
        if (Class1516.ag()) {
            this.c(string, 130.5, d4 + 0.5, Integer.MIN_VALUE, true);
            this.a(string, 130.0, d4, color);
        } else {
            Class336.m().d(string, 130.0, d4, color);
        }
    }

    public double a(String string) {
        return this.a(string, true);
    }

    public double a(String string, boolean bl) {
        int n;
        if (!Class1516.ag()) {
            return Class336.m().b(string) / 2;
        }
        int n6 = n = Class1516.field_2.field_9.u() != false ? 1 : Class336.s().x();
        if (n == 0) {
            n = 3;
        }
        if (!bl) {
            n = 1;
        }
        if (string.equals("")) {
            return 0.0;
        }
        return Class1.gsh(this.field_3, string) / (double)(2 * n);
    }

    public double b(String string, boolean bl) {
        int n;
        int n6 = n = Class1516.field_2.field_9.u() != false ? 1 : Class336.s().x();
        if (n == 0) {
            n = 3;
        }
        if (!bl) {
            n = 1;
        }
        if (Class1516.ag()) {
            return Class1.gsw(this.field_3, string) / (double)(2 * n);
        }
        int n10 = Class336.m().c(string);
        if (this.field_1 < 16 * n) {
            n10 = (int)((double)n10 * 0.5);
        }
        return n10;
    }

    public double b(String string) {
        return this.b(string, true);
    }

    public void b(String string, double d3, double d4, int n) {
        this.a(string, 130.0 - this.b(string) / 2.0, d4, n, true);
    }

    public void b(String string, double d3, double d4, Color color) {
        this.b(string, 130.0, d4, color.getRGB());
    }

    public void d(String string, double d3, double d4, Color color) {
        if (Class1516.ag()) {
            this.b(string, 130.5, d4 + 0.5, Integer.MIN_VALUE);
            this.b(string, 130.0, d4, color);
        } else {
            this.c(string, 130.0 - this.b(string) / 2.0, d4, color);
        }
    }

    public int b() {
        return this.field_3;
    }

    public int a() {
        return this.field_1;
    }

    static {
        Class859.b(true);
    }

    public static void b(boolean bl) {
        field_4 = bl;
    }

    public static boolean c() {
        return field_4;
    }

    public static boolean d() {
        boolean bl = Class859.c();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

