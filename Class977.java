/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import manthe.Class938;

public class Class977 {
    private String field_0;
    private String field_1;
    private boolean field_2;

    public Class977(String string, String string2, boolean bl) {
        this.field_0 = string;
        this.field_1 = string2;
        this.field_2 = bl;
    }

    public Class977(String string, String string2) {
        this(string, string2, false);
    }

    public String b() {
        return this.field_0;
    }

    public String c() {
        if (Class938.field_6.b().field_2.u().booleanValue()) {
            return this.a();
        }
        return this.field_0;
    }

    public void a(String string) {
        this.field_1 = string;
    }

    public String a() {
        return this.field_1;
    }

    public boolean e() {
        return this.field_2;
    }

    public void a(boolean bl) {
        this.field_2 = bl;
        Class938.field_6.N().b();
    }

    public static Class977 a(JsonObject jsonObject) {
        String string = "";
        String string2 = "";
        boolean bl = true;
        if (jsonObject.get("name") != null && !jsonObject.get("name").isJsonNull()) {
            string = jsonObject.get("name").getAsString();
        }
        if (jsonObject.get("alias") != null && !jsonObject.get("alias").isJsonNull()) {
            string2 = jsonObject.get("alias").getAsString();
        }
        if (jsonObject.get("exclusive") != null && !jsonObject.get("exclusive").isJsonNull()) {
            bl = jsonObject.get("exclusive").getAsBoolean();
        }
        return new Class977(string, string2, bl);
    }

    public JsonObject d() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.field_0);
        jsonObject.addProperty("alias", this.field_1);
        jsonObject.addProperty("exclusive", Boolean.valueOf(this.field_2));
        return jsonObject;
    }
}

