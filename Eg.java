/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import manthe.D4;
import manthe.ds_0;
import manthe.rh_0;

public class Eg
extends ds_0<List<D4>, rh_0> {
    private final List<D4> l = new ArrayList<D4>();

    public Eg(Object object, String string, rh_0 rh_02) {
        super(object, string, rh_02);
    }

    public List<D4> r() {
        return null;
    }

    @Override
    public void a(List<D4> list) {
    }

    @Override
    public void a(String string) {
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

