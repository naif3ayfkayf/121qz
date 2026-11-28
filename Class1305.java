/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Locale;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1182;
import manthe.Class1217;
import manthe.Class1229;
import manthe.Class1279;
import manthe.Class1293;
import manthe.Class1306;
import manthe.Class1307;
import manthe.Class1323;
import manthe.Class1333;
import manthe.Class1405;
import manthe.Class179;
import manthe.Class250;
import manthe.Class255;
import manthe.Class44;
import manthe.Class732;
import manthe.Class859;
import manthe.Class938;
import manthe.Class970;
import manthe.Class974;

public class Class1305
extends Class1293 {
    private Class1333 field_0;
    private Class44 field_1;
    private boolean field_2;
    private Class1306 field_3 = new Class1306("settingdots");
    private Class1307 field_4;
    private Class1307 field_5;
    private Class1323 field_6;
    private Class1279 field_7;
    private Color field_8;
    private String field_9;
    private boolean field_10;
    private final long field_11 = 2000L;
    private long field_12;
    private static boolean field_13;

    public Class1305(Class1333 class1333, Class44 class44) {
        this.field_4 = new Class1307("newload", 0.8, Class1305.b.field_0);
        this.field_5 = new Class1307("newsave", 0.8, Class1305.b.field_0);
        this.field_6 = new Class1323("Delete", 0.7, Class1305.b.field_2);
        this.field_8 = new Color(0, 0, 0, 100);
        this.field_9 = null;
        this.field_10 = false;
        this.field_11 = 2000L;
        this.field_12 = 0L;
        this.field_0 = class1333;
        this.field_1 = class44;
        this.field_7 = new Class1279(class44);
        Class1305 class1305 = this;
        this.field_3.c(new Class179(this, class1333, class1305));
        this.field_4.c(new Class732(this, class44));
        this.field_5.c(new Class974(this, class44));
        this.field_6.c(new Class1182(this, class44, class1333));
        this.field_4.a(Class1305.b.field_15);
        this.field_5.a(Class1305.b.field_15);
        this.field_6.a(Class1305.b.field_15);
        this.field_4.a(false);
        this.field_5.a(false);
        this.field_6.a(false);
        this.a(this.field_3, this.field_7, this.field_4, this.field_5, this.field_6);
    }

    @Override
    public void a(Class1217 class1217) {
        if (this.field_0.ak() != null && this.field_0.ak().equals(this) && !this.q().b(class1217.a(), class1217.b())) {
            this.field_3.J();
            return;
        }
        if (this.field_2 && !((double)class1217.b() - this.c() - 20.0 < 0.0)) {
            super.a(class1217);
            return;
        }
        if (class1217.c().equals((Object)Class250.LEFT_CLICK)) {
            Class938.field_6.l().d(this.field_1);
        } else if (class1217.c().equals((Object)Class250.RIGHT_CLICK)) {
            this.field_4.J();
        }
    }

    @Override
    public void a() {
        Color color;
        Class859 class859 = this.e(0.9);
        double d3 = class859.a(this.field_1.r());
        double d4 = this.c() + 9.0 - 65.0;
        double d5 = this.d() + 10.0;
        double d6 = this.c() + 20.0 + 130.0;
        double d7 = this.d() + 10.0;
        double d8 = (this.e() - 25.0) / 4.0;
        if (this.field_2) {
            this.field_4.a(d6);
            this.field_4.c(d7);
            this.field_4.b(d8);
            this.field_4.d(18.0);
            this.field_5.a(d6);
            this.field_5.c(d7 += d8 + 2.5);
            this.field_5.b(d8);
            this.field_5.d(18.0);
            this.field_6.a(d6);
            this.field_6.c(d7 += d8 + 2.5);
            this.field_6.b(d8 * 2.0);
            this.field_6.d(18.0);
            if (this.field_5.x()) {
                this.field_5.a(this.method_0());
            }
            if (this.field_4.x()) {
                this.field_4.a(this.method_1());
            }
        }
        boolean bl = this.x() && this.field_0.ak() == null || this.field_0.ak() != null && this.field_0.ak().equals(this);
        boolean bl2 = Class938.field_6.l().a().equals(this.field_1);
        Color color2 = color = bl2 ? b.c() : Class1305.b.field_20;
        if (bl) {
            Class970.a(this.d() + 5.0 - 0.5, this.c() + 0.5, this.e() - 10.0 + 1.0, this.f() - 1.0, Class1305.b.field_16);
        }
        Class970.a(this.d() + 5.0, this.c() + 1.0, this.e() - 10.0, this.f() - 2.0, bl2 ? b.e() : Class1305.b.field_15);
        if (this.field_2) {
            // empty if block
        }
        if (this.field_9 != null) {
            class859 = this.e(0.75);
            class859.a(this.field_9, d5, d4, bl && bl2 ? color : Class1305.b.field_18);
        } else {
            class859.a(this.field_1.r(), d5, d4, bl && !bl2 ? Class1305.b.field_19 : color);
        }
        double d10 = this.d() + this.e() - 15.0;
        this.field_3.d(bl2 ? color : null);
        this.field_3.c(d10);
        this.field_3.a(this.c());
        this.field_3.d(18.0);
        if (this.N().f() || this.x() || this.field_7.O().c()) {
            this.field_7.c(d10 -= 5.0 + this.field_7.e());
            this.field_7.a(this.c() + 4.0);
            this.field_7.a(true);
        } else {
            this.field_7.a(false);
        }
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_7.N() && (this.field_9 == null || !this.field_9.toLowerCase(Locale.ROOT).startsWith("press"))) {
            this.b("press a key to bind");
        }
        if (this.field_10 && System.currentTimeMillis() > this.field_12 + 2000L) {
            this.field_9 = null;
            this.field_10 = false;
        } else if (this.field_9 != null && this.field_9.toLowerCase(Locale.ROOT).startsWith("press") && !this.field_7.N()) {
            this.Q();
            if (this.field_1.a().length() > 0) {
                this.b("bound to " + this.field_1.a());
            } else {
                this.b("bind removed");
            }
        }
    }

    public void b(String string) {
        if (string == null) {
            this.Q();
            return;
        }
        this.field_9 = string.toUpperCase();
    }

    public void Q() {
        this.field_10 = true;
        this.field_12 = System.currentTimeMillis();
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return this.field_2 ? 50.0 : 18.0;
    }

    public Class44 N() {
        return this.field_1;
    }

    private String method_0() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Click to save the enabled states of modules\n\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        String string = "";
        for (Class1405 class1405 : Class938.field_6.H().f()) {
            if (class1405.N() && class1405.y() != 0) {
                string = string + class1405.H() + ", ";
            }
            if (!(this.s().b(string) > 150.0)) continue;
            stringBuilder2.append(Class255.field_3 + "f" + string + "\n");
            string = "";
        }
        if (!string.equals("")) {
            stringBuilder2.append(Class255.field_3 + "f" + string);
        }
        if (stringBuilder2.length() > 0) {
            stringBuilder.append("This will remember that you had these modules enabled:\n");
            stringBuilder.append(Class1229.a(stringBuilder2.toString(), ", ", ""));
        } else {
            stringBuilder.append(Class255.field_3 + "fYou currently have nothing enabled, so nothing with be saved");
        }
        return stringBuilder.toString();
    }

    private String method_1() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Click to re-enable the saved states of modules\n");
        stringBuilder.append("Alternatively, right click the profile to do this\n\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        String string = "";
        for (Class1405 class1405 : this.N().A()) {
            string = string + class1405.H() + ", ";
            if (!(this.s().b(string) > 150.0)) continue;
            stringBuilder2.append(Class255.field_3 + "f" + string + "\n");
            string = "";
        }
        if (!string.equals("")) {
            stringBuilder2.append(Class255.field_3 + "f" + string);
        }
        if (stringBuilder2.length() > 0) {
            stringBuilder.append("This will re-enable these modules:\n");
            stringBuilder.append(Class1229.a(stringBuilder2.toString(), ", ", ""));
        } else {
            stringBuilder.append(Class255.field_3 + "fThis profile has no modules saved");
        }
        return stringBuilder.toString();
    }

    static boolean method_2(Class1305 class1305, boolean bl) {
        class1305.field_2 = bl;
        return class1305.field_2;
    }

    static boolean method_3(Class1305 class1305) {
        return class1305.field_2;
    }

    static Class1307 method_4(Class1305 class1305) {
        return class1305.field_4;
    }

    static Class1307 method_5(Class1305 class1305) {
        return class1305.field_5;
    }

    static Class1323 method_6(Class1305 class1305) {
        return class1305.field_6;
    }

    public static void f(boolean bl) {
        field_13 = bl;
    }

    public static boolean S() {
        return field_13;
    }

    public static boolean P() {
        boolean bl = Class1305.S();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_7(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class1305.S()) {
            Class1305.f(true);
        }
    }
}

