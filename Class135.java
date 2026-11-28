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
import java.util.Iterator;
import java.util.List;
import manthe.Class1024;
import manthe.Class1030;
import manthe.Class1066;
import manthe.Class1068;
import manthe.Class1075;
import manthe.Class130;
import manthe.Class144;
import manthe.Class424;
import manthe.Class842;
import manthe.Class945;
import manthe.Class969;

public class Class135
extends Class144<Class842> {
    public final static Color field_0 = new Color(0, 170, 0);
    public final static Color field_1 = new Color(170, 170, 170);
    public final static Color field_2 = new Color(170, 0, 0);
    private final Color field_3;
    private final int field_4;
    protected Class1030 field_5;
    private List<Class842> field_6 = new ArrayList<Class842>();

    private Class135(Object object, String string, Color color, int n, Class1068 class1068) {
        super(object, string, class1068);
        this.field_3 = color;
        this.field_4 = n;
    }

    public static Class135 a(Object object, String string, String string2, Color color, List<Class842> list) {
        return Class135.a(object, string, string2, color, -1, list);
    }

    public static Class135 a(Object object, String string, String string2, Color color, Class842 ... class842Array) {
        return Class135.a(object, string, string2, color, -1, Arrays.asList(class842Array));
    }

    public static Class135 a(Object object, String string, String string2, Color color, int n, List<Class842> list) {
        Class1068 class1068 = new Class1068(string2);
        class1068.b(10.0);
        Class135 class135 = new Class135(object, string, color, n, class1068);
        class135.a(list);
        class1068.a(class135);
        Class135.method_0(class1068, class135, n != -1);
        class135.field_6.addAll(list);
        return class135;
    }

    private static void method_0(Class1068 class1068, Class135 class135, boolean bl) {
        Class1024 class1024 = new Class1024(class135, "Common item names: hand, swords, shovels, axes, pickaxes, blocks, slot[1-9]", "<item name / id>", class135.t(), bl);
        class1068.a(class1024);
    }

    public Color r() {
        return this.field_3;
    }

    public List<Class842> s() {
        return this.field_6;
    }

    @Override
    public void a(List<Class842> list) {
        this.field_6 = list;
    }

    @Override
    public void a(String string) {
    }

    public Class842 b(String string, int n) {
        return this.b(new Class842(string, n));
    }

    public Class842 b(Class842 class842) {
        this.s().add(class842);
        if (this.field_4 == -1) {
            class842.b(-1);
        }
        Class1066 class1066 = new Class1066(false);
        class1066.c(95.0);
        class1066.a(new Class130(1.0, 1.0, 2, 2, new Class969(0, 5, 0, 0)));
        new Class1075(class1066, class842, this);
        this.field_5.d(class1066);
        return class842;
    }

    @Override
    public void a(Class1030 class1030) {
        this.field_5 = class1030;
    }

    @Override
    public void a(Class842 class842) {
        try {
            this.s().remove(class842);
        }
        catch (Exception exception) {
            // empty catch block
        }
        Class945 class945 = null;
        Iterator<Class945> iterator = this.field_5.A().v().iterator();
        block2: while (true) {
            Class1075 class1075;
            Class945 class9452;
            Class945 class9453;
            if (iterator.hasNext()) {
                class9453 = iterator.next();
                if (!(class9453 instanceof Class1066)) continue;
            } else {
                if (class945 != null) {
                    this.field_5.A().a(class945);
                }
                return;
            }
            Class1066 class1066 = (Class1066)class9453;
            Iterator<Class945> iterator2 = class1066.v().iterator();
            do {
                if (!iterator2.hasNext()) continue block2;
            } while (!((class9452 = iterator2.next()) instanceof Class1075) || !(class1075 = (Class1075)class9452).H().equals(class842) && !class1075.H().d().equalsIgnoreCase(class842.d()));
            class945 = class9453;
        }
    }

    @Override
    public boolean a(JsonObject jsonObject) {
        if (!jsonObject.get("id").getAsString().equalsIgnoreCase(this.e())) {
            return super.a(jsonObject);
        }
        if (jsonObject.get("value").isJsonArray()) {
            JsonArray jsonArray = jsonObject.get("value").getAsJsonArray();
            ArrayList<Class842> arrayList = new ArrayList<Class842>(this.s());
            for (Class842 class842 : arrayList) {
                this.a(class842);
            }
            for (Class842 class842 : jsonArray) {
                try {
                    Class842 class8422 = new Class842("", -1);
                    class8422.a(class842.getAsJsonObject());
                    this.b(class8422);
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
        Iterator<Class842> iterator = this.s().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                jsonObject.add("value", (JsonElement)jsonArray);
                return jsonObject;
            }
            Class842 class842 = iterator.next();
            jsonArray.add((JsonElement)class842.g());
        }
    }

    public boolean a(Class424 class424, boolean bl) {
        Class842 class842;
        if (bl && this.field_6.isEmpty()) {
            return false;
        }
        Iterator<Class842> iterator = this.s().iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!(class842 = iterator.next()).a(class424));
        return true;
    }

    public boolean a(Class424 class424) {
        return this.a(class424, false);
    }

    public boolean c(String string) {
        boolean bl = true;
        Iterator<Class842> iterator = this.field_6.iterator();
        while (iterator.hasNext()) {
            Class842 class842 = iterator.next();
            if (!class842.c()) continue;
            if (class842.d().toLowerCase().equals(string.toLowerCase())) {
                return true;
            }
            bl = false;
        }
        return bl;
    }

    public Class842 d(String string) {
        Class842 class842;
        Iterator<Class842> iterator = this.field_6.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class842 = iterator.next()).d().toLowerCase().equals(string.toLowerCase()));
        return class842;
    }

    public int t() {
        return this.field_4;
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
        return this.s();
    }
}

