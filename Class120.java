/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.ByteBuffer;
import manthe.Class347;
import manthe.Class938;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class Class120 {
    public int field_0;
    public int field_1;
    public int field_2;
    public int field_3;
    public boolean field_4;
    public int field_5;
    public int field_6;
    public int field_7;
    public float[] field_8;
    public int field_9;
    final boolean field_10 = true;

    public Class120(int n, int n6, boolean bl) {
        this.field_4 = bl;
        this.field_5 = -1;
        this.field_6 = -1;
        this.field_7 = -1;
        this.field_8 = new float[4];
        this.field_8[0] = 1.0f;
        this.field_8[1] = 1.0f;
        this.field_8[2] = 1.0f;
        this.field_8[3] = 0.0f;
        this.b(n, n6);
    }

    public void b(int n, int n6) {
        Class347.g();
        if (this.field_5 >= 0) {
            // empty if block
        }
        this.a(n, n6);
        this.e();
        GL30.glBindFramebuffer(36160, 0);
    }

    public void e() {
        int n = GL30.glCheckFramebufferStatus(36160);
        if (n != 36053) {
            Class938.a("Error creating fbo " + n);
        }
    }

    public void a(int n, int n6) {
        this.field_2 = n;
        this.field_3 = n6;
        this.field_0 = n;
        this.field_1 = n6;
        this.field_5 = GL30.glGenFramebuffers();
        this.field_6 = GL11.glGenTextures();
        if (this.field_4) {
            this.field_7 = GL30.glGenRenderbuffers();
        }
        this.a(9728);
        Class347.b(this.field_6);
        GL11.glTexImage2D(3553, 0, 32856, (int)this.field_0, (int)this.field_1, 0, 6408, 5121, (ByteBuffer)null);
        GL30.glBindFramebuffer(36160, (int)this.field_5);
        GL30.glFramebufferTexture2D(36160, 36064, 3553, (int)this.field_6, 0);
        if (this.field_4) {
            GL30.glBindRenderbuffer(36161, (int)this.field_7);
            GL30.glRenderbufferStorage(36161, 33190, (int)this.field_0, (int)this.field_1);
            GL30.glFramebufferRenderbuffer(36160, 36096, 36161, (int)this.field_7);
        }
        this.f();
        this.a();
    }

    public void d() {
    }

    public void a(boolean bl) {
        GL30.glBindFramebuffer(36160, (int)this.field_5);
        if (bl) {
            GL11.glViewport(0, 0, (int)this.field_2, (int)this.field_3);
        }
    }

    public void b() {
        Class347.b(this.field_6);
    }

    public void c() {
        GL30.glBindFramebuffer(36160, 0);
    }

    public void a() {
        Class347.b(0);
    }

    public void a(int n) {
        this.field_9 = n;
        Class347.b(this.field_6);
        GL11.glTexParameterf(3553, 10241, (float)n);
        GL11.glTexParameterf(3553, 10240, (float)n);
        GL11.glTexParameterf(3553, 10242, 10496.0f);
        GL11.glTexParameterf(3553, 10243, 10496.0f);
        Class347.b(0);
    }

    public void f() {
        this.a(true);
        GL11.glClearColor((float)this.field_8[0], (float)this.field_8[1], (float)this.field_8[2], (float)this.field_8[3]);
        int n = 16384;
        if (this.field_4) {
            GL11.glClearDepth(1.0);
            n |= 0x100;
        }
        GL11.glClear((int)n);
        this.c();
    }
}

