/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.opengl.GL11;

public class Class74 {
    private final static List field_0 = new ArrayList();

    public static synchronized int c(int n) {
        int n6 = GL11.glGenLists((int)n);
        if (n6 != 0) {
            return n6;
        }
        int n10 = GL11.glGetError();
        String string = "No error code reported";
        if (n10 != 0) {
            // empty if block
        }
        throw new IllegalStateException("glGenLists returned an ID of 0 for a count of " + n + ", GL error (" + n10 + "): " + string);
    }

    public static synchronized void a(IntBuffer intBuffer) {
        GL11.glGenTextures((IntBuffer)intBuffer);
        int n = intBuffer.position();
        while (n < intBuffer.limit()) {
            field_0.add(intBuffer.get(n));
            ++n;
        }
        return;
    }

    public static synchronized void a(int n, int n6) {
        GL11.glDeleteLists((int)n, (int)n6);
    }

    public static synchronized void d(int n) {
        Class74.a(n, 1);
    }

    public static synchronized ByteBuffer e(int n) {
        return ByteBuffer.allocateDirect(n).order(ByteOrder.nativeOrder());
    }

    public static IntBuffer b(int n) {
        return Class74.e(n << 2).asIntBuffer();
    }

    public static FloatBuffer a(int n) {
        return Class74.e(n << 2).asFloatBuffer();
    }
}

