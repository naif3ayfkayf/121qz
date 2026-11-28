/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class90 {
    private final static char[] field_0 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    private static int[] field_1;
    private static boolean field_2;

    public static String a(byte[] byArray) {
        int n = byArray.length;
        byte[] byArray2 = new byte[byArray.length * 4];
        int n6 = 0;
        int n10 = -6;
        int n11 = 0;
        for (int i = 0; i < n; ++i) {
            n6 = (n6 << 8) + byArray[i];
            n10 += 8;
            while (n10 >= 0) {
                byArray2[n11++] = (byte)field_0[n6 >> n10 & 0x3F];
                n10 -= 6;
            }
        }
        if (n10 > -6) {
            byArray2[n11++] = (byte)field_0[n6 << 8 >> n10 + 8 & 0x3F];
        }
        while (true) {
            if (n11 % 4 == 0) {
                byArray2[n11] = 0;
                byte[] byArray3 = new byte[n11];
                System.arraycopy(byArray2, 0, byArray3, 0, n11);
                return new String(byArray3);
            }
            byArray2[n11++] = 61;
        }
    }

    public static byte[] a(String string) {
        char c2;
        int n;
        byte[] byArray = new byte[string.length() + 1];
        int n6 = 0;
        if (!field_2) {
            field_1 = new int[256];
            for (n = 0; n < 256; ++n) {
                Class90.field_1[n] = -1;
            }
            for (n = 0; n < 64; ++n) {
                Class90.field_1[Class90.field_0[n]] = n;
            }
            field_2 = true;
        }
        n = 0;
        int n10 = -8;
        for (int i = 0; i < string.length() && field_1[c2 = string.charAt(i)] != -1; ++i) {
            n = (n << 6) + field_1[c2];
            if ((n10 += 6) < 0) continue;
            byArray[n6++] = (byte)(n >> n10 & 0xFF);
            n10 -= 8;
        }
        byArray[n6] = 0;
        return byArray;
    }
}

