/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class1229 {
    public static String a(String string, String string2, String string3) {
        return string.replaceFirst("(?s)" + string2 + "(?!.*?" + string2 + ")", string3);
    }
}

