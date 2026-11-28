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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;
import manthe.Class1218;
import manthe.Class1225;
import manthe.Class1315;
import manthe.Class1428;
import manthe.Class1516;
import manthe.Class281;
import manthe.Class33;
import manthe.Class44;
import manthe.Class90;
import manthe.Class901;
import manthe.Class938;
import manthe.Class941;

public class Class1220 {
    private static List<Class33> field_0;
    private static boolean field_1;
    private static Class281[] field_2;

    public static List<Class33> c() {
        if (field_1) {
            Class938.a("loading public profiles...");
            return new ArrayList<Class33>();
        }
        if (field_0 == null) {
            Class1220.b();
        }
        return field_0;
    }

    public static void b() {
        field_0 = new ArrayList<Class33>();
        Executors.newSingleThreadExecutor().execute(new Class1218());
    }

    public static void a(String string) {
        Class44 class44 = Class938.field_6.l().a(UUID.fromString(string));
        String string2 = new String(Class90.a(Class1.gp(string)));
        if (string2.length() == 0) {
            return;
        }
        try {
            JsonReader jsonReader = new JsonReader((Reader)new StringReader(string2));
            jsonReader.setLenient(true);
            JsonObject jsonObject = (JsonObject)new Gson().fromJson(jsonReader, JsonObject.class);
            JsonObject jsonObject2 = jsonObject.get("profiles").getAsJsonObject();
            Map.Entry entry = (Map.Entry)jsonObject2.entrySet().iterator().next();
            String string3 = (String)entry.getKey();
            JsonObject jsonObject3 = jsonObject2.get(string3).getAsJsonObject();
            jsonObject3.addProperty("is_public", Boolean.valueOf(false));
            jsonObject3.addProperty("uuid", UUID.randomUUID().toString());
            jsonObject3.addProperty("original_uuid", string3);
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

    public static void a(Class1225 class1225) {
        switch (Class901.field_0[class1225.ordinal()]) {
            case 1: {
                field_0.sort(new Class1428());
                break;
            }
            case 2: {
                field_0.sort(new Class941());
                break;
            }
        }
        Class1516.b(Class1315.class).h(0.0);
        Class1516.b(Class1315.class).n();
        Class1516.b(Class1315.class).m();
    }

    public static boolean d() {
        return field_1;
    }

    static boolean method_0(boolean bl) {
        field_1 = bl;
        return field_1;
    }

    static List method_1(List list) {
        field_0 = list;
        return field_0;
    }

    static List method_2() {
        return field_0;
    }

    public static void b(Class281[] class281Array) {
        field_2 = class281Array;
    }

    public static Class281[] e() {
        return field_2;
    }

    static {
        if (Class1220.e() != null) {
            Class1220.b(new Class281[4]);
        }
    }
}

