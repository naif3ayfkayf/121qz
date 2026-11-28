/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.UUID;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class519
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    private final Class228 field_2 = this.a("<init>", false, Void.TYPE, new Class[]{UUID.class, String.class});
    private static int[] field_3;

    public Class519() {
        super(Class15.field_88);
        this.field_0 = this.a("getId", false, UUID.class, new Class[0]);
        this.field_1 = this.a("getName", false, String.class, new Class[0]);
    }

    private Object method_0(UUID uUID, String string) {
        return this.field_2.a(new Object[]{uUID, string});
    }

    private UUID method_1(Object object) {
        return (UUID)this.field_0.e(object, new Object[0]);
    }

    private String method_2(Object object) {
        return (String)this.field_1.e(object, new Object[0]);
    }

    static Object method_3(Class519 class519, UUID uUID, String string) {
        return class519.method_0(uUID, string);
    }

    static UUID method_4(Class519 class519, Object object) {
        return class519.method_1(object);
    }

    static String method_5(Class519 class519, Object object) {
        return class519.method_2(object);
    }

    public static void b(int[] nArray) {
        field_3 = nArray;
    }

    public static int[] d() {
        return field_3;
    }

    static {
        if (Class519.d() == null) {
            Class519.b(new int[2]);
        }
    }
}

