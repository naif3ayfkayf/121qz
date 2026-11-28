/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import manthe.Class120;
import manthe.Class347;
import manthe.Class388;
import manthe.Class424;
import manthe.Class970;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

class Class244 {
    Class120 field_0;

    Class244() {
    }

    void method_0(float f10, float f11, int n, int n6, float f12) {
        GL11.glEnable(2903);
        boolean bl = GL11.glIsEnabled(3553);
        boolean bl2 = GL11.glIsEnabled(2896);
        boolean bl3 = GL11.glIsEnabled(3008);
        boolean bl4 = GL11.glIsEnabled(3042);
        if (!bl) {
            Class347.p();
        }
        if (bl2) {
            Class347.l();
        }
        if (bl2) {
            Class347.l();
        }
        if (!bl3) {
            Class347.k();
        }
        if (!bl4) {
            Class347.r();
        }
        int n10 = GL11.glGetInteger(36006);
        int n11 = GL11.glGetInteger(32873);
        this.field_0.b();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, (float)f12);
        GL11.glPushMatrix();
        float f13 = 0.0f;
        float f14 = 1.0f;
        float f15 = 1.0f;
        float f16 = 0.0f;
        GL11.glBegin(7);
        GL11.glTexCoord2f((float)f15, (float)f14);
        GL11.glVertex2f((float)(f10 + (float)n), (float)f11);
        GL11.glTexCoord2f((float)f13, (float)f14);
        GL11.glVertex2f((float)f10, (float)f11);
        GL11.glTexCoord2f((float)f13, (float)f16);
        GL11.glVertex2f((float)f10, (float)(f11 + (float)n6));
        GL11.glTexCoord2f((float)f15, (float)f16);
        GL11.glVertex2f((float)(f10 + (float)n), (float)(f11 + (float)n6));
        GL11.glEnd();
        GL11.glPopMatrix();
        this.field_0.a();
        Class347.b(n11);
        if (!bl) {
            Class347.j();
        }
        if (bl2) {
            Class347.n();
        }
        if (bl3) {
            Class347.k();
        }
        if (bl4) {
            Class347.r();
        }
    }

    private void method_1(Class424 class424) {
        int n = 32;
        int n6 = 32;
        int n10 = GL11.glGetInteger(36006);
        int n11 = GL11.glGetInteger(32873);
        boolean bl = GL11.glIsEnabled(3089);
        if (bl) {
            GL11.glDisable(3089);
        }
        ByteBuffer byteBuffer = ByteBuffer.allocateDirect(64);
        byteBuffer.order(ByteOrder.nativeOrder());
        IntBuffer intBuffer = byteBuffer.asIntBuffer();
        GL11.glGetInteger(2978, (IntBuffer)intBuffer);
        GL11.glPushMatrix();
        this.field_0 = new Class120(n, n6, true);
        this.field_0.a(n, n6);
        this.field_0.a(true);
        Class347.g();
        Class347.r();
        GL11.glEnable(2929);
        Class347.r();
        GL11.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GL11.glClear(16384);
        GL11.glClear(256);
        GL11.glMatrixMode(5889);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, 16.0, 16.0, 0.0, -1000.0, 3000.0);
        GL11.glMatrixMode(5888);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        GL11.glTranslatef(0.0f, 0.0f, -2000.0f);
        Class388.f();
        GL11.glEnable(32826);
        GL11.glPushMatrix();
        Class347.f();
        Class970.a(class424, 1.0, 0.0, 0.0, true);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5888);
        GL11.glPopMatrix();
        this.field_0.b();
        GL11.glMatrixMode(5889);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5888);
        Class388.h();
        GL11.glDisable(32826);
        this.field_0.b();
        this.field_0.c();
        GL11.glPopMatrix();
        GL11.glViewport((int)intBuffer.get(0), (int)intBuffer.get(1), (int)intBuffer.get(2), (int)intBuffer.get(3));
        GL30.glBindFramebuffer(36160, (int)n10);
        Class347.b(n11);
        if (bl) {
            GL11.glEnable(3089);
        }
    }

    static void method_2(Class244 class244, Class424 class424) {
        class244.method_1(class424);
    }
}

