/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1050;
import manthe.Class1066;
import manthe.Class1072;
import manthe.Class126;
import manthe.Class146;
import manthe.Class219;
import manthe.Class44;
import manthe.Class865;
import manthe.Class930;
import manthe.Class937;
import manthe.Class95;
import manthe.Class969;

public class Class1127
extends Class1066 {
    private final Class44 field_0;
    private static int field_1;

    public Class1127(Class44 class44, double d3) {
        super(true);
        this.field_0 = class44;
        this.c(130.0);
        this.b(75.0);
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class126(0.0, 0.0, 5000, 2, new Class969(0, 0, 0, 1)));
        class1066.b(c);
        class1066.j(false);
        class1066.c(this.q());
        class1066.b(20.0);
        Class1072 class1072 = new Class1072(class44.r(), Class865.field_1, 1.0);
        class1072.b(10.0);
        class1072.j(false);
        class1066.b(class1072);
        this.b(class1066);
        if (class44.k()) {
            class1072.c(class1066.q());
            this.a(new Class126(2.0, 2.0, 5000, 1, new Class969(2, 2, 2, 2)));
            Class1066 class10662 = new Class1066(false);
            class10662.a(new Class126(2.0, 0.0, 5000, 3, new Class969(0, 0, 0, 0)));
            class10662.b(c);
            class10662.c(this.q());
            class10662.b(20.0);
            Class1050 class1050 = new Class1050("upload", 0.5f, 6.0f, -1.0f, true);
            class1050.b("Update your profile");
            class1050.d(Color.BLACK);
            class1050.a(Color.WHITE);
            class1050.c(this.q() * 0.33);
            class1050.b(15.0);
            class1050.a(new Class930(this));
            class10662.b(class1050);
            Class1050 class10502 = new Class1050("copy", 0.33f, 8.5f, 2.0f, true);
            class10502.b("Copy profile UUID");
            class10502.d(Color.BLACK);
            class10502.a(Color.WHITE);
            class10502.c(this.q() * 0.33);
            class10502.b(15.0);
            class10502.a(new Class937(this, class44));
            class10662.b(class10502);
            Class1050 class10503 = new Class1050("delete", 0.5f, 6.0f, -1.0f, true);
            class10503.b("Make profile private");
            class10503.d(Color.BLACK);
            class10503.a(Color.WHITE);
            class10503.c(this.q() * 0.33);
            class10503.b(15.0);
            class10503.a(new Class219(this, class44));
            class10662.b(class10503);
            this.b(class10662);
        } else {
            class1072.c(class1066.q() * 0.82);
            this.a(new Class126(2.0, 2.0, 1, 2, new Class969(2, 2, 2, 2)));
            Class1066 class10663 = new Class1066(false);
            class10663.a(new Class126(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
            class10663.b(c);
            class10663.c(this.q());
            class10663.b(20.0);
            Class1050 class1050 = new Class1050("world", 0.28f, 1.6f, 3.5f, true);
            class1050.b("Make profile public");
            class1050.d(Color.BLACK);
            class1050.a(Color.WHITE);
            class1050.c(13.0);
            class1050.b(17.0);
            class1050.a(new Class146(this, class44, class1072));
            class1050.a(new Class95(this, class44, class1072));
            class10663.b(class1050);
            this.b(class10663);
        }
    }

    @Override
    public Color f() {
        return c;
    }

    public Class44 a() {
        return this.field_0;
    }

    public static void b(int n) {
        field_1 = n;
    }

    public static int y() {
        return field_1;
    }

    public static int x() {
        int n = Class1127.y();
        if (n == 0) {
            return 106;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1127.x() != 0) {
            Class1127.b(22);
        }
    }
}

