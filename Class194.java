/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Random;
import manthe.Class175;

public class Class194 {
    private final static Random field_0 = new Random();

    public static int a(int n, int n6) {
        int n10 = n6 - n;
        return n10 <= 0 ? n : field_0.nextInt(n10) + n + 1;
    }

    public static int a(Class175 class175) {
        return Class194.a(class175.v()[0].intValue(), class175.v()[1].intValue());
    }
}

