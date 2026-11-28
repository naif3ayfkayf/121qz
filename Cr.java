/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.ByteBuffer;
import manthe.e3;
import manthe.on;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class Cr {
    public int k;
    public int h;
    public int e;
    public int g;
    public boolean d;
    public int c;
    public int a;
    public int i;
    public float[] b;
    public int j;
    final boolean f = true;

    public Cr(int n, int n6, boolean bl) {
        this.d = bl;
        this.c = -1;
        this.a = -1;
        this.i = -1;
        this.b = new float[4];
        this.b[0] = 1.0f;
        this.b[1] = 1.0f;
        this.b[2] = 1.0f;
        this.b[3] = 0.0f;
        this.b(n, n6);
    }

    public void b(int n, int n6) {
        e3.g();
        if (this.c >= 0) {
            // empty if block
        }
        this.a(n, n6);
        this.e();
        GL30.glBindFramebuffer(36160, 0);
    }

    public void e() {
        int n = GL30.glCheckFramebufferStatus(36160);
        if (n != 36053) {
            on.a("Error creating fbo " + n);
        }
    }

    public void a(int n, int n6) {
        this.e = n;
        this.g = n6;
        this.k = n;
        this.h = n6;
        this.c = GL30.glGenFramebuffers();
        this.a = GL11.glGenTextures();
        if (this.d) {
            this.i = GL30.glGenRenderbuffers();
        }
        this.a(9728);
        e3.b(this.a);
        GL11.glTexImage2D(3553, 0, 32856, (int)this.k, (int)this.h, 0, 6408, 5121, (ByteBuffer)null);
        GL30.glBindFramebuffer(36160, (int)this.c);
        GL30.glFramebufferTexture2D(36160, 36064, 3553, (int)this.a, 0);
        if (this.d) {
            GL30.glBindRenderbuffer(36161, (int)this.i);
            GL30.glRenderbufferStorage(36161, 33190, (int)this.k, (int)this.h);
            GL30.glFramebufferRenderbuffer(36160, 36096, 36161, (int)this.i);
        }
        this.f();
        this.a();
    }

    public void d() {
    }

    public void a(boolean bl) {
        GL30.glBindFramebuffer(36160, (int)this.c);
        if (bl) {
            GL11.glViewport(0, 0, (int)this.e, (int)this.g);
        }
    }

    public void b() {
        e3.b(this.a);
    }

    public void c() {
        GL30.glBindFramebuffer(36160, 0);
    }

    public void a() {
        e3.b(0);
    }

    public void a(int n) {
        this.j = n;
        e3.b(this.a);
        GL11.glTexParameterf(3553, 10241, (float)n);
        GL11.glTexParameterf(3553, 10240, (float)n);
        GL11.glTexParameterf(3553, 10242, 10496.0f);
        GL11.glTexParameterf(3553, 10243, 10496.0f);
        e3.b(0);
    }

    public void f() {
        this.a(true);
        GL11.glClearColor((float)this.b[0], (float)this.b[1], (float)this.b[2], (float)this.b[3]);
        int n = 16384;
        if (this.d) {
            GL11.glClearDepth(1.0);
            n |= 0x100;
        }
        GL11.glClear((int)n);
        this.c();
    }
}

