/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Random;
import manthe.dy_0;

/*
 * Renamed from manthe.aA
 */
public class aa_0 {
    private final static Random a = new Random();

    public static int a(int n, int n6) {
        int n10 = n6 - n;
        return n10 <= 0 ? n : a.nextInt(n10) + n + 1;
    }

    public static int a(dy_0 dy_02) {
        return aa_0.a(dy_02.v()[0].intValue(), dy_02.v()[1].intValue());
    }
}

