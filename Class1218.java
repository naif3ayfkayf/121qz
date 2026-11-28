/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.Map;
import java.util.UUID;
import manthe.Class1220;
import manthe.Class230;
import manthe.Class33;
import manthe.Class938;

final class Class1218
implements Runnable {
    Class1218() {
    }

    @Override
    public void run() {
        Class1220.method_0(true);
        Class938.a("downloading profiles");
        String string = Class938.field_6.J();
        try {
            if (string.length() == 0) {
                Class938.a("failed to dl profiles");
                Class1220.method_1(null);
                Class1220.method_0(false);
                return;
            }
            Class938.a("parsing profiles");
            JsonReader jsonReader = new JsonReader((Reader)new StringReader(string));
            jsonReader.setLenient(true);
            JsonObject jsonObject = (JsonObject)new Gson().fromJson(jsonReader, JsonObject.class);
            if (jsonObject.has("profiles")) {
                JsonObject jsonObject2 = jsonObject.get("profiles").getAsJsonObject();
                for (Map.Entry entry : jsonObject2.entrySet()) {
                    if (!((JsonElement)entry.getValue()).isJsonObject()) continue;
                    JsonObject jsonObject3 = ((JsonElement)entry.getValue()).getAsJsonObject();
                    Class33 class33 = new Class33("", "");
                    class33.a(jsonObject3);
                    class33.a(UUID.fromString((String)entry.getKey()));
                    Class1220.method_2().add(class33);
                }
                Class1220.method_2().sort(new Class230(this));
            }
            Class1220.method_0(false);
            Class938.a("done!!");
        }
        catch (Exception exception) {
            Class938.a(exception);
            System.out.println(string);
            Class1220.method_0(false);
        }
    }
}

