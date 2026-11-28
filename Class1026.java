/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1005;
import manthe.Class1014;
import manthe.Class1025;
import manthe.Class1045;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1117;
import manthe.Class130;
import manthe.Class1516;
import manthe.Class184;
import manthe.Class253;
import manthe.Class32;
import manthe.Class42;
import manthe.Class913;
import manthe.Class938;
import manthe.Class945;
import manthe.Class955;
import manthe.Class969;
import manthe.Class982;

public class Class1026
extends Class1025 {
    private final Class253 field_0;
    private boolean field_1;
    private long field_2 = 0L;
    private Color field_3;

    public Class1026() {
        super("Settings", false);
        this.aj().a(new Class130(0.0, 1.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.field_0 = new Class1066(false);
        this.field_0.a(new Class130(0.0, 1.0, 5000, 1, new Class969(0, 2, 0, 2)));
        this.c(84.0);
        this.b(20.0);
        ((Class1117)Class938.field_6.t().field_27.c()).c(this.q());
        this.field_0.c(this.q() - 5.0);
        Object object = Class938.field_6.t().e();
        int n = ((Class945[])object).length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                object = Class938.field_6.t().field_4;
                ((Class1067)object).b(15.0);
                ((Class1067)object).c(this.field_0.q());
                ((Class1014)object).b("Save your settings");
                ((Class1067)object).a(new Class955(this));
                ((Class1014)object).b("Saves your profiles to the cloud.\nClick this every time you change your settings.");
                ((Class1014)object).a(new Class32(this, (Class1067)object));
                this.field_0.b((Class945)object);
                Class1067 class1067 = new Class1067("Reload", true);
                class1067.a(new Class982(this));
                class1067.b(15.0);
                class1067.c(this.field_0.q());
                class1067.a(new Class1005(this, class1067));
                this.field_0.b(class1067);
                Class1067 class10672 = new Class1067("Reload GUI", true);
                class10672.a(new Class913(this));
                class10672.b(15.0);
                class10672.c(this.field_0.q());
                class10672.a(new Class42(this, class10672));
                this.field_0.b(class10672);
                this.d(this.field_0);
                return;
            }
            Class945 class945 = object[n6];
            this.field_0.b(class945);
            class945.c(this.field_0.q());
            ++n6;
        }
    }

    public void al() {
        this.field_3 = null;
    }

    public void p(boolean bl) {
        Class184 class184 = Class938.field_6.t().field_27.K();
        if (class184.equals(this.field_3)) {
            return;
        }
        Class1516 class1516 = Class938.field_6.H().b(Class1516.class);
        for (Class1025 class1025 : class1516.Y()) {
            if (class1025 instanceof Class1045) {
                if (!Class938.field_6.t().field_27.J()) {
                    if (!this.field_1) continue;
                    this.field_1 = false;
                    continue;
                }
                this.field_1 = true;
            }
            if (bl && !class1025.ai()) continue;
            class1025.a(Class938.field_6.t().field_27.K(), Class938.field_6.t().field_27.J());
        }
        this.field_3 = class184;
        if (bl) {
            this.field_3 = null;
        }
    }

    @Override
    public void c(double d3) {
        super.c(d3);
    }

    static long method_0(Class1026 class1026) {
        return class1026.field_2;
    }

    static long method_1(Class1026 class1026, long l) {
        class1026.field_2 = l;
        return class1026.field_2;
    }
}

