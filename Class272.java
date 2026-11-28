/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class134;

class Class272 {
    final static int[] field_0 = new int[Class134.values().length];

    static {
        try {
            Class272.field_0[Class134.MINIMUM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Class272.field_0[Class134.MAXIMUM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

