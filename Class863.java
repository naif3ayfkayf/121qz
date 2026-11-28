/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import manthe.Class281;

public class Class863 {
    private final static String field_0 = System.getProperty("user.home") + File.separator + "vapeTextures" + File.separator;
    private static Class281[] field_1;

    public static byte[] a(String string) {
        File file = new File(field_0);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            return Files.readAllBytes(new File(field_0 + string + ".png").toPath());
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    static {
        Class863.b(null);
    }

    public static void b(Class281[] class281Array) {
        field_1 = class281Array;
    }

    public static Class281[] b() {
        return field_1;
    }
}

