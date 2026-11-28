/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.FloatBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class Class840 {
    private FloatBuffer field_0;
    private int field_1;
    private int field_2 = 2;
    private int field_3 = 7;
    private int field_4 = -1;
    private float[] field_5;

    public void a(int n, int n6) {
        this.a(n, n6, 3);
    }

    public void a(int n, int n6, int n10) {
        this.field_1 = n;
        this.field_3 = n6;
        this.field_2 = n10;
        this.field_5 = new float[n * this.field_2];
        this.field_0 = BufferUtils.createFloatBuffer((int)(n * this.field_2));
    }

    public void b() {
        GL11.glEnableClientState(32884);
        GL11.glVertexPointer((int)this.field_2, 0, (FloatBuffer)this.field_0);
        GL11.glDrawArrays((int)this.field_3, 0, (int)this.field_1);
        GL11.glDisableClientState(32884);
        this.field_4 = 0;
    }

    public void c() {
        this.field_4 = 0;
        this.field_5 = new float[this.field_1 * this.field_2];
        this.field_0.clear();
    }

    public void a() {
        this.field_0.put(this.field_5);
        this.field_0.flip();
        this.b();
    }

    public void a(float f10, float f11) {
        this.field_5[this.field_4++] = f10;
        this.field_5[this.field_4++] = f11;
    }

    public void a(double d3, double d4, double d5) {
        this.field_5[this.field_4++] = (float)d3;
        this.field_5[this.field_4++] = (float)d4;
        this.field_5[this.field_4++] = (float)d5;
    }
}

