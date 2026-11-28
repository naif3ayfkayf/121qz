/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class216;
import manthe.Class281;
import manthe.Class958;

public class Class21 {
    private final Class216 field_0 = new Class216();
    private Class958 field_1 = Class958.field_0;
    private static Class281[] field_2;

    public void a(Class958 class958) {
        if (this.field_1 == class958) {
            return;
        }
        this.field_1 = class958;
        if (this.field_1 == Class958.field_1) {
            this.field_0.d();
        } else {
            this.field_0.c();
        }
    }

    public Class958 d() {
        if (this.field_1 == null) {
            this.field_1 = Class958.field_0;
        }
        return this.field_1;
    }

    public void c() {
        this.field_0.c();
        this.field_1 = Class958.field_0;
    }

    public static void b(Class281[] class281Array) {
        field_2 = class281Array;
    }

    public static Class281[] b() {
        return field_2;
    }

    static {
        if (Class21.b() == null) {
            Class21.b(new Class281[5]);
        }
    }
}

