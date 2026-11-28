/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.FloatBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class mA {
    private FloatBuffer c;
    private int d;
    private int f = 2;
    private int b = 7;
    private int e = -1;
    private float[] a;

    public void a(int n, int n6) {
        this.a(n, n6, 3);
    }

    public void a(int n, int n6, int n10) {
        this.d = n;
        this.b = n6;
        this.f = n10;
        this.a = new float[n * this.f];
        this.c = BufferUtils.createFloatBuffer((int)(n * this.f));
    }

    public void b() {
        GL11.glEnableClientState(32884);
        GL11.glVertexPointer((int)this.f, 0, (FloatBuffer)this.c);
        GL11.glDrawArrays((int)this.b, 0, (int)this.d);
        GL11.glDisableClientState(32884);
        this.e = 0;
    }

    public void c() {
        this.e = 0;
        this.a = new float[this.d * this.f];
        this.c.clear();
    }

    public void a() {
        this.c.put(this.a);
        this.c.flip();
        this.b();
    }

    public void a(float f10, float f11) {
        this.a[this.e++] = f10;
        this.a[this.e++] = f11;
    }

    public void a(double d3, double d4, double d5) {
        this.a[this.e++] = (float)d3;
        this.a[this.e++] = (float)d4;
        this.a[this.e++] = (float)d5;
    }
}

