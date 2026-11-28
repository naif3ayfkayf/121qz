/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class836;
import manthe.Class917;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class Class725 {
    public static int field_0 = 0;
    public static HashMap<String, Class836> field_1;
    private static int field_2;

    public static void a(Color color, float f10, float f11, String string, float f12) {
        Class725.a(color, f10, f11, string, f12, true);
    }

    public static void a(Color color, float f10, float f11, String string, float f12, boolean bl) {
        Class836 class836 = Class725.method_1(string);
        double d3 = 1.0 / (double)f12;
        f10 = (float)((double)f10 * d3);
        f11 = (float)((double)f11 * d3);
        Class725.a(color, null, f10, f11, class836, 32.0f, 32.0f, bl, f12);
    }

    public static void a(Color color, Color color2, float f10, float f11, String string, float f12, float f13, boolean bl) {
        Class836 class836 = Class725.method_1(string);
        Class725.a(color, color2, f10, f11, class836, f12, f13, bl, -1.0f);
    }

    public static void a(Color color, float f10, float f11, String string, float f12, float f13, boolean bl) {
        Class836 class836 = Class725.method_1(string);
        Class725.a(color, null, f10, f11, class836, f12, f13, bl, -1.0f);
    }

    public static void a(Color color, float f10, float f11, Class836 class836, float f12, float f13, boolean bl) {
        Class725.a(color, null, f10, f11, class836, f12, f13, bl, -1.0f);
    }

    public static void a(Color color, Color color2, float f10, float f11, Class836 class836, float f12, float f13, boolean bl, float f14) {
        GL11.glPushMatrix();
        boolean bl2 = GL11.glIsEnabled(3042);
        boolean bl3 = GL11.glIsEnabled(3553);
        if (!bl2) {
            GL11.glEnable(3042);
        }
        if (!bl3) {
            GL11.glEnable(3553);
        }
        if (Math.signum(f14) >= 0.0f) {
            GL11.glScaled((double)f14, (double)f14, (double)f14);
        }
        if (bl) {
            Class917.a(new Color(0, 0, 0, 150));
            Class836.a(class836, f10 + 0.5f, f11 + 0.5f, f12, f13);
        }
        Class917.a(color);
        if (color2 == null) {
            Class836.a(class836, f10, f11, f12, f13);
        } else {
            Class836.a(class836, f10, f11, f12, f13, color, color2);
        }
        Class917.a(Color.white);
        if (Math.signum(f14) >= 0.0f) {
            GL11.glScaled(1.0, 1.0, 1.0);
        }
        if (!bl2) {
            GL11.glDisable(3042);
        }
        if (!bl3) {
            GL11.glDisable(3553);
        }
        GL11.glPopMatrix();
    }

    public static void b() {
        Class725.method_0("vapelogo", true);
        Class725.method_0("v4", true);
    }

    private static Class836 method_0(String string, boolean bl) {
        field_0 = Class1.gk();
        String string2 = string = string.toLowerCase();
        string = Class725.a(string, field_0);
        Class836 class836 = null;
        if (Keyboard.isKeyDown(15)) {
            field_1.clear();
        }
        if (field_1.containsKey(string)) {
            class836 = field_1.get(string);
        } else {
            try {
                byte[] byArray = Class1.gt(string);
                if (byArray == null) {
                    return Class725.method_1("world");
                }
                field_1.put(string, new Class836(new ByteArrayInputStream(byArray), bl ? 9987 : 9729));
                class836 = field_1.get(string);
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
        return class836;
    }

    private static Class836 method_1(String string) {
        return Class725.method_0(string, false);
    }

    public static boolean b(String string) {
        if (field_0 == 0) {
            field_0 = Class1.gk();
        }
        string = string.toLowerCase();
        byte[] byArray = Class1.gt(string = Class725.a(string, field_0));
        return byArray != null || field_1.containsKey(string);
    }

    public static String a(String string, int n) {
        String string2 = "";
        int n6 = 0;
        while (n6 < string.length()) {
            char c2 = string.charAt(n6);
            string2 = string2 + String.valueOf((char)(c2 ^ n));
            ++n6;
        }
        return string2;
    }

    static {
        Class725.b(0);
        field_1 = new HashMap();
    }

    public static void b(int n) {
        field_2 = n;
    }

    public static int c() {
        return field_2;
    }

    public static int a() {
        int n = Class725.c();
        if (n == 0) {
            return 85;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_2(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

