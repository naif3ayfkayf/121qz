/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import manthe.Class938;

public class Class204 {
    private String field_0;
    private String field_1;
    private boolean field_2 = true;

    public Class204(String string, String string2) {
        this.field_0 = string;
        this.field_1 = string2;
    }

    public String a() {
        return this.field_0;
    }

    public String b() {
        if (Class938.field_6.N().field_2.u().booleanValue()) {
            return this.e();
        }
        return this.field_0;
    }

    public void a(String string) {
        this.field_1 = string;
    }

    public String e() {
        return this.field_1;
    }

    public boolean c() {
        return this.field_2;
    }

    public void a(boolean bl) {
        this.field_2 = bl;
        Class938.field_6.N().b();
    }

    public Class204 a(JsonObject jsonObject) {
        if (jsonObject.get("name") != null && !jsonObject.get("name").isJsonNull()) {
            this.field_0 = jsonObject.get("name").getAsString();
        }
        if (jsonObject.get("alias") != null && !jsonObject.get("alias").isJsonNull()) {
            this.field_1 = jsonObject.get("alias").getAsString();
        }
        if (jsonObject.get("target") != null && !jsonObject.get("target").isJsonNull()) {
            this.field_2 = jsonObject.get("target").getAsBoolean();
        }
        return this;
    }

    public JsonObject d() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.field_0);
        jsonObject.addProperty("alias", this.field_1);
        jsonObject.addProperty("target", Boolean.valueOf(this.field_2));
        return jsonObject;
    }
}

