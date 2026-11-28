/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.util.List;
import manthe.Class1039;
import manthe.Class1398;
import manthe.Class169;
import manthe.Class191;

public class Class172
extends Class169<List<Class191>, Class1039> {
    private final Class1039 field_0;
    private Class1398 field_1;

    public Class172(Object object, String string, Class1039 class1039) {
        super(object, string, class1039);
        this.field_0 = class1039;
    }

    public static Class172 a(Object object, String string) {
        return new Class172(object, string, new Class1039());
    }

    public List<Class191> r() {
        return this.field_1.N().n();
    }

    @Override
    public void a(List<Class191> list) {
    }

    @Override
    public void a(String string) {
    }

    @Override
    public void a(Class1398 class1398) {
        this.field_1 = class1398;
    }

    @Override
    public JsonObject m() {
        JsonObject jsonObject = this.field_1.K();
        jsonObject.addProperty("id", this.e());
        return jsonObject;
    }

    @Override
    public boolean a(JsonObject jsonObject) {
        this.field_1.a(jsonObject);
        return true;
    }

    @Override
    public void b(Object object) {
        this.a((List)object);
    }

    @Override
    public Object n() {
        return this.r();
    }
}

