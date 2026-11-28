/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class Class807 {
    int field_0 = GL20.glCreateProgram();
    int field_1 = GL20.glCreateShader(35633);
    int field_2 = GL20.glCreateShader(35632);
    int field_3;
    private static String field_4;

    public Class807(String string, String string2) {
        GL20.glShaderSource((int)this.field_1, (CharSequence)string);
        GL20.glShaderSource((int)this.field_2, (CharSequence)string2);
        GL20.glCompileShader((int)this.field_1);
        GL20.glCompileShader((int)this.field_2);
        GL20.glAttachShader((int)this.field_0, (int)this.field_1);
        GL20.glAttachShader((int)this.field_0, (int)this.field_2);
        GL20.glLinkProgram((int)this.field_0);
    }

    public int a() {
        return this.field_0;
    }

    public void c() {
        this.field_3 = GL11.glGetInteger(35725);
        GL20.glUseProgram((int)this.a());
    }

    public void d() {
        GL20.glUseProgram((int)this.field_3);
    }

    public static void b(String string) {
        field_4 = string;
    }

    public static String b() {
        return field_4;
    }

    static {
        if (Class807.b() == null) {
            Class807.b("WBE7gb");
        }
    }
}

