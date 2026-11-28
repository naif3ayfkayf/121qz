/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import java.awt.Color;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import manthe.Class1002;
import manthe.Class1014;
import manthe.Class1018;
import manthe.Class1025;
import manthe.Class1050;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1104;
import manthe.Class1109;
import manthe.Class111;
import manthe.Class117;
import manthe.Class126;
import manthe.Class1270;
import manthe.Class222;
import manthe.Class282;
import manthe.Class33;
import manthe.Class336;
import manthe.Class772;
import manthe.Class865;
import manthe.Class895;
import manthe.Class938;
import manthe.Class969;
import manthe.Class988;

public class Class1073
extends Class1025 {
    private final Class1066 field_0;
    private final Class1066 field_1;
    private final Class1066 field_2;
    private final Class1066 field_3;
    private final List<Class33> field_4 = new ArrayList<Class33>();
    private final AtomicInteger field_5 = new AtomicInteger(0);
    private final AtomicInteger field_6 = new AtomicInteger(0);
    private static int[] field_7;

    public Class1073() {
        super("Public Profiles", false);
        this.aj().a(new Class126(0.0, 5.0, 5000, 1, new Class969(0, 5, 0, 5)));
        this.aj().b(210.0);
        ((Class126)this.aj().u()).g();
        this.c(400.0);
        this.b(20.0);
        double d3 = this.q() * 0.3 + 5.0;
        Class1066 class1066 = new Class1066(false);
        class1066.c(this.q());
        class1066.b(20.0);
        class1066.a(new Class126(2.0, 0.0, 5000, 3, new Class969(2, 0, 0, 0)));
        Class1072 class1072 = new Class1072("Public Profiles", Class865.field_0, 1.5);
        class1072.c(128.0);
        class1072.b(20.0);
        class1072.j(false);
        class1066.b(class1072);
        Class1050 class1050 = new Class1050("magnify", 0.35f, 6.0f, 0.0f, true);
        Class1104 class1104 = new Class1104(this, 32, class1050);
        class1104.a("Profile Name/UUID");
        class1104.c(232.0);
        class1104.b(12.0);
        class1104.j(false);
        class1066.b(class1104);
        ((Class1067)class1050).c(25.0);
        ((Class1067)class1050).b(12.0);
        class1050.z().j(false);
        class1050.a(new Class1270(this, class1104));
        class1066.b(class1050);
        this.aj().b(class1066);
        this.field_0 = new Class1066(false);
        this.field_0.c(this.q());
        this.field_0.j(false);
        this.field_0.a(new Class126(0.0, 5.0, 5000, 1, new Class969(5, 0, 0, 0)));
        this.aj().b(this.field_0);
        this.field_1 = new Class1066(false);
        this.field_1.c(this.q());
        this.field_1.j(false);
        this.field_1.a(false);
        this.field_1.a(new Class126(0.0, 5.0, 5000, 1, new Class969(5, 0, 0, 0)));
        this.aj().b(this.field_1);
        this.field_3 = new Class1066(false);
        this.field_3.a(true);
        this.field_2 = new Class1066(false);
        this.field_2.a(false);
        Class1066 class10662 = new Class1066(false);
        class10662.a(new Class126(0.0, 0.0, 5000, 1, new Class969(0, (int)this.q() / 3, 0, 0)));
        class10662.c(this.q());
        class10662.b(20.0);
        class10662.b(this.field_3);
        class10662.b(this.field_2);
        this.aj().b(class10662);
    }

    public void al() {
        this.method_0(this.field_4, this.field_0, this.field_3);
        this.method_0(this.field_4, this.field_1, this.field_2);
    }

    private void method_0(List<Class33> list, Class1066 class1066, Class1066 class10662) {
        Class1067 class1067;
        class1066.c(this.q());
        class1066.b(185.0);
        class1066.a(new Class126(0.0, 5.0, 5000, 1, new Class969(5, 0, 0, 0)));
        class10662.a(new Class126(0.0, 0.0, 5000, 7, new Class969(0, 0, 0, 0)));
        class10662.c(this.q() / 3.0);
        class10662.b(20.0);
        class1066.v().clear();
        class1066.c();
        class10662.v().clear();
        class10662.c();
        double d3 = this.q() * 0.3;
        if (list == null || list.isEmpty()) {
            return;
        }
        Class1014 class1014 = null;
        for (Class33 object2 : list) {
            if (class1014 == null || class1014.v().size() >= 9) {
                class1014 = new Class1066(false);
                class1014.c(class1066.q());
                class1014.b(160.0);
                class1014.a(new Class126(5.0, 5.0, 5000, 3, new Class969(0, 0, 0, 0)));
                ((Class126)class1014.u()).g();
                class1014.a(false);
                class1066.b(class1014);
            }
            Class1109 i = new Class1109(object2, d3);
            class1014.b(i);
            class1014.c();
            class1014.u().b();
        }
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList<Class1067> arrayList = new ArrayList<Class1067>();
        for (int atomicInteger2 = 0; atomicInteger2 < class1066.v().size(); ++atomicInteger2) {
            class1067 = new Class1067(atomicInteger2 + 1 + "", false);
            arrayList.add(class1067);
            int class10672 = atomicInteger2;
            class1067.a(new Class1018(this, arrayList, class1067, class1066, atomicInteger, class10672));
            class1067.c(20.0);
            class1067.b(20.0);
            class10662.b(class1067);
            if (atomicInteger2 < 5) continue;
            class1067.a(false);
        }
        AtomicInteger atomicInteger2 = class10662 == this.field_1 ? this.field_6 : this.field_5;
        atomicInteger2.set(0);
        if (arrayList.size() >= 5) {
            class1067 = new Class1067("<", false);
            class1067.c(20.0);
            class1067.b(20.0);
            class1067.a(class10662);
            class1067.a(new Class1002(this, class1067, arrayList));
            class1067.a(new Class111(this, arrayList, atomicInteger2));
            class10662.v().add(0, class1067);
            Class1067 class10672 = new Class1067(">", false);
            class10672.c(20.0);
            class10672.b(20.0);
            class10672.a(new Class117(this, class10672, atomicInteger2, arrayList));
            class10672.a(new Class222(this, atomicInteger2, arrayList));
            class10662.b(class10672);
            class10662.a(new Class772(this, arrayList, class1067, class10672));
        }
        if (!arrayList.isEmpty()) {
            ((Class1067)arrayList.get(0)).a().a(0, 0, 0);
        }
    }

    @Override
    public void c() {
        this.d(false);
        this.f(false);
        this.Z().a(false);
        Class282 class282 = Class336.p();
        this.a((double)(class282.g() / 2) - this.q() / 2.0 - Class895.field_7.q() / 2.0);
        this.d((double)(class282.h() / 2) - this.b() / 2.0);
        super.c();
    }

    @Override
    public void c(boolean bl) {
        super.c(false);
    }

    public void an() {
        String string = Class938.field_6.J();
        try {
            if (string.length() == 0) {
                this.field_4.clear();
                this.field_0.v().clear();
                Class1072 class1072 = new Class1072("Failed to load profiles", Class865.field_0, 1.0);
                class1072.b(Color.RED);
                this.field_0.b(class1072);
                return;
            }
            this.field_4.clear();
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
                    this.field_4.add(class33);
                }
                this.field_4.sort(new Class988(this));
                this.method_0(this.field_4, this.field_0, this.field_3);
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
            System.out.println(string);
        }
    }

    public List<Class33> ao() {
        return this.field_4;
    }

    public void a(UUID uUID) {
        Iterator<Class33> iterator = this.field_4.iterator();
        while (iterator.hasNext()) {
            Class33 class33 = iterator.next();
            if (!class33.l().toString().equalsIgnoreCase(uUID.toString())) continue;
            iterator.remove();
        }
        return;
    }

    static List method_1(Class1073 class1073) {
        return class1073.field_4;
    }

    static Class1066 method_2(Class1073 class1073) {
        return class1073.field_0;
    }

    static Class1066 method_3(Class1073 class1073) {
        return class1073.field_3;
    }

    static Class1066 method_4(Class1073 class1073) {
        return class1073.field_1;
    }

    static Class1066 method_5(Class1073 class1073) {
        return class1073.field_2;
    }

    static void method_6(Class1073 class1073, List list, Class1066 class1066, Class1066 class10662) {
        class1073.method_0(list, class1066, class10662);
    }

    public static void b(int[] nArray) {
        field_7 = nArray;
    }

    public static int[] am() {
        return field_7;
    }

    static {
        if (Class1073.am() != null) {
            Class1073.b(new int[2]);
        }
    }
}

