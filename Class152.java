/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.Map;
import java.util.UUID;
import manthe.Class1109;
import manthe.Class1247;
import manthe.Class44;
import manthe.Class90;
import manthe.Class938;

class Class152
implements Class1247 {
    final Class1109 field_0;

    Class152(Class1109 class1109) {
        this.field_0 = class1109;
    }

    @Override
    public void a(int n, int n6, int n10) {
        Class44 class44 = Class938.field_6.l().a(Class1109.method_1(this.field_0).l());
        String string = new String(Class90.a(Class1.gp(Class1109.method_1(this.field_0).l().toString())));
        if (string.length() == 0) {
            return;
        }
        try {
            JsonReader jsonReader = new JsonReader((Reader)new StringReader(string));
            jsonReader.setLenient(true);
            JsonObject jsonObject = (JsonObject)new Gson().fromJson(jsonReader, JsonObject.class);
            JsonObject jsonObject2 = jsonObject.get("profiles").getAsJsonObject();
            Map.Entry entry = (Map.Entry)jsonObject2.entrySet().iterator().next();
            String string2 = (String)entry.getKey();
            JsonObject jsonObject3 = jsonObject2.get(string2).getAsJsonObject();
            jsonObject3.addProperty("is_public", Boolean.valueOf(false));
            jsonObject3.addProperty("uuid", UUID.randomUUID().toString());
            jsonObject3.addProperty("original_uuid", string2);
            if (class44 != null) {
                class44.a(jsonObject3);
            } else {
                Class44 class442 = new Class44("", "");
                class442.a(jsonObject3);
                Class938.field_6.l().b(class442);
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }
}

