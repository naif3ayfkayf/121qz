/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class101;
import manthe.Class1061;
import manthe.Class1217;
import manthe.Class1294;
import manthe.Class1297;
import manthe.Class336;
import manthe.Class347;
import manthe.Class725;
import manthe.Class917;
import manthe.Class938;
import org.lwjgl.opengl.GL11;

public class Class1364
extends Class1297 {
    public static Class1364 field_0;
    private Class101 field_1;
    private Class1294 field_2;

    public Class1364(Class1294 class1294) {
        field_0 = this;
        this.field_2 = class1294;
    }

    @Override
    public void a() {
        this.method_0();
    }

    @Override
    public void k() {
        this.method_0();
    }

    private void method_0() {
        if (this.field_1 == null || !this.field_2.ai()) {
            Class1061 class1061 = Class1061.al();
            double d3 = this.f();
            double d4 = this.e();
            Class725.a(Color.WHITE, (float)(this.d() + (d4 *= class1061.field_0.a().doubleValue()) / 2.0 - 10.0), (float)(this.c() + (d3 *= class1061.field_0.a().doubleValue()) / 2.0 - 10.0), "camera", 16.0f, 16.0f, false);
            return;
        }
        if (Class336.s().w() > 0) {
            Class938.field_6.E().c("Disable Optifine AA to use this feature", this.d() + 4.0, this.c() + 4.0, -65536);
            return;
        }
        if (!Class336.s().z()) {
            Class938.field_6.E().c("Enable FBO to use this feature", this.d() + 4.0, this.c() + 4.0, -65536);
            return;
        }
        if (Class336.s().f() || Class336.s().f()) {
            Class938.field_6.E().c("Disable fast render to use this feature", this.d() + 4.0, this.c() + 4.0, -65536);
            return;
        }
        if (this.field_1.g()) {
            Class1061 class1061 = Class1061.al();
            double d5 = this.f();
            double d6 = this.e();
            d5 *= class1061.field_0.a().doubleValue();
            d6 *= class1061.field_0.a().doubleValue();
            boolean bl = GL11.glIsEnabled(3553);
            boolean bl2 = GL11.glIsEnabled(3008);
            boolean bl3 = GL11.glIsEnabled(3042);
            if (bl) {
                Class347.j();
            }
            if (!bl2) {
                Class347.k();
            }
            if (!bl3) {
                Class347.r();
            }
            GL11.glColor4f(0.1f, 0.1f, 0.1f, 0.2f);
            Class917.a((float)this.d(), (float)this.c(), (float)(this.d() + d6), (float)(this.c() + d5));
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_1.a(this.field_2.ai(), this.d() + 0.5, this.c() + 0.5, this.d() + d6 - 0.5, this.c() + d5 - 0.5);
            if (bl) {
                Class347.p();
            }
            if (!bl2) {
                Class347.i();
            }
            if (!bl3) {
                Class347.f();
            }
        }
    }

    public void m() {
        if (Class336.k().e() || Class336.t().e()) {
            return;
        }
        if (!this.field_2.ai() || !this.field_2.b()) {
            return;
        }
        if (this.field_1 != null) {
            Class1061 class1061 = Class1061.al();
            this.field_1.a(1000 / class1061.field_1.a().intValue());
            this.field_1.d(class1061.field_3.u());
            this.field_1.b(class1061.field_2.a().intValue());
            this.field_1.f();
        } else {
            this.field_1 = new Class101();
        }
    }

    @Override
    public void j() {
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 61.0;
    }
}

