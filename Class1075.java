/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class12;
import manthe.Class130;
import manthe.Class135;
import manthe.Class140;
import manthe.Class200;
import manthe.Class253;
import manthe.Class309;
import manthe.Class336;
import manthe.Class424;
import manthe.Class455;
import manthe.Class725;
import manthe.Class842;
import manthe.Class865;
import manthe.Class914;
import manthe.Class917;
import manthe.Class969;
import org.lwjgl.opengl.GL11;

public class Class1075
extends Class1067
implements Class914 {
    private final Class842 field_0;
    private final Class135 field_1;

    public Class1075(Class253 class253, Class842 class842, Class135 class135) {
        super("", false);
        this.field_1 = class135;
        this.field_0 = class842;
        this.a(new Class130(2.0, 10.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.b(12.0);
        this.c(class253.q());
        this.a(new Class140(this));
        Class1067 class1067 = new Class1067("x", true);
        class1067.b(12.0);
        class1067.c(12.0);
        class1067.a(new Class12(this, class135, class842));
        class253.b(this);
        class253.b(class1067);
        Class1072 class1072 = new Class1072("", Class865.field_0, 1.0);
        class1072.b(2.0);
        class253.b(class1072);
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        Class309 class309 = Class336.m();
        Class455 class455 = null;
        String string = null;
        try {
            class455 = Class455.a(Integer.parseInt(this.field_0.d()));
        }
        catch (Exception exception) {
            class455 = Class200.a(this.field_0.d());
        }
        if (class455 != null && class455.d()) {
            string = class455.a(Class424.a(class455));
            if (this.field_0.b() != -1) {
                string = this.field_0.d() + ":" + this.field_0.b();
            }
        }
        Class917.a(this.t(), this.k(), this.t() + this.q(), this.k() + this.b(), this.g() ? this.field_1.r().darker() : this.field_1.r());
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        if (string != null) {
            class309.a(string, this.t() + 15.0, this.k() + 4.0, -1, 0.5);
        } else {
            class309.a(this.field_0.d(), this.t() + 15.0, this.k() + 4.0, -1, 0.5);
        }
        if (this.field_0.f() != -1) {
            class309.d(this.field_0.f() + "", this.t() + this.q() - (double)class309.c(this.field_0.f() + "") - 2.0, this.k() + 2.0, -1);
        }
        Class917.a(this.t(), this.k(), this.t() + 12.0, this.k() + 12.0, 0x50000000);
        Class917.a(this.t() + 2.0, this.k() + 2.0, this.t() + 10.0, this.k() + 10.0, -16777216);
        if (this.G()) {
            Class917.a(this.t() + 2.0, this.k() + 2.0, this.t() + 10.0, this.k() + 10.0, Color.WHITE);
            Class725.a(Color.BLACK, (float)this.t() + 2.0f, (float)this.k() + 2.0f, "check", 8.0f, 8.0f, false);
        }
    }

    @Override
    public void F() {
        this.field_0.a(!this.field_0.c());
    }

    @Override
    public boolean G() {
        return this.field_0.c();
    }

    @Override
    public void g(boolean bl) {
        this.field_0.a(bl);
    }

    public Class842 H() {
        return this.field_0;
    }
}

