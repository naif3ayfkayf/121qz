/*
 * Decompiled with CFR 0.152.
 */
package manthe;

/*
 * Renamed from manthe.c2
 */
public enum c2_0 {
    LEFT_CLICK,
    RIGHT_CLICK,
    MIDDLE_CLICK,
    UNKNOWN;


    public static c2_0 a(int n) {
        c2_0[] c2_0Array = c2_0.values();
        int n6 = c2_0Array.length;
        int n10 = 0;
        while (n10 < n6) {
            c2_0 c2_02 = c2_0Array[n10];
            if (c2_02.ordinal() == n) {
                return c2_02;
            }
            ++n10;
        }
        return UNKNOWN;
    }
}

