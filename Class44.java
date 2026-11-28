/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import manthe.Class1405;
import manthe.Class1452;
import manthe.Class255;
import manthe.Class938;

public class Class44
extends Class1452 {
    private UUID field_0 = UUID.randomUUID();
    private String field_1;
    private String field_2;
    private JsonObject field_3;
    private long field_4;
    private boolean field_5;
    private JsonObject field_6 = new JsonObject();
    private boolean field_7;
    private int field_8;
    private String field_9;
    private static String[] field_10;

    public Class44(String string, String string2) {
        this(string, string2, false);
    }

    public Class44(String string, String string2, boolean bl) {
        this.field_1 = string;
        this.field_2 = string2;
        this.field_5 = bl;
        this.method_0();
    }

    public void s() {
        JsonArray jsonArray;
        if (this.field_3.get("modules") != null && !this.field_3.get("modules").isJsonNull()) {
            Class938.field_6.H().a(this.field_3.get("modules").getAsJsonArray());
        }
        if (this.field_3.get("favorites") != null && !this.field_3.get("favorites").isJsonNull()) {
            Class938.field_6.A().a(this.field_3.get("favorites").getAsJsonObject());
        }
        if (this.field_3.get("values") != null && !this.field_3.get("values").isJsonNull()) {
            Class938.field_6.o().a(this.field_3.get("values").getAsJsonArray());
        }
        if (this.field_3.get("macros") != null && !this.field_3.get("macros").isJsonNull()) {
            Class938.field_6.f().a(this.field_3.get("macros").getAsJsonArray());
        }
        if (this.field_3.get("search") != null && !this.field_3.get("search").isJsonNull()) {
            jsonArray = this.field_3.get("search").getAsJsonArray();
            Class938.field_6.d().a(jsonArray);
        }
        if (Class938.field_6.D().field_2.u().booleanValue()) {
            this.x();
        }
        Class938.field_6.H().c();
        if (this.field_3.get("frames") != null && !this.field_3.get("frames").isJsonNull()) {
            jsonArray = this.field_3.get("frames").getAsJsonArray();
            JsonArray jsonArray2 = new JsonArray();
            jsonArray2.add((JsonElement)jsonArray);
            Class938.field_6.F().a(jsonArray2);
        }
        if (this.field_3.get("original_uuid") != null && !this.field_3.get("original_uuid").isJsonNull()) {
            this.field_9 = this.field_3.get("original_uuid").getAsString();
        }
    }

    public JsonObject n() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("modules", (JsonElement)Class938.field_6.H().h());
        jsonObject.add("favorites", (JsonElement)Class938.field_6.A().a());
        jsonObject.add("values", (JsonElement)Class938.field_6.o().b());
        jsonObject.add("macros", (JsonElement)Class938.field_6.f().b());
        jsonObject.add("search", (JsonElement)Class938.field_6.d().a());
        jsonObject.add("frames", (JsonElement)Class938.field_6.F().e());
        return jsonObject;
    }

    public void x() {
        Class938.field_6.H().a(this.field_6);
    }

    public List<Class1405> A() {
        return Class938.field_6.H().b(this.field_6);
    }

    public void q() {
        this.field_6 = Class938.field_6.H().b();
    }

    private void method_0() {
        this.field_4 = System.currentTimeMillis();
    }

    public void B() {
        this.field_2 = "4.06";
        this.method_0();
        this.field_3 = this.n();
        this.field_3.add("enabled", (JsonElement)this.field_6);
    }

    public JsonObject v() {
        return this.field_3;
    }

    public void b(JsonObject jsonObject) {
        this.field_3 = jsonObject;
    }

    public UUID l() {
        return this.field_0;
    }

    public void a(UUID uUID) {
        this.field_0 = uUID;
    }

    public String r() {
        return this.field_1;
    }

    public String w() {
        return this.field_2;
    }

    public Class44 a(JsonObject jsonObject) {
        if (jsonObject.get("uuid") != null && !jsonObject.get("uuid").isJsonNull()) {
            this.field_0 = UUID.fromString(jsonObject.get("uuid").getAsString());
        }
        if (jsonObject.get("name") != null && !jsonObject.get("name").isJsonNull()) {
            this.field_1 = jsonObject.get("name").getAsString();
        }
        if (jsonObject.get("version") != null && !jsonObject.get("version").isJsonNull()) {
            this.field_2 = jsonObject.get("version").getAsString();
        }
        if (jsonObject.get("is_public") != null && !jsonObject.get("is_public").isJsonNull()) {
            this.field_7 = jsonObject.get("is_public").getAsBoolean();
        }
        if (jsonObject.get("data") != null && !jsonObject.get("data").isJsonNull() && jsonObject.get("data").isJsonObject()) {
            this.field_3 = jsonObject.get("data").getAsJsonObject();
            if (this.field_3.get("keybinds") != null && !this.field_3.get("keybinds").isJsonNull()) {
                this.a(this.field_3.get("keybinds").getAsJsonArray());
            }
            if (this.field_3.has("enabled")) {
                this.field_6 = this.field_3.getAsJsonObject("enabled");
            }
        }
        if (jsonObject.get("updated") != null) {
            this.a(jsonObject.get("updated").getAsLong());
        }
        if (jsonObject.get("original_uuid") != null && !jsonObject.get("original_uuid").isJsonNull()) {
            this.field_9 = jsonObject.get("original_uuid").getAsString();
        }
        return this;
    }

    public JsonObject y() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uuid", this.field_0.toString());
        jsonObject.addProperty("name", this.field_1);
        jsonObject.addProperty("version", this.field_2);
        this.field_3.add("keybinds", (JsonElement)this.b());
        jsonObject.add("data", (JsonElement)this.field_3);
        jsonObject.addProperty("is_public", Boolean.valueOf(this.field_7));
        jsonObject.addProperty("updated", (Number)this.field_4);
        if (this.field_9 != null) {
            jsonObject.addProperty("original_uuid", this.field_9);
        }
        return jsonObject;
    }

    public long t() {
        return this.field_4;
    }

    public void a(long l) {
        this.field_4 = l;
    }

    public String p() {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MM/dd/yy");
        LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.field_4), ZoneId.systemDefault());
        return dateTimeFormatter.format(localDateTime);
    }

    public boolean o() {
        return this.field_5;
    }

    public void a(boolean bl) {
        this.field_5 = bl;
    }

    @Override
    public void h() {
        Class938.field_6.l().d(this);
    }

    @Override
    public String g() {
        return String.format(" %s7[%sr%s%s7]%sr %s", Class255.field_3, Class255.field_3, this.a(), Class255.field_3, Class255.field_3, this.r());
    }

    @Override
    public void a(List<Integer> list) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        Iterator<Integer> iterator = list.iterator();
        while (true) {
            int n;
            if (!iterator.hasNext()) {
                super.a(arrayList);
                return;
            }
            Integer n6 = iterator.next();
            if (n6 < 0 && (n = n6 + 100) <= 1) continue;
            arrayList.add(n6);
        }
    }

    @Override
    public void c(int n) {
        super.c(n);
    }

    public boolean k() {
        return this.field_7;
    }

    public void b(boolean bl) {
        this.field_7 = bl;
    }

    public int m() {
        return this.field_8;
    }

    public void d(int n) {
        this.field_8 = n;
    }

    @Override
    public boolean j() {
        return Class938.field_6.l().a().equals(this);
    }

    public static void b(String[] stringArray) {
        field_10 = stringArray;
    }

    public static String[] u() {
        return field_10;
    }

    static {
        if (Class44.u() != null) {
            Class44.b(new String[1]);
        }
    }
}

