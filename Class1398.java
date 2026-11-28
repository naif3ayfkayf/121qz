/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1322;
import manthe.Class138;
import manthe.Class1382;
import manthe.Class172;
import manthe.Class191;
import manthe.Class262;

public class Class1398
extends Class1297 {
    private Class172 field_0;
    private Class1322 field_1 = new Class1322();
    private List<Class1382> field_2 = new ArrayList<Class1382>();
    private Class1382 field_3;
    private static boolean field_4;

    public Class1398(Class172 class172) {
        this.field_0 = class172;
        class172.a(this);
        Class1398 class1398 = this;
        this.field_1.c(new Class262(this, class1398));
        this.a(this.field_1);
    }

    @Override
    public void a() {
        this.o();
        this.field_1.c(this.d());
        this.field_1.a(this.c());
        double d3 = this.field_1.c() + this.field_1.f();
        Iterator<Class1382> iterator = this.m().iterator();
        while (iterator.hasNext()) {
            Class1382 class1382 = iterator.next();
            class1382.c(this.d());
            class1382.a(d3);
            d3 += class1382.f();
        }
        return;
    }

    public void M() {
        this.w().clear();
        this.a(this.field_1);
        Iterator<Class1382> iterator = this.m().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.F().M();
                return;
            }
            Class1382 class1382 = iterator.next();
            Class1382 class13822 = class1382.a(new Class138(this, class1382));
            this.a(new Class1297[]{class13822});
        }
    }

    public JsonObject K() {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        for (Class1382 class1382 : this.field_2) {
            jsonArray.add((JsonElement)class1382.l());
        }
        if (this.field_3 == null) {
            jsonObject.addProperty("selected", (Number)0);
        } else {
            jsonObject.addProperty("selected", (Number)this.field_2.indexOf(this.field_3));
        }
        jsonObject.add("panels", (JsonElement)jsonArray);
        return jsonObject;
    }

    public void a(JsonObject jsonObject) {
        this.field_2.clear();
        if (!jsonObject.has("panels")) {
            return;
        }
        JsonArray jsonArray = jsonObject.get("panels").getAsJsonArray();
        int n = jsonObject.get("selected").getAsInt();
        int n6 = jsonArray.size();
        for (int i = 0; i < n6; ++i) {
            Class1382 class1382 = new Class1382(this, this.method_0());
            class1382.a(jsonArray.get(i).getAsJsonObject());
            this.field_2.add(class1382);
        }
        if (this.field_2.size() > 0) {
            this.field_3 = this.m().get(n);
        }
        this.M();
    }

    private List<Class191> method_0() {
        ArrayList<Class191> arrayList = new ArrayList<Class191>();
        int n = 0;
        while (n < 9) {
            Class191 class191 = new Class191(0);
            arrayList.add(class191);
            ++n;
        }
        return arrayList;
    }

    public void b(Class1382 class1382) {
        this.m().remove(class1382);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        double d3 = this.field_1.f();
        Iterator<Class1382> iterator = this.m().iterator();
        while (iterator.hasNext()) {
            Class1382 class1382 = iterator.next();
            d3 += class1382.f();
        }
        return d3;
    }

    public List<Class1382> m() {
        return this.field_2;
    }

    public Class172 L() {
        return this.field_0;
    }

    public Class1382 N() {
        return this.field_3;
    }

    public void a(Class1382 class1382) {
        this.field_3 = class1382;
    }

    static List method_1(Class1398 class1398) {
        return class1398.method_0();
    }

    static List method_2(Class1398 class1398) {
        return class1398.field_2;
    }

    static Class1382 method_3(Class1398 class1398) {
        return class1398.field_3;
    }

    static Class1382 method_4(Class1398 class1398, Class1382 class1382) {
        class1398.field_3 = class1382;
        return class1398.field_3;
    }

    public static void f(boolean bl) {
        field_4 = bl;
    }

    public static boolean l() {
        return field_4;
    }

    public static boolean J() {
        boolean bl = Class1398.l();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_5(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1398.J()) {
            Class1398.f(true);
        }
    }
}

