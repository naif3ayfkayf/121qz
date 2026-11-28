/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import java.util.Map;
import manthe.Class192;
import manthe.Class281;
import manthe.Class401;
import manthe.Class424;
import manthe.Class486;
import manthe.Class605;

public class Class455
extends Class281 {
    public Class455(Object object) {
        super(object);
    }

    public static Class455 a(String string) {
        Object object = Class605.method_10(Class455.a.M().field_89, string);
        return object == null ? null : new Class455(object);
    }

    public static int a(Class455 class455) {
        return Class605.method_11(Class455.a.M().field_89, class455.a());
    }

    public static Class455 a(int n) {
        return new Class455(Class605.method_12(Class455.a.M().field_89, n));
    }

    public static Class486 j() {
        return new Class486(Class605.method_13(Class455.a.M().field_89));
    }

    public String g() {
        return Class605.method_14(Class455.a.M().field_89, this.a());
    }

    public String b(Class424 class424) {
        return Class605.method_15(Class455.a.M().field_89, this.a(), class424.a());
    }

    public String a(Class424 class424) {
        return Class605.method_16(Class455.a.M().field_89, this.a(), class424.a());
    }

    public int h() {
        return Class455.a(this);
    }

    public void a(Class455 class455, List list) {
        Class605.method_17(Class455.a.M().field_89, this.b, class455.a(), Class401.f().a(), list);
    }

    public static Map i() {
        if (Class192.c() >= 15) {
            return Class605.method_18(Class455.a.M().field_89);
        }
        return null;
    }

    public int f() {
        return Class605.method_19(Class455.a.M().field_89, this.b);
    }
}

