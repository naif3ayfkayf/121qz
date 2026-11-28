/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class978;
import org.lwjgl.opengl.GL11;

public class Class273 {
    public static int field_0;
    public static int field_1;
    public static int field_2;
    public static int field_3;
    public static int field_4;
    public static int field_5;

    public Class273(Class978 class978, int n, int n6, int n10, int n11, int n12, int n13) {
        field_0 = n;
        field_1 = n6;
        field_2 = n10;
        field_3 = n11;
        field_4 = n12;
        field_5 = n13;
    }

    public void a() {
        GL11.glStencilFunc((int)field_0, (int)field_1, (int)field_2);
        GL11.glStencilOp((int)field_3, (int)field_4, (int)field_5);
    }
}

