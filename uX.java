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
import manthe.AV;
import manthe.bv_0;
import manthe.on;
import manthe.ua_0;

final class uX
implements Runnable {
    uX() {
    }

    @Override
    public void run() {
        ua_0.a(true);
        on.a("downloading profiles");
        String string = on.p.J();
        try {
            if (string.length() == 0) {
                on.a("failed to dl profiles");
                ua_0.a(null);
                ua_0.a(false);
                return;
            }
            on.a("parsing profiles");
            JsonReader jsonReader = new JsonReader((Reader)new StringReader(string));
            jsonReader.setLenient(true);
            JsonObject jsonObject = (JsonObject)new Gson().fromJson(jsonReader, JsonObject.class);
            if (jsonObject.has("profiles")) {
                JsonObject jsonObject2 = jsonObject.get("profiles").getAsJsonObject();
                for (Map.Entry entry : jsonObject2.entrySet()) {
                    if (!((JsonElement)entry.getValue()).isJsonObject()) continue;
                    JsonObject jsonObject3 = ((JsonElement)entry.getValue()).getAsJsonObject();
                    AV aV = new AV("", "");
                    aV.a(jsonObject3);
                    aV.a(UUID.fromString((String)entry.getKey()));
                    ua_0.a().add(aV);
                }
                ua_0.a().sort(new bv_0(this));
            }
            ua_0.a(false);
            on.a("done!!");
        }
        catch (Exception exception) {
            on.a(exception);
            System.out.println(string);
            ua_0.a(false);
        }
    }
}

