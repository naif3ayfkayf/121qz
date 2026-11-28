/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public enum Class250 {
    LEFT_CLICK,
    RIGHT_CLICK,
    MIDDLE_CLICK,
    UNKNOWN;


    public static Class250 a(int n) {
        Class250[] class250Array = Class250.values();
        int n6 = class250Array.length;
        int n10 = 0;
        while (n10 < n6) {
            Class250 class250 = class250Array[n10];
            if (class250.ordinal() == n) {
                return class250;
            }
            ++n10;
        }
        return UNKNOWN;
    }
}

