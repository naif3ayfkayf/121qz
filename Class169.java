/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1241;
import manthe.Class1297;
import manthe.Class1405;
import manthe.Class1441;
import manthe.Class66;
import manthe.Class938;
import manthe.Class945;
import manthe.Class96;

public abstract class Class169<K, C extends Class945>
implements Class66 {
    private final Object field_0;
    private final String field_1;
    private C field_2;
    private K field_3;
    private Class169 field_4;
    private boolean field_5 = true;
    private Class96 field_6;
    private boolean field_7;
    private Class1297 field_8;
    private List<Class1241> field_9 = new ArrayList<Class1241>();
    private static boolean field_10;

    public Class169(Object object, String string, C c2) {
        this.field_0 = object;
        this.field_1 = string;
        this.field_2 = c2;
        if (object != null) {
            if (object instanceof Class1441) {
                Class938.field_6.T().a(this);
            } else if (!(object instanceof Class1405)) {
                Class938.field_6.o().a(this);
            }
        }
    }

    @Override
    public String H() {
        return this.field_1;
    }

    public abstract K n();

    public abstract void b(K var1);

    public abstract void a(String var1);

    public void b(boolean bl) {
        this.field_7 = bl;
    }

    public boolean g() {
        return this.field_7;
    }

    public void d() {
        if (!this.field_7) {
            Class938.field_6.n();
        }
        for (Class1241 class1241 : this.field_9) {
            class1241.a();
        }
        if (this.field_6 != null) {
            this.field_6.a(this);
        }
    }

    public K b() {
        return this.field_3;
    }

    public void a(K k) {
        this.field_3 = k;
    }

    public C c() {
        return this.field_2;
    }

    protected void method_0(C c2) {
        this.field_2 = c2;
    }

    public Class169 o() {
        return this.field_4;
    }

    public void a(Class169 class169) {
        this.field_4 = class169;
    }

    public String e() {
        return this.field_4 != null ? this.field_4.field_1 + "-" + this.field_1 : this.field_1;
    }

    public Object i() {
        return this.field_0;
    }

    public JsonObject m() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.e());
        if (this.n() != null) {
            jsonObject.addProperty("value", this.n().toString());
        }
        return jsonObject;
    }

    public boolean a(JsonObject jsonObject) {
        if (jsonObject.get("id").getAsString().equalsIgnoreCase(this.e()) && jsonObject.has("value")) {
            this.a(jsonObject.get("value").getAsString());
            this.l();
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.field_5;
    }

    public void a(boolean bl) {
        this.field_5 = bl;
    }

    public void l() {
        Iterator<Class1241> iterator = this.field_9.iterator();
        while (iterator.hasNext()) {
            Class1241 class1241 = iterator.next();
            class1241.a();
        }
        return;
    }

    public void a(Class1241 class1241) {
        this.field_9.add(class1241);
    }

    public void q() {
        this.b(this.b());
    }

    public Class1297 k() {
        return this.field_8;
    }

    public void a(Class1297 class1297) {
        this.field_8 = class1297;
    }

    public void a(Class96 class96) {
        this.field_6 = class96;
    }

    public Class96 j() {
        return this.field_6;
    }

    public static void c(boolean bl) {
        field_10 = bl;
    }

    public static boolean h() {
        return field_10;
    }

    public static boolean p() {
        boolean bl = Class169.h();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_1(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class169.h()) {
            Class169.c(true);
        }
    }
}

