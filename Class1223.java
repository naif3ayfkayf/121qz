/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import manthe.Class1014;
import manthe.Class1025;
import manthe.Class1116;
import manthe.Class1131;
import manthe.Class1333;
import manthe.Class1516;
import manthe.Class175;
import manthe.Class44;
import manthe.Class895;
import manthe.Class938;
import manthe.Class945;

public class Class1223 {
    private final List<Class44> field_0 = new ArrayList<Class44>();
    private Class44 field_1;

    public List<Class44> d() {
        return this.field_0;
    }

    public Class44 a(String string) {
        Class44 class44;
        Iterator<Class44> iterator = this.field_0.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class44 = iterator.next()).r().equalsIgnoreCase(string));
        return class44;
    }

    public Class44 a(UUID uUID) {
        Class44 class44;
        Iterator<Class44> iterator = this.field_0.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class44 = iterator.next()).l().toString().equalsIgnoreCase(uUID.toString()));
        return class44;
    }

    public Class44 a() {
        if (this.field_1 == null || !this.d().contains(this.field_1)) {
            if (this.d().size() > 0) {
                this.c(this.d().get(0));
            } else {
                Class44 class44 = new Class44("default", "4.06");
                class44.B();
                this.b(class44);
                this.c(class44);
            }
        }
        return this.field_1;
    }

    public Class44 c() {
        return this.field_1;
    }

    public void c(Class44 class44) {
        this.field_1 = class44;
        this.field_1.s();
        Class938.field_6.D().field_4.b(class44.r());
    }

    public void b(Class44 class44) {
        this.field_0.add(class44);
        Class895.field_3.a(class44);
        Class895.field_7.b(class44);
        Class1516.b(Class1333.class).a(class44);
    }

    public void a(Class44 class44) {
        this.field_0.remove(class44);
        Class895.field_3.b(class44);
        Class895.field_7.a(class44);
        Class1516.b(Class1333.class).b(class44);
    }

    public void f() {
        this.field_0.clear();
        Class895.field_3.field_3.A().v().clear();
        Class895.field_7.ao().A().v().clear();
        Class895.field_7.am().A().v().clear();
    }

    public void a(JsonObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        if (jsonObject.entrySet().size() == 0) {
            Class44 class44 = new Class44("default", "4.06");
            class44.B();
            this.b(class44);
            return;
        }
        Iterator iterator = jsonObject.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            JsonObject jsonObject2 = ((JsonElement)entry.getValue()).getAsJsonObject();
            Class44 class44 = new Class44("", "", true).a(jsonObject2);
            this.b(class44);
        }
        return;
    }

    public JsonObject e() {
        JsonObject jsonObject = new JsonObject();
        Iterator<Class44> iterator = this.d().iterator();
        while (iterator.hasNext()) {
            Class44 class44 = iterator.next();
            jsonObject.add(class44.l().toString(), (JsonElement)class44.y());
        }
        return jsonObject;
    }

    public int b() {
        int n = 0;
        Iterator<Class44> iterator = this.field_0.iterator();
        while (iterator.hasNext()) {
            Class44 class44 = iterator.next();
            if (!class44.k()) continue;
            ++n;
        }
        return n;
    }

    public void d(Class44 class44) {
        if (this.a() != null) {
            this.a().B();
        }
        this.c(class44);
        Iterator<Class1025> iterator = Class938.field_6.F().d().iterator();
        block0: while (true) {
            if (!iterator.hasNext()) {
                this.c(class44);
                return;
            }
            Class1025 class1025 = iterator.next();
            Iterator<Class945> iterator2 = class1025.aj().v().iterator();
            while (true) {
                if (!iterator2.hasNext()) continue block0;
                Class945 class945 = iterator2.next();
                if (!(class945 instanceof Class1014)) continue;
                this.method_0((Class1014)class945);
            }
            break;
        }
    }

    private void method_0(Class1014 class1014) {
        Iterator<Class945> iterator = class1014.v().iterator();
        while (iterator.hasNext()) {
            Class1014 class10142;
            Class945 class945 = iterator.next();
            if (class945 instanceof Class1116 && (class10142 = (Class1116)class945).p() != null) {
                ((Class1116)class10142).f((Double)class10142.p().n());
                ((Class1116)class10142).c();
            }
            if (class945 instanceof Class1131 && (class10142 = (Class1131)class945).p() != null) {
                Class175 class175 = (Class175)class10142.p();
                ((Class1131)class10142).h(class175.s());
                ((Class1131)class10142).f(class175.w());
                ((Class1131)class10142).c();
            }
            if (!(class945 instanceof Class1014)) continue;
            this.method_0((Class1014)class945);
        }
        return;
    }
}

