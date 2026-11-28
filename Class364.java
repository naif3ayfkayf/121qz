/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class281;
import manthe.Class309;
import manthe.Class361;
import manthe.Class424;
import manthe.Class637;

public class Class364
extends Class281 {
    public Class364(Object object) {
        super(object);
    }

    public static Class364 f() {
        return new Class364(Class637.method_7(Class364.a.M().field_79));
    }

    public void a(Class309 class309, Class361 class361, Class424 class424, int n, int n6) {
        if (Class192.c() == 13) {
            Class637.method_8(Class364.a.M().field_79, this.b, class309.a(), class361.a(), class424.a(), n, n6);
        } else {
            Class637.method_9(Class364.a.M().field_79, this.b, class424.a(), n, n6);
        }
    }

    public void b(Class309 class309, Class361 class361, Class424 class424, int n, int n6) {
        if (Class192.c() == 13) {
            Class637.method_10(Class364.a.M().field_79, this.b, class309.a(), class361.a(), class424.a(), n, n6);
        } else {
            Class637.method_11(Class364.a.M().field_79, this.b, class309.a(), class424.a(), n, n6);
        }
    }

    public float g() {
        return Class637.method_12(Class364.a.M().field_79, this.b);
    }

    public void a(float f10) {
        Class637.method_13(Class364.a.M().field_79, this.b, f10);
    }
}

