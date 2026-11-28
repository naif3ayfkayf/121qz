/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import manthe.Class1066;
import manthe.Class133;
import manthe.Class1452;
import manthe.Class175;
import manthe.Class255;

public class Class1436
extends Class1452 {
    private String field_0;
    private int field_1 = 0;
    private Class175 field_2 = Class175.a(this, "Delay", "#", "", 1.0, 100.0, 200.0, 1000.0, 1.0);
    private Class133 field_3 = Class133.a(this, "Double Click", false);
    private Class175 field_4 = Class175.a(this, "Double Click\nDelay", "#", "", 1.0, 100.0, 200.0, 1000.0);
    private Class1066 field_5;
    private static int[] field_6;

    public Class1436(String string) {
        this.field_0 = string;
        this.field_3.t().add(this.field_4);
    }

    public String l() {
        return this.field_0;
    }

    public int n() {
        return this.field_1;
    }

    public void d(int n) {
        this.field_1 = n;
    }

    public Class175 m() {
        return this.field_2;
    }

    public void a(Class175 class175) {
        this.field_2 = class175;
    }

    public Class175 k() {
        return this.field_4;
    }

    public void b(Class175 class175) {
        this.field_4 = class175;
    }

    public Class133 q() {
        return this.field_3;
    }

    public void a(Class133 class133) {
        this.field_3 = class133;
    }

    public JsonObject r() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.field_0);
        jsonObject.addProperty("key", (Number)this.field_1);
        jsonObject.add("delay", (JsonElement)this.field_2.m());
        jsonObject.add("double_click_enabled", (JsonElement)this.field_3.m());
        jsonObject.add("double_click", (JsonElement)this.field_4.m());
        return jsonObject;
    }

    public Class1436 a(JsonObject jsonObject) {
        if (jsonObject.get("name") != null && !jsonObject.get("name").isJsonNull()) {
            this.field_0 = jsonObject.get("name").getAsString();
        }
        if (jsonObject.get("key") != null && !jsonObject.get("key").isJsonNull()) {
            this.a(Collections.singletonList(jsonObject.get("key").getAsInt()));
        }
        if (jsonObject.get("double_click_enabled") != null && !jsonObject.get("double_click_enabled").isJsonNull()) {
            this.field_3.a(jsonObject.get("double_click_enabled").getAsJsonObject());
        }
        if (jsonObject.get("double_click") != null && !jsonObject.get("delay").isJsonNull()) {
            this.field_2.a(jsonObject.get("delay").getAsJsonObject());
        }
        if (jsonObject.get("double_click") != null && !jsonObject.get("double_click").isJsonNull()) {
            this.field_4.a(jsonObject.get("double_click").getAsJsonObject());
        }
        return this;
    }

    public Class1066 p() {
        return this.field_5;
    }

    public void a(Class1066 class1066) {
        this.field_5 = class1066;
    }

    @Override
    public void h() {
    }

    @Override
    public String g() {
        return String.format(" %s7[%sr%s%s7]%sr %s", Class255.field_3, Class255.field_3, this.b(this.field_1), Class255.field_3, Class255.field_3, this.l());
    }

    @Override
    public void a(List<Integer> list) {
        if (list.isEmpty()) {
            this.field_1 = 0;
            return;
        }
        this.field_1 = list.get(0);
        super.a(Collections.singletonList(this.field_1));
    }

    @Override
    public boolean j() {
        return false;
    }

    public static void b(int[] nArray) {
        field_6 = nArray;
    }

    public static int[] o() {
        return field_6;
    }

    static {
        if (Class1436.o() != null) {
            Class1436.b(new int[2]);
        }
    }
}

