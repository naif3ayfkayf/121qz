/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashMap;
import manthe.Class273;
import manthe.Class336;
import manthe.Class367;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;

public final class Class978 {
    private final static Class978 field_0 = new Class978();
    private final HashMap<Integer, Class273> field_1 = new HashMap();
    private int field_2 = 1;
    private boolean field_3;

    public static Class978 b() {
        return field_0;
    }

    public static void j() {
        Class367 class367 = Class336.w();
        if (class367.d() && class367.f() > -1) {
            Class978.a(class367);
            class367.a(-1);
        }
    }

    public static void a(Class367 class367) {
        EXTFramebufferObject.glDeleteRenderbuffersEXT((int)class367.f());
        int n = EXTFramebufferObject.glGenRenderbuffersEXT();
        EXTFramebufferObject.glBindRenderbufferEXT(36161, (int)n);
        EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, (int)Class336.F(), (int)Class336.H());
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, (int)n);
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, (int)n);
    }

    public void a(boolean bl) {
        this.field_3 = bl;
    }

    public void e() {
        if (this.field_2 == 1) {
            GL11.glClearStencil(0);
            GL11.glClear(1024);
        }
        GL11.glEnable(2960);
        ++this.field_2;
        if (this.field_2 > this.k()) {
            System.out.println("StencilUtil: Reached maximum amount of layers!");
            this.field_2 = 1;
        }
    }

    public void i() {
        if (this.field_2 == 1) {
            System.out.println("StencilUtil: No layers found!");
            return;
        }
        --this.field_2;
        if (this.field_2 == 1) {
            GL11.glDisable(2960);
        } else {
            Class273 class273 = this.field_1.remove(this.field_2);
            if (class273 != null) {
                class273.a();
            }
        }
    }

    public void c() {
        GL11.glClearStencil(0);
        GL11.glClear(1024);
        this.field_1.clear();
        this.field_2 = 1;
    }

    public void a() {
        this.a(new Class273(this, this.field_3 ? 519 : 512, this.field_2, this.k(), 7681, 7680, 7680));
    }

    public void b(boolean bl) {
        this.a(new Class273(this, this.field_3 ? 519 : 512, bl ? this.field_2 : this.field_2 - 1, this.k(), 7681, 7681, 7681));
    }

    public void f() {
        this.a(new Class273(this, 517, this.field_2, this.k(), 7680, 7680, 7680));
    }

    public void g() {
        this.a(new Class273(this, 514, this.field_2, this.k(), 7680, 7680, 7680));
    }

    public Class273 l() {
        return this.field_1.get(this.field_2);
    }

    public void a(Class273 class273) {
        GL11.glStencilFunc((int)Class273.field_0, (int)Class273.field_1, (int)Class273.field_2);
        GL11.glStencilOp((int)Class273.field_3, (int)Class273.field_4, (int)Class273.field_5);
        this.field_1.put(this.field_2, class273);
    }

    public int h() {
        return this.field_2;
    }

    public int d() {
        return GL11.glGetInteger(3415);
    }

    public int k() {
        return (int)(Math.pow(2.0, this.d()) - 1.0);
    }

    public void a(double d3, double d4, double d5) {
        GL11.glBegin(6);
        int n = 0;
        while (true) {
            if (n > 360) {
                GL11.glEnd();
                return;
            }
            double d6 = Math.sin((double)n * Math.PI / 180.0) * d5;
            double d7 = Math.cos((double)n * Math.PI / 180.0) * d5;
            GL11.glVertex2d((double)(d3 + d6), (double)(d4 + d7));
            ++n;
        }
    }

    public void a(double d3, double d4, double d5, double d6) {
        GL11.glBegin(7);
        GL11.glVertex2d((double)d3, (double)d6);
        GL11.glVertex2d((double)d5, (double)d6);
        GL11.glVertex2d((double)d5, (double)d4);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glEnd();
    }
}

