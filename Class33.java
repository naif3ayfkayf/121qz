/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import manthe.Class44;

public class Class33
extends Class44 {
    private int field_0;
    private boolean field_1 = false;

    public Class33(String string, String string2) {
        super(string, string2);
    }

    @Override
    public int m() {
        return this.field_0;
    }

    @Override
    public Class44 a(JsonObject jsonObject) {
        super.a(jsonObject);
        if (jsonObject.get("uses") != null) {
            this.field_0 = jsonObject.get("uses").getAsInt();
        }
        return this;
    }

    @Override
    public JsonObject y() {
        JsonObject jsonObject = super.y();
        return jsonObject;
    }

    public boolean C() {
        return this.field_1;
    }

    public void c(boolean bl) {
        this.field_1 = bl;
    }
}

