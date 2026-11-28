/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.common.collect.ImmutableMap;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class557
extends Class489 {
    private final Class228 field_0 = this.a("getBlock", true, Class15.field_40, new Class[0]);
    private final Class228 field_1 = this.a("getProperties", true, ImmutableMap.class, new Class[0]);
    private static int[] field_2;

    public Class557() {
        super(Class15.field_171);
    }

    public Object b(Object object) {
        return this.field_0.e(object, new Object[0]);
    }

    public ImmutableMap a(Object object) {
        return (ImmutableMap)this.field_1.e(object, new Object[0]);
    }

    public static void b(int[] nArray) {
        field_2 = nArray;
    }

    public static int[] d() {
        return field_2;
    }

    static {
        if (Class557.d() != null) {
            Class557.b(new int[1]);
        }
    }
}

