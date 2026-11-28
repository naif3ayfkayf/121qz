/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class288;
import manthe.Class390;
import manthe.Class406;
import manthe.Class634;

public class Class403<T extends Class390>
extends Class406<T> {
    public Class403(Object object) {
        super(object);
    }

    public Class288 g() {
        return new Class288(Class634.method_5(Class403.a.M().field_139, this.b));
    }

    public List<Object> f() {
        return (List)Class634.method_6(Class403.a.M().field_139, this.b);
    }

    public void a(List list) {
        Class634.method_7(Class403.a.M().field_139, this.b, list);
    }

    public void h() {
        Class634.method_8(Class403.a.M().field_139, this.b);
    }

    public boolean a(Class390 class390, float f10, boolean bl) {
        return Class403.a.M().field_139.method_0(this.b, class390.a(), f10, bl);
    }
}

