/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import manthe.Class336;
import manthe.Class424;
import manthe.Class455;
import manthe.Class914;
import manthe.Class938;

public class Class842
implements Class914 {
    public static Class842 field_0 = new Class842("air", 0);
    private String field_1;
    private int field_2;
    private boolean field_3 = true;
    private int field_4 = -1;

    public Class842(String string, int n) {
        this.field_1 = string;
        this.field_2 = n;
        this.method_0();
    }

    public Class842(String string) {
        this(string, 1);
    }

    public Class842(int n) {
        this(String.valueOf(n));
    }

    private void method_0() {
        if (this.field_1.contains(":")) {
            String[] stringArray = this.field_1.split(":");
            this.field_1 = stringArray[0];
            try {
                this.field_4 = Integer.parseInt(stringArray[1]);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public String d() {
        return this.field_1;
    }

    public void a(String string) {
        this.field_1 = string;
    }

    public int f() {
        return this.field_2;
    }

    public void b(int n) {
        this.field_2 = n;
    }

    public boolean c() {
        return this.field_3;
    }

    public void a(boolean bl) {
        this.field_3 = bl;
    }

    public Class455 e() {
        return Class455.a(this.d());
    }

    public boolean a(Class424 class424) {
        int n;
        int n6;
        if (!this.c()) {
            return false;
        }
        if (this.d().toLowerCase().startsWith("slot")) {
            n6 = 0;
            try {
                n6 = Integer.parseInt(this.d().substring(4));
            }
            catch (Exception exception) {
                // empty catch block
            }
            if (n6 >= 1 && Class336.k().aU().i() + 1 == n6) {
                return true;
            }
        }
        if (this.method_1(class424)) {
            return true;
        }
        if (class424.e() || class424.k().e()) {
            return false;
        }
        n6 = this.method_2(class424) ? 1 : 0;
        if (n6 && this.field_4 != -1 && this.field_4 != (n = class424.m())) {
            n6 = 0;
        }
        return n6;
    }

    private boolean method_1(Class424 class424) {
        return Class938.field_6.R().a(this.d().toLowerCase(), class424);
    }

    private boolean method_2(Class424 class424) {
        Class455 class455;
        String string = this.d().toLowerCase();
        if (string.equals(String.valueOf((class455 = class424.k()).h()))) {
            return true;
        }
        return string.equals(class455.a(class424).toLowerCase());
    }

    public int b() {
        return this.field_4;
    }

    public Class842 a(int n) {
        this.field_4 = n;
        return this;
    }

    public JsonObject g() {
        JsonObject jsonObject = new JsonObject();
        String string = this.field_1 + (this.field_4 == -1 ? "" : ":" + this.field_4);
        jsonObject.addProperty("item-id", string);
        jsonObject.addProperty("total-stacks", (Number)this.field_2);
        jsonObject.addProperty("enabled", Boolean.valueOf(this.field_3));
        return jsonObject;
    }

    public void a(JsonObject jsonObject) {
        if (jsonObject.get("item-id") != null) {
            this.field_1 = jsonObject.get("item-id").getAsString();
            this.method_0();
        }
        if (jsonObject.get("total-stacks") != null) {
            this.field_2 = jsonObject.get("total-stacks").getAsInt();
        }
        if (jsonObject.get("enabled") != null) {
            this.field_3 = jsonObject.get("enabled").getAsBoolean();
        }
    }

    public String toString() {
        return this.d();
    }

    @Override
    public void F() {
        this.field_3 = !this.field_3;
    }

    @Override
    public boolean G() {
        return this.field_3;
    }

    @Override
    public void g(boolean bl) {
        this.field_3 = bl;
    }
}

