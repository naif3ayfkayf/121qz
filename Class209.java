/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class133;
import manthe.Class15;
import manthe.Class151;
import manthe.Class192;
import manthe.Class336;
import manthe.Class390;
import manthe.Class404;
import manthe.Class938;
import manthe.Class971;

public class Class209 {
    private Class151 field_0;
    private Class133 field_1;
    private Class133 field_2;
    private Class133 field_3;
    private Class133 field_4;
    private Class133 field_5;
    private Class133 field_6;
    private Class133 field_7;
    private static boolean field_8;

    public Class209(Class151 class151, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7) {
        this.field_0 = class151;
        this.field_1 = Class133.a((Object)class151, "Players" + class151.e(), "Players", bl);
        this.field_2 = Class133.a((Object)class151, "Mobs" + class151.e(), "Mobs", bl2);
        this.field_3 = Class133.a((Object)class151, "Peaceful" + class151.e(), "Peaceful", bl3);
        this.field_4 = Class133.a((Object)class151, "Neutral" + class151.e(), "Neutral", bl4);
        this.field_5 = Class133.a((Object)class151, "Ignore Naked" + class151.e(), "Ignore naked", bl5);
        this.field_6 = Class133.a((Object)class151, "Ignore invisible" + class151.e(), "Ignore invisible", bl6);
        this.field_7 = Class133.a((Object)class151, "Ignore behind walls" + class151.e(), "Ignore behind walls", bl7);
    }

    public Class133 a() {
        return this.field_7;
    }

    public Class133 d() {
        return this.field_6;
    }

    public Class133 g() {
        return this.field_5;
    }

    public Class133 i() {
        return this.field_2;
    }

    public Class133 h() {
        return this.field_4;
    }

    public Class133 b() {
        return this.field_3;
    }

    public Class133 e() {
        return this.field_1;
    }

    public boolean a(Class404 class404) {
        if (class404.e()) {
            return false;
        }
        if (class404.a(Class15.field_67)) {
            return false;
        }
        if (class404.equals(Class336.k())) {
            return false;
        }
        if (!class404.a(Class15.field_15)) {
            return false;
        }
        if (Class192.c() > 13 && class404.a(Class15.field_176)) {
            return false;
        }
        Class390 class390 = new Class390(class404.a());
        if (class390.aD() <= 0.0f) {
            return false;
        }
        if (this.field_6.u().booleanValue() && Class971.b(class390)) {
            return false;
        }
        if (this.field_7.u().booleanValue() && !Class336.k().c(class404)) {
            return false;
        }
        if (Class938.field_6.N().a(class390)) {
            return false;
        }
        String string = class404.a().getClass().getName();
        boolean bl = class404.a(Class15.field_32);
        boolean bl2 = class404.a(Class15.field_34) || class404.a(Class15.field_39) || class404.a(Class15.field_36) || class404.a(Class15.field_35);
        boolean bl3 = class404.a(Class15.field_38) || string.contains(".passive.");
        boolean bl4 = class404.a(Class15.field_82);
        if (bl) {
            if (!this.field_1.u().booleanValue()) {
                return false;
            }
            if (Class938.field_6.b().a(class404.S())) {
                return true;
            }
        }
        if (bl2 && !this.field_2.u().booleanValue()) {
            return false;
        }
        if (bl3 && !this.field_3.u().booleanValue()) {
            return false;
        }
        if (bl4 && !this.field_4.u().booleanValue()) {
            return false;
        }
        if (this.field_5.u().booleanValue() && Class971.a(class390)) {
            return false;
        }
        if (Class938.field_6.t().a(class390)) {
            return false;
        }
        return !Class938.field_6.t().b(class390);
    }

    public void a(String string) {
        Class133[] class133Array = new Class133[]{this.field_1, this.field_2, this.field_3, this.field_4, this.field_5, this.field_6, this.field_7};
        for (int i = 0; i < string.toCharArray().length; ++i) {
            if (class133Array.length <= i) {
                Class938.a("something went horribly wrong when deserializing target value");
                break;
            }
            class133Array[i].a((Boolean)(string.charAt(i) == '1' ? 1 : 0));
        }
    }

    public String toString() {
        boolean[] blArray = new boolean[]{this.field_1.u(), this.field_2.u(), this.field_3.u(), this.field_4.u(), this.field_5.u(), this.field_6.u(), this.field_7.u()};
        StringBuilder stringBuilder = new StringBuilder();
        boolean[] blArray2 = blArray;
        int n = blArray2.length;
        int n6 = 0;
        while (n6 < n) {
            boolean bl = blArray2[n6];
            stringBuilder.append(bl ? "1" : "0");
            ++n6;
        }
        return stringBuilder.toString();
    }

    public static void b(boolean bl) {
        field_8 = bl;
    }

    public static boolean f() {
        return field_8;
    }

    public static boolean c() {
        boolean bl = Class209.f();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class209.f()) {
            Class209.b(true);
        }
    }
}

