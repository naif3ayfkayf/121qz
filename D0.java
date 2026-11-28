/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.ds_0;
import manthe.p1;

public class D0
extends ds_0<String, p1> {
    private String l;

    public D0(Object object, String string) {
        super(object, string, null);
    }

    public String a() {
        return this.l;
    }

    @Override
    public void b(String string) {
        this.l = string;
    }

    @Override
    public void a(String string) {
        this.l = string;
    }

    @Override
    public void b(Object object) {
        this.b((String)object);
    }

    @Override
    public Object n() {
        return this.a();
    }
}

