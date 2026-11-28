/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Random;
import manthe.Class106;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class28;
import manthe.Class336;
import manthe.Class389;
import manthe.Class394;
import manthe.Class769;

public class Class1500
extends Class1405 {
    private final Class28 field_0 = new Class28();
    private final Class28 field_1 = new Class28();
    private final Class389[] field_2;
    private final Random field_3 = new Random();
    private final Class137 field_4 = Class137.a((Object)this, "Frequency", "##", "", 1.0, 30.0, 200.0, "How often you will move");
    private Class389 field_5;

    public Class1500() {
        super("Anti-AFK", 9782004, Class106.field_5);
        Class394 class394 = Class336.s();
        this.field_2 = new Class389[]{class394.j(), class394.A(), class394.g(), class394.n()};
        this.a(this.field_4);
    }

    @Override
    public void b(Class769 class769) {
        if (Class336.x().a(Class15.field_131)) {
            return;
        }
        if (this.field_5 == null) {
            if (Class336.k().aF() != 0.0f || Class336.k().ay() != 0.0f) {
                this.field_0.b(3000L);
                return;
            }
            if (this.field_0.a(this.field_4.a().longValue() * 1000L + (long)this.field_3.nextInt(4000))) {
                this.field_5 = this.field_2[this.field_3.nextInt(this.field_2.length)];
                Class389.a(this.field_5.i(), true);
                Class389.a(this.field_5.i());
                this.field_1.d();
            }
        } else if (this.field_1.a(this.field_3.nextInt(50))) {
            Class389.a(this.field_5.i(), false);
            this.field_5 = null;
            this.field_0.d();
        }
    }
}

