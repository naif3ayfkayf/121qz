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
import manthe.Class1247;
import manthe.Class1308;
import manthe.Class133;
import manthe.Class136;
import manthe.Class15;
import manthe.Class1516;
import manthe.Class169;
import manthe.Class204;
import manthe.Class336;
import manthe.Class346;
import manthe.Class356;
import manthe.Class390;
import manthe.Class404;
import manthe.Class507;
import manthe.Class887;
import manthe.Class895;
import manthe.Class991;

public class Class1257 {
    private final Set<Class204> field_0 = new HashSet<Class204>();
    public Class133 field_1 = Class133.a(this, "Use Friends", true);
    public Class133 field_2 = Class133.a(this, "Use Alias", true);
    public Class133 field_3 = Class133.a((Object)this, "Spoof alias", false, "This will make the friends name be replaced in chat with their alias and on their regular Nametags as well");
    public Class133 field_4 = Class133.a((Object)this, "Recolor visuals", true, "Re-colors certain render modules to use \"Friends Color\" on friends");
    public Class136 field_5 = Class136.a((Object)this, "Friends Color", new Color(66, 244, 137));
    private static int[] field_6;

    public Class1257() {
        Class1247 class1247 = ((Class991)this.field_3.c()).a().a();
        ((Class991)this.field_3.c()).a().a(new Class887(this, class1247));
        this.field_4.a(new Class169[]{this.field_5});
        this.field_2.a(new Class169[]{this.field_3});
    }

    public Set<Class204> e() {
        return this.field_0;
    }

    public void b(Class204 class204) {
        Class204 class2042 = this.a(class204.a());
        if (class2042 != null) {
            this.field_0.remove(class2042);
        }
        this.field_0.add(class204);
        Class895.field_1.a(class204);
        this.b();
        Class1516.b(Class1308.class).ak();
    }

    public void f() {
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
            Class204 class204 = this.a(string);
            if (class204 != null) {
                this.a(class204);
            } else {
                this.b(new Class204(string, string));
            }
        }
    }

    public void a(Class204 class204) {
        this.field_0.remove(class204);
        Class895.field_1.b(class204);
        this.b();
    }

    public Class204 a(String string) {
        Class204 class204;
        Iterator<Class204> iterator = this.field_0.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class204 = iterator.next()).a().equalsIgnoreCase(string));
        return class204;
    }

    public boolean c(String string) {
        if (!this.field_1.u().booleanValue()) {
            return false;
        }
        Class204 class204 = this.a(string);
        return class204 != null && class204.c();
    }

    public boolean a(Class390 class390) {
        return this.c(class390.S());
    }

    public Class204 a(String string, boolean bl) {
        if (!this.field_1.u().booleanValue() && bl) {
            return null;
        }
        Class204 class204 = this.a(string);
        if (class204 != null && !class204.c()) {
            return null;
        }
        return class204;
    }

    public Class204 b(String string) {
        return this.a(string, true);
    }

    public void a() {
        this.e().clear();
        Class895.field_1.field_2.A().v().clear();
    }

    public void a(JsonArray jsonArray) {
        if (jsonArray.size() == 0) {
            return;
        }
        this.a();
        int n = 0;
        while (n < jsonArray.size()) {
            try {
                JsonElement jsonElement = jsonArray.get(n);
                if (jsonElement.isJsonObject() && !jsonElement.isJsonNull()) {
                    Class204 class204 = new Class204("", "").a(jsonElement.getAsJsonObject());
                    this.b(class204);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++n;
        }
        return;
    }

    public JsonArray c() {
        JsonArray jsonArray = new JsonArray();
        Iterator<Class204> iterator = this.e().iterator();
        while (iterator.hasNext()) {
            Class204 class204 = iterator.next();
            jsonArray.add((JsonElement)class204.d());
        }
        return jsonArray;
    }

    public void b() {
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

    public static void b(int[] nArray) {
        field_6 = nArray;
    }

    public static int[] d() {
        return field_6;
    }

    static {
        if (Class1257.d() != null) {
            Class1257.b(new int[4]);
        }
    }
}

