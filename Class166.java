/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import manthe.Class1024;
import manthe.Class1030;
import manthe.Class1062;
import manthe.Class1066;
import manthe.Class1068;
import manthe.Class130;
import manthe.Class144;
import manthe.Class945;
import manthe.Class969;

public class Class166
extends Class144<Class1062> {
    public final static Color field_0 = new Color(0, 170, 0);
    public final static Color field_1 = new Color(170, 170, 170);
    public final static Color field_2 = new Color(170, 0, 0);
    private final Color field_3;
    private final List<Class1062> field_4 = new ArrayList<Class1062>();
    private final HashMap<Class1062, Class1066> field_5 = new HashMap();
    protected Class1030 field_6;

    private Class166(Object object, String string, Color color, Class1068 class1068) {
        super(object, string, class1068);
        this.field_3 = color;
    }

    public static Class166 a(Object object, String string, String string2, Color color, String ... stringArray) {
        return Class166.a(object, string, string2, "List of Names/Strings", color, Arrays.asList(stringArray));
    }

    public static Class166 a(Object object, String string, String string2, String string3, Color color, List<String> list) {
        Class1068 class1068 = new Class1068(string2);
        class1068.b(10.0);
        Class166 class166 = new Class166(object, string, color, class1068);
        class1068.a(class166);
        Class166.method_0(class1068, class166, string3);
        Iterator<String> iterator = list.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                class166.a(new ArrayList<Class1062>(class166.t()));
                return class166;
            }
            String string4 = iterator.next();
            class166.c(string4);
        }
    }

    private static void method_0(Class1068 class1068, Class166 class166, String string) {
        Class1024 class1024 = new Class1024(class166, string, "<name / string>", 0, false);
        class1068.a(class1024);
    }

    public Color r() {
        return this.field_3;
    }

    public List<Class1062> t() {
        return this.field_4;
    }

    @Override
    public void a(List<Class1062> list) {
        ArrayList<Class1062> arrayList = new ArrayList<Class1062>(this.field_4);
        this.field_4.clear();
        for (Class1062 class1062 : arrayList) {
            this.a(class1062);
        }
        Iterator<Object> iterator = list.iterator();
        while (iterator.hasNext()) {
            Class1062 class1062;
            class1062 = (Class1062)iterator.next();
            this.c(class1062.V());
        }
        return;
    }

    @Override
    public void a(String string) {
    }

    public Class1062 c(String string) {
        Class1066 class1066 = new Class1066(false);
        class1066.c(95.0);
        class1066.a(new Class130(1.0, 1.0, 2, 2, new Class969(0, 5, 0, 0)));
        Class1062 class1062 = new Class1062(class1066, string, this);
        this.t().add(class1062);
        this.field_6.d(class1066);
        this.field_5.put(class1062, class1066);
        return class1062;
    }

    @Override
    public void a(Class1062 class1062) {
        try {
            this.t().remove(class1062);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (this.field_5.containsKey(class1062)) {
            this.field_6.A().a((Class945)this.field_5.get(class1062));
        }
    }

    @Override
    public boolean a(JsonObject jsonObject) {
        if (!jsonObject.get("id").getAsString().equalsIgnoreCase(this.e())) {
            return super.a(jsonObject);
        }
        if (jsonObject.get("value").isJsonArray()) {
            JsonArray jsonArray = jsonObject.get("value").getAsJsonArray();
            ArrayList<Class1062> arrayList = new ArrayList<Class1062>(this.t());
            for (Class1062 class1062 : arrayList) {
                this.a(class1062);
            }
            for (Class1062 class1062 : jsonArray) {
                try {
                    Class1062 class10622 = this.c("");
                    class10622.a(class1062.getAsJsonObject());
                }
                catch (Exception exception) {}
            }
        }
        return true;
    }

    @Override
    public JsonObject m() {
        JsonObject jsonObject = super.m();
        JsonArray jsonArray = new JsonArray();
        Iterator<Class1062> iterator = this.t().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                jsonObject.add("value", (JsonElement)jsonArray);
                return jsonObject;
            }
            Class1062 class1062 = iterator.next();
            jsonArray.add((JsonElement)class1062.H());
        }
    }

    public boolean d(String string) {
        Class1062 class1062;
        Iterator<Class1062> iterator = this.t().iterator();
        do {
            if (iterator.hasNext()) continue;
            return this.t().isEmpty();
        } while (!(class1062 = iterator.next()).G() || !class1062.V().equalsIgnoreCase(string));
        return true;
    }

    public List<String> s() {
        ArrayList<String> arrayList = new ArrayList<String>();
        Iterator<Class1062> iterator = this.t().iterator();
        while (iterator.hasNext()) {
            Class1062 class1062 = iterator.next();
            if (!class1062.G()) continue;
            arrayList.add(class1062.V());
        }
        return arrayList;
    }

    public Class1062 b(String string, int n) {
        return this.c(string);
    }

    @Override
    public void a(Class1030 class1030) {
        this.field_6 = class1030;
    }

    @Override
    public Object a(String string, int n) {
        return this.b(string, n);
    }

    @Override
    public void b(Object object) {
        this.a((List)object);
    }

    @Override
    public Object n() {
        return this.t();
    }
}

