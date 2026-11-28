/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.io.FileInputStream;
import java.io.IOException;
import manthe.Class725;
import manthe.Class836;
import manthe.Class938;

public class Class891 {
    final static String field_0 = "C:\\Users\\Moham\\Desktop\\pngs\\Group 5709.png";

    public static Class836 a() {
        Class836 class836 = null;
        try {
            class836 = new Class836(new FileInputStream(field_0));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return class836;
    }

    public static void b() {
        try {
            Class836 class836 = Class891.a();
            if (class836 != null) {
                Class938.a("drawing");
                Class725.a(Color.BLACK, 10.0f, 10.0f, class836, 20.0f, 20.0f, true);
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }
}

