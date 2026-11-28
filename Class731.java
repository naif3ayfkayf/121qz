/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class432;
import manthe.Class458;
import manthe.Class761;
import manthe.Class938;

public class Class731
extends Class761 {
    private Class432 field_0;
    private Class458 field_1;

    public Class731(Object object, Object object2) {
        this.field_0 = new Class432(object);
        this.field_1 = new Class458(object2);
    }

    public Object getPacketInstance() {
        return this.field_1.a();
    }

    public Class458 getPacket() {
        return this.field_1;
    }

    public void setPacket(Class458 class458) {
        this.field_1 = class458;
    }

    @Override
    public boolean fire() {
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (!class1405.N()) continue;
            class1405.a(this);
        }
        return this.d();
    }

    public Class432 getNetworkManager() {
        return this.field_0;
    }
}

