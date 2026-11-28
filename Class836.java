/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import manthe.Class265;
import manthe.Class347;
import manthe.Class849;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class Class836 {
    public final int field_0 = 10497;
    public int field_1 = 3553;
    public int field_2;
    public int field_3;
    public int field_4;
    public int field_5 = 9729;
    public int field_6 = 9728;
    public int field_7 = 10496;
    public int field_8 = 33071;

    public Class836(InputStream inputStream) throws IOException {
        this(inputStream, 9729);
    }

    public Class836(InputStream inputStream, int n) throws IOException {
        this(inputStream, n, 33071);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Class836(InputStream inputStream, int n, int n6) throws IOException {
        try {
            Class849 class849 = new Class849(inputStream);
            this.field_3 = class849.d();
            this.field_4 = class849.h();
            int n10 = 4;
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)(4 * this.field_3 * this.field_4));
            class849.a(byteBuffer, this.field_3 * 4, Class265.RGBA);
            byteBuffer.flip();
            GL11.glEnable((int)this.field_1);
            this.field_2 = GL11.glGenTextures();
            this.a();
            GL11.glPixelStorei(3317, 1);
            GL11.glTexParameteri((int)this.field_1, 10241, (int)n);
            GL11.glTexParameteri((int)this.field_1, 10240, (int)n);
            GL11.glTexParameteri((int)this.field_1, 10242, (int)n6);
            GL11.glTexParameteri((int)this.field_1, 10243, (int)n6);
            if (n == 9987) {
                GL11.glTexParameteri((int)this.field_1, 33084, 0);
                GL11.glTexParameteri((int)this.field_1, 33085, 1);
            }
            GL11.glTexImage2D((int)this.field_1, 0, 6408, (int)this.field_3, (int)this.field_4, 0, 6408, 5121, (ByteBuffer)byteBuffer);
            if (n == 9987) {
                GL30.glGenerateMipmap(3553);
            }
        }
        finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                }
                catch (IOException iOException) {}
            }
        }
    }

    public static void a(Class836 class836, float f10, float f11, float f12, float f13) {
        float f14 = (float)class836.field_3 / (float)class836.field_4;
        f12 *= f14;
        class836.a();
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 1.0f;
        float f18 = 1.0f;
        GL11.glShadeModel(7425);
        GL11.glBegin(7);
        GL11.glTexCoord2f((float)f17, (float)f16);
        GL11.glVertex2f((float)(f10 + f12), (float)f11);
        GL11.glTexCoord2f((float)f15, (float)f16);
        GL11.glVertex2f((float)f10, (float)f11);
        GL11.glTexCoord2f((float)f15, (float)f18);
        GL11.glVertex2f((float)f10, (float)(f11 + f13));
        GL11.glTexCoord2f((float)f17, (float)f18);
        GL11.glVertex2f((float)(f10 + f12), (float)(f11 + f13));
        GL11.glEnd();
        GL11.glShadeModel(7424);
    }

    public static void a(Class836 class836, float f10, float f11, float f12, float f13, Color color, Color color2) {
        float f14 = (float)class836.field_3 / (float)class836.field_4;
        f12 *= f14;
        class836.a();
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 1.0f;
        float f18 = 1.0f;
        GL11.glShadeModel(7425);
        GL11.glBegin(7);
        GL11.glColor4d((double)((double)color.getRed() / 255.0), (double)((double)color.getGreen() / 255.0), (double)((double)color.getBlue() / 255.0), (double)((double)color.getAlpha() / 255.0));
        GL11.glTexCoord2f((float)f17, (float)f16);
        GL11.glVertex2f((float)(f10 + f12), (float)f11);
        GL11.glTexCoord2f((float)f15, (float)f16);
        GL11.glVertex2f((float)f10, (float)f11);
        GL11.glColor4d((double)((double)color2.getRed() / 255.0), (double)((double)color2.getGreen() / 255.0), (double)((double)color2.getBlue() / 255.0), (double)((double)color2.getAlpha() / 255.0));
        GL11.glTexCoord2f((float)f15, (float)f18);
        GL11.glVertex2f((float)f10, (float)(f11 + f13));
        GL11.glTexCoord2f((float)f17, (float)f18);
        GL11.glVertex2f((float)(f10 + f12), (float)(f11 + f13));
        GL11.glEnd();
        GL11.glShadeModel(7424);
    }

    public void a() {
        Class347.b(this.field_2);
    }
}

