/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.awt.Color;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class130;
import manthe.Class166;
import manthe.Class242;
import manthe.Class253;
import manthe.Class309;
import manthe.Class336;
import manthe.Class725;
import manthe.Class865;
import manthe.Class914;
import manthe.Class917;
import manthe.Class932;
import manthe.Class969;
import org.lwjgl.opengl.GL11;

public class Class1062
extends Class1067
implements Class914 {
    private final Class166 field_0;
    private String field_1;
    private boolean field_2 = true;

    public Class1062(Class253 class253, String string, Class166 class166) {
        super("", false);
        this.field_0 = class166;
        this.field_1 = string;
        this.a(new Class130(2.0, 10.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.b(12.0);
        this.c(class253.q());
        this.a(new Class932(this));
        Class1067 class1067 = new Class1067("x", true);
        class1067.b(12.0);
        class1067.c(12.0);
        class1067.a(new Class242(this, class166));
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
        String string = this.field_1;
        Class917.a(this.t(), this.k(), this.t() + this.q(), this.k() + this.b(), this.g() ? this.field_0.r().darker() : this.field_0.r());
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        if (string != null) {
            class309.a(string, this.t() + 15.0, this.k() + 4.0, -1, 0.5);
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
        this.field_2 = !this.field_2;
    }

    @Override
    public boolean G() {
        return this.field_2;
    }

    @Override
    public void g(boolean bl) {
        this.field_2 = bl;
    }

    public String V() {
        return this.field_1;
    }

    public JsonObject H() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("item-id", this.field_1);
        jsonObject.addProperty("enabled", Boolean.valueOf(this.field_2));
        return jsonObject;
    }

    public void a(JsonObject jsonObject) {
        if (jsonObject.get("item-id") != null) {
            this.field_1 = jsonObject.get("item-id").getAsString();
        }
        if (jsonObject.get("enabled") != null) {
            this.field_2 = jsonObject.get("enabled").getAsBoolean();
        }
    }

    public String toString() {
        return this.field_1;
    }
}

