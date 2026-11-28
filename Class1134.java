/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1014;
import manthe.Class1040;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class11;
import manthe.Class130;
import manthe.Class132;
import manthe.Class1418;
import manthe.Class43;
import manthe.Class44;
import manthe.Class69;
import manthe.Class865;
import manthe.Class933;
import manthe.Class934;
import manthe.Class938;
import manthe.Class952;
import manthe.Class969;

public class Class1134
extends Class1014 {
    private final Class44 field_0;
    private final Class1067 field_1;
    private final Class1040 field_2;
    private final Class1066 field_3;
    private final Class1066 field_4;
    private boolean field_5;

    public Class1134(Class44 class44) {
        this.field_0 = class44;
        this.a(new Class130(0.0, 0.0, 2, 1, new Class969(0, 0, 0, 0)));
        this.field_3 = new Class1066(false);
        this.field_4 = new Class1066(true);
        this.field_3.a(new Class130(0.0, 0.0, 1, 2, new Class969(0, 0, 0, 0)));
        Class130 class130 = new Class130(2.0, 0.0, 1, 3, new Class969(1, 1, 0, 0));
        class130.h();
        class130.g();
        this.field_4.a(class130);
        this.b(this.field_3);
        this.b(this.field_4);
        this.field_4.a(false);
        this.field_4.b(e);
        this.field_1 = new Class1067(class44.r(), true);
        this.field_2 = new Class1040("Settings", 10.0f, 10.0f, 0.8f, false);
        this.field_3.b(this.field_1);
        this.field_3.b(this.field_2);
        Class1067 class1067 = new Class1067("Load states", true);
        class1067.b("Enables all modules that were saved, and disables all other modules\n\nYou can make these automatically enable upon loading Vape, or loading this profile, by enabling \"Auto-load module states\" under the client settings");
        class1067.z().e(0.75);
        class1067.c(52.0);
        class1067.b(10.0);
        this.field_4.b(class1067);
        Class1067 class10672 = new Class1067("Save states", true);
        class10672.b("Saves the enabled states of currently enabled modules\nClick \"Load states\", or right click the profile, to enable them again\n\nFor example;\nIf you have AimAssist and AutoClicker currently enabled, this will remember that you had those enabled and everything else disabled");
        class10672.z().e(0.75);
        class10672.c(52.0);
        class10672.b(10.0);
        this.field_4.b(class10672);
        Class1067 class10673 = new Class1067("X", true);
        class10673.b("Deletes profile");
        class10673.z().e(0.75);
        class10673.c(10.0);
        class10673.b(10.0);
        class10673.a(new Color(245, 0, 0));
        this.field_4.b(class10673);
        Class934 class934 = new Class934(this, class44, this.field_1, class44);
        this.field_1.a(new Class952(this, class934, class44));
        this.field_1.z().b(Class865.field_0);
        this.field_2.a(new Class69(this));
        class10673.a(new Class132(this, class44));
        class10672.a(new Class933(this, class44, class10672));
        class1067.a(new Class43(this, class44, class1067));
        this.j(false);
    }

    @Override
    public void c() {
        super.c();
        this.field_1.a(Class938.field_6.t().field_27.K());
        Class44 class44 = Class938.field_6.l().c();
        if (class44 == null) {
            return;
        }
        this.field_1.e(class44.equals(this.field_0));
        if (this.field_1.y()) {
            this.field_1.z().b(Class1418.a());
        } else {
            this.field_1.z().b(Color.WHITE);
        }
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        this.field_1.c(this.q() - this.field_2.q());
        this.field_4.c(d3);
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_1.b(this.b());
        this.field_4.b(12.0);
    }

    public Class44 x() {
        return this.field_0;
    }

    public Class1067 a() {
        return this.field_1;
    }

    private void method_0(Class1072 class1072, String string, String string2, long l) {
        new Class11(this, class1072, string, l, string2).start();
    }

    static Class1067 method_1(Class1134 class1134) {
        return class1134.field_1;
    }

    static void method_2(Class1134 class1134, Class1072 class1072, String string, String string2, long l) {
        class1134.method_0(class1072, string, string2, l);
    }

    static boolean method_3(Class1134 class1134, boolean bl) {
        class1134.field_5 = bl;
        return class1134.field_5;
    }

    static boolean method_4(Class1134 class1134) {
        return class1134.field_5;
    }

    static Class1066 method_5(Class1134 class1134) {
        return class1134.field_4;
    }
}

