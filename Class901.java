/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1225;

class Class901 {
    final static int[] field_0 = new int[Class1225.values().length];

    static {
        try {
            Class901.field_0[Class1225.DOWNLOADS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Class901.field_0[Class1225.LAST_UPDATED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

