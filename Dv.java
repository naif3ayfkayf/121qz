/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.util.List;
import manthe.U;
import manthe.ds_0;
import manthe.rF;
import manthe.xy_0;

public class Dv
extends ds_0<List<U>, rF> {
    private final rF m;
    private xy_0 l;

    public Dv(Object object, String string, rF rF2) {
        super(object, string, rF2);
        this.m = rF2;
    }

    public static Dv a(Object object, String string) {
        return new Dv(object, string, new rF());
    }

    public List<U> r() {
        return this.l.N().n();
    }

    @Override
    public void a(List<U> list) {
    }

    @Override
    public void a(String string) {
    }

    @Override
    public void a(xy_0 xy_02) {
        this.l = xy_02;
    }

    @Override
    public JsonObject m() {
        JsonObject jsonObject = this.l.K();
        jsonObject.addProperty("id", this.e());
        return jsonObject;
    }

    @Override
    public boolean a(JsonObject jsonObject) {
        this.l.a(jsonObject);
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

