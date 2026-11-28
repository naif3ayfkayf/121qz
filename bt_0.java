/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import manthe.Cr;
import manthe.e3;
import manthe.eh_0;
import manthe.fG;
import manthe.pe_0;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

/*
 * Renamed from manthe.bt
 */
class bt_0 {
    Cr a;

    bt_0() {
    }

    void a(float f10, float f11, int n, int n6, float f12) {
        GL11.glEnable(2903);
        boolean bl = GL11.glIsEnabled(3553);
        boolean bl2 = GL11.glIsEnabled(2896);
        boolean bl3 = GL11.glIsEnabled(3008);
        boolean bl4 = GL11.glIsEnabled(3042);
        if (!bl) {
            e3.p();
        }
        if (bl2) {
            e3.l();
        }
        if (bl2) {
            e3.l();
        }
        if (!bl3) {
            e3.k();
        }
        if (!bl4) {
            e3.r();
        }
        int n10 = GL11.glGetInteger(36006);
        int n11 = GL11.glGetInteger(32873);
        this.a.b();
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
        this.a.a();
        e3.b(n11);
        if (!bl) {
            e3.j();
        }
        if (bl2) {
            e3.n();
        }
        if (bl3) {
            e3.k();
        }
        if (bl4) {
            e3.r();
        }
    }

    private void a(fG fG2) {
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
        this.a = new Cr(n, n6, true);
        this.a.a(n, n6);
        this.a.a(true);
        e3.g();
        e3.r();
        GL11.glEnable(2929);
        e3.r();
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
        eh_0.f();
        GL11.glEnable(32826);
        GL11.glPushMatrix();
        e3.f();
        pe_0.a(fG2, 1.0, 0.0, 0.0, true);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5888);
        GL11.glPopMatrix();
        this.a.b();
        GL11.glMatrixMode(5889);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5888);
        eh_0.h();
        GL11.glDisable(32826);
        this.a.b();
        this.a.c();
        GL11.glPopMatrix();
        GL11.glViewport((int)intBuffer.get(0), (int)intBuffer.get(1), (int)intBuffer.get(2), (int)intBuffer.get(3));
        GL30.glBindFramebuffer(36160, (int)n10);
        e3.b(n11);
        if (bl) {
            GL11.glEnable(3089);
        }
    }

    static void a(bt_0 bt_02, fG fG2) {
        bt_02.a(fG2);
    }
}

