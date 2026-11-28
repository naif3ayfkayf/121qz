/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Iterator;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1037;
import manthe.Class1050;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1122;
import manthe.Class1126;
import manthe.Class115;
import manthe.Class126;
import manthe.Class130;
import manthe.Class133;
import manthe.Class141;
import manthe.Class16;
import manthe.Class282;
import manthe.Class336;
import manthe.Class54;
import manthe.Class67;
import manthe.Class841;
import manthe.Class865;
import manthe.Class890;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;

public class Class1079
extends Class1025 {
    private final Class1066 field_0 = new Class1066(false);
    private final int field_1 = 200;
    private Class1030 field_2;
    public Class133 field_3 = Class133.a((Object)this, "Login Offline Mode", false, "Logs into an account in offline mode.");
    Class1067 field_4;
    private static int field_5;

    public Class1079() {
        super("Alts", false);
        this.aj().e(1.0);
        this.aj().c(new Color(100, 100, 100, 40));
        this.aj().a(new Class126(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        Class1066 class1066 = new Class1066(false);
        class1066.c(this.q());
        class1066.b(20.0);
        class1066.a(new Class126(2.0, 0.0, 5000, 5, new Class969(2, 2, 0, 0)));
        Class1072 class1072 = new Class1072("Alts", Class865.field_0, 1.25);
        class1072.c(48.0);
        class1072.b(20.0);
        class1072.j(false);
        class1066.b(class1072);
        Class1050 class1050 = new Class1050("import", 0.35f, 2.0f, 2.0f, true);
        class1050.b("Import alts from a file, in a username:password format");
        class1050.c(15.0);
        class1050.b(15.0);
        class1050.a(new Class67(this));
        class1066.b(class1050);
        Class1050 class10502 = new Class1050("export", 0.35f, 2.0f, 2.0f, true);
        class10502.b("Export alts to a file, in a username:password format");
        class10502.c(15.0);
        class10502.b(15.0);
        class10502.a(new Class841(this));
        class1066.b(class10502);
        Class1050 class10503 = new Class1050("altening-3", 0.35f, 2.0f, 2.0f, true);
        class10503.b("Generate alts with your Altening subscription");
        class10503.c(15.0);
        class10503.b(15.0);
        class10503.a(new Class54(this));
        class1066.b(class10503);
        Class1122 class1122 = new Class1122();
        class1122.c(100.0);
        class1122.b(15.0);
        class1122.a("Filter");
        class1122.e(1.0);
        class1122.c(new Color(100, 100, 100, 40));
        class1122.a(new Class141(this, class1122));
        class1066.b(class1122);
        this.aj().b(class1066);
        this.method_2();
    }

    public void a(String string) {
        try {
            String string2;
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(string)));
            while ((string2 = bufferedReader.readLine()) != null) {
                if (!string2.contains(":")) continue;
                String[] stringArray = string2.split(":");
                String string3 = stringArray[0];
                String string4 = stringArray[1];
                this.a(new Class115(string3, string4));
            }
            bufferedReader.close();
            Class938.field_6.D().field_3.b(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void method_0(String string) {
        try {
            PrintWriter printWriter = new PrintWriter(new File(string));
            for (Class945 class945 : this.field_2.A().v()) {
                if (!(class945 instanceof Class1037)) continue;
                Class1037 class1037 = (Class1037)class945;
                printWriter.print(class1037.a().c() + ":" + class1037.a().b() + "\n");
            }
            printWriter.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void method_1(Class1122 class1122) {
        String string = class1122.z().E().toLowerCase();
        Iterator<Class945> iterator = this.field_2.A().v().iterator();
        while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            if (!(class945 instanceof Class1037)) continue;
            Class1037 class1037 = (Class1037)class945;
            class1037.a(string.equals("") || class1037.a().c().toLowerCase().contains(string));
        }
        return;
    }

    private void method_2() {
        this.field_0.a(new Class130(2.0, 2.0, 5000, 1, new Class969(2, 2, 2, 2)));
        this.field_2 = new Class1030(false);
        this.field_2.c(200.0);
        this.field_2.b(150.0);
        Class130 class130 = new Class130(0.0, 2.0, 5000, 1, new Class969(0, 0, 0, 0));
        class130.g();
        this.field_2.A().a(class130);
        this.field_0.b(this.field_2);
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(2.0, 2.0, 2, 2, new Class969(0, 0, 0, 0)));
        Class1067 class1067 = new Class1067("+", true);
        Class1126 class1126 = new Class1126(this, class1067);
        class1126.c(184.0);
        class1126.b(15.0);
        class1126.a("username:password");
        class1126.e(1.0);
        class1126.c(new Color(100, 100, 100, 40));
        class1066.b(class1126);
        class1067.b(c);
        class1067.b(15.0);
        class1067.c(15.0);
        class1067.e(1.0);
        class1067.c(new Color(100, 100, 100, 40));
        class1066.b(class1067);
        this.field_0.b(class1066);
        Class1066 class10662 = new Class1066(false);
        class10662.a(new Class130(2.0, 2.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.field_4 = new Class1067("Undo Altening Auth", true);
        this.field_4.b("Disables TheAltening auth servers.\nNOTE: Will break your Altening session.");
        this.field_4.b(18.0);
        this.field_4.c(201.0);
        this.field_4.a(false);
        this.field_4.a(new Class890(this));
        class10662.b(this.field_4);
        this.field_0.b(class10662);
        this.field_0.b((Class945)this.field_3.c());
        class1067.a(new Class16(this, class1126));
        this.aj().b(this.field_0);
    }

    public void a(Class115 class115) {
        Class1037 class1037 = new Class1037(this.field_2, class115, 200);
        this.field_2.d(class1037);
    }

    @Override
    public void c() {
        this.d(false);
        this.f(false);
        this.Z().a(false);
        Class282 class282 = Class336.p();
        this.a((double)(class282.g() / 2) - this.q() / 2.0);
        this.d(class282.h() / 2 - 100);
        super.c();
    }

    @Override
    public void c(boolean bl) {
        Class336.x().i();
        super.c(false);
    }

    public Class1067 ao() {
        return this.field_4;
    }

    static void method_3(Class1079 class1079, String string) {
        class1079.method_0(string);
    }

    static void method_4(Class1079 class1079, Class1122 class1122) {
        class1079.method_1(class1122);
    }

    public static void b(int n) {
        field_5 = n;
    }

    public static int al() {
        return field_5;
    }

    public static int an() {
        int n = Class1079.al();
        if (n == 0) {
            return 51;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_5(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1079.al() == 0) {
            Class1079.b(8);
        }
    }
}

