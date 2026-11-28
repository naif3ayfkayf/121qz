/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class169;
import manthe.Class945;

public class Class124
extends Class169<String, Class945> {
    private String field_0;

    public Class124(Object object, String string) {
        super(object, string, null);
    }

    public String a() {
        return this.field_0;
    }

    @Override
    public void b(String string) {
        this.field_0 = string;
    }

    @Override
    public void a(String string) {
        this.field_0 = string;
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

