/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.FloatBuffer;
import manthe.Class120;
import manthe.Class336;
import manthe.Class347;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

class Class972 {
    Class120 field_0;

    Class972() {
    }

    void method_0(float f10, float f11, int n, int n6) {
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
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPushMatrix();
        float f12 = 0.0f;
        float f13 = 1.0f;
        float f14 = 1.0f;
        float f15 = 0.0f;
        GL11.glBegin(7);
        GL11.glTexCoord2f((float)f14, (float)f13);
        GL11.glVertex2f((float)(f10 + (float)n), (float)f11);
        GL11.glTexCoord2f((float)f12, (float)f13);
        GL11.glVertex2f((float)f10, (float)f11);
        GL11.glTexCoord2f((float)f12, (float)f15);
        GL11.glVertex2f((float)f10, (float)(f11 + (float)n6));
        GL11.glTexCoord2f((float)f14, (float)f15);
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

    void method_1(String string, int n) {
        int n6 = Class336.m().c(string);
        int n10 = Class336.m().b(string);
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer(16);
        GL11.glPushMatrix();
        GL11.glGetFloat(2983, (FloatBuffer)floatBuffer);
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, (double)n6, (double)n10, 0.0, 1000.0, 3000.0);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 0.0f, -2000.0f);
        int n11 = GL11.glGetInteger(32873);
        this.field_0 = new Class120(n6, n10, true);
        this.field_0.a(n6, n10);
        this.field_0.a(true);
        Class336.m().c(string, 0.0, 0.0, n);
        this.field_0.b();
        this.field_0.c();
        Class347.b(n11);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glLoadMatrix((FloatBuffer)floatBuffer);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        GL11.glPopMatrix();
    }
}

