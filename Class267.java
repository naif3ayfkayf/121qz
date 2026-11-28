/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.awt.Color;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import manthe.Class1205;
import manthe.Class1247;
import manthe.Class1324;
import manthe.Class133;
import manthe.Class136;
import manthe.Class15;
import manthe.Class1516;
import manthe.Class336;
import manthe.Class346;
import manthe.Class356;
import manthe.Class390;
import manthe.Class404;
import manthe.Class507;
import manthe.Class895;
import manthe.Class977;
import manthe.Class991;

public class Class267 {
    private final Set<Class977> field_0 = new HashSet<Class977>();
    public Class133 field_1 = Class133.a(this, "Use Enemies", true);
    public Class133 field_2 = Class133.a(this, "Use Alias", true);
    public Class133 field_3 = Class133.a((Object)this, "Spoof alias", false, "This will make the enemies name be replaced in chat with their alias.\nApplies on regular Nametags as well");
    public Class133 field_4 = Class133.a((Object)this, "Use color", true, "Re-colors certain render modules to use \"Enemies Color\" on enemies");
    public Class136 field_5 = Class136.a((Object)this, "Enemies Color", new Color(244, 66, 66));
    private static String field_6;

    public Class267() {
        Class1247 class1247 = ((Class991)this.field_3.c()).a().a();
        ((Class991)this.field_3.c()).a().a(new Class1205(this, class1247));
    }

    public Set<Class977> e() {
        return this.field_0;
    }

    public void b(Class977 class977) {
        Class977 class9772 = this.c(class977.b());
        if (class9772 != null) {
            this.field_0.remove(class9772);
        }
        this.field_0.add(class977);
        Class895.field_2.a(class977);
        this.d();
    }

    public void a() {
        Class507 class507 = Class336.I();
        if (class507.e()) {
            return;
        }
        Class404 class404 = class507.h();
        if (class404.e()) {
            return;
        }
        if (class404.a(Class15.field_32)) {
            Class346 class346 = new Class346(class404);
            String string = class346.S();
            Class977 class977 = this.c(string);
            if (class977 != null) {
                this.a(class977);
            } else {
                this.b(new Class977(string, string));
            }
        }
    }

    public void a(Class977 class977) {
        this.field_0.remove(class977);
        Class895.field_2.b(class977);
        this.d();
    }

    public Class977 c(String string) {
        Class977 class977;
        Iterator<Class977> iterator = this.field_0.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class977 = iterator.next()).b().equalsIgnoreCase(string));
        return class977;
    }

    public boolean a(String string) {
        if (!this.field_1.u().booleanValue()) {
            return false;
        }
        Class977 class977 = this.c(string);
        return class977 != null;
    }

    public boolean a(Class390 class390) {
        return this.a(class390.S());
    }

    public boolean b(Class390 class390) {
        Class977 class977 = this.d(class390.S());
        if (class977 != null) {
            return class977.e();
        }
        return false;
    }

    public Class977 a(String string, boolean bl) {
        if (!this.field_1.u().booleanValue() && bl) {
            return null;
        }
        Class977 class977 = this.c(string);
        if (class977 != null) {
            return null;
        }
        return class977;
    }

    public Class977 d(String string) {
        return this.a(string, true);
    }

    public void c() {
        this.e().clear();
        Class895.field_2.field_2.A().v().clear();
    }

    public void a(JsonArray jsonArray) {
        if (jsonArray.size() == 0) {
            return;
        }
        this.c();
        int n = 0;
        while (true) {
            if (n >= jsonArray.size()) {
                Class1516.b(Class1324.class).ak();
                return;
            }
            try {
                JsonElement jsonElement = jsonArray.get(n);
                if (jsonElement.isJsonObject() && !jsonElement.isJsonNull()) {
                    Class977 class977 = Class977.a(jsonElement.getAsJsonObject());
                    this.b(class977);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++n;
        }
    }

    public JsonArray b() {
        JsonArray jsonArray = new JsonArray();
        Iterator<Class977> iterator = this.e().iterator();
        while (iterator.hasNext()) {
            Class977 class977 = iterator.next();
            jsonArray.add((JsonElement)class977.d());
        }
        return jsonArray;
    }

    public void d() {
        if (Class336.t().e()) {
            return;
        }
        Iterator iterator = Class336.t().j().iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            new Class356(e10).aZ();
        }
        return;
    }

    public static void b(String string) {
        field_6 = string;
    }

    public static String f() {
        return field_6;
    }

    static {
        if (Class267.f() != null) {
            Class267.b("JUHpeb");
        }
    }
}

