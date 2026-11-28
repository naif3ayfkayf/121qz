/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class4;
import manthe.Class101;
import manthe.Class1025;
import manthe.Class130;
import manthe.Class133;
import manthe.Class137;
import manthe.Class336;
import manthe.Class347;
import manthe.Class917;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;
import org.lwjgl.opengl.GL11;

public class Class1061
extends Class1025 {
    public final Class137 field_0 = Class137.a(this, "Size", "#.#", "", 0.5, 1.0, 2.0);
    public final Class137 field_1 = Class137.a(this, "FPS", "#", "", 1.0, 30.0, 60.0);
    public final Class137 field_2 = Class137.a(this, "FOV", "#", "", 50.0, 90.0, 150.0);
    public final Class133 field_3 = Class133.a(this, "Level view", true);
    public Class101 field_4;
    private static Class1061 field_5;

    public Class1061() {
        super("Rearview", true);
        this.aj().a(new Class130(0.0, 2.0, 5000, 1, new Class969(2, 2, 2, 2)));
        this.c(130.0);
        this.b(20.0);
        this.l(false);
        this.m(false);
        this.ah().add((Class945)this.field_0.c());
        this.ah().add((Class945)this.field_1.c());
        this.ah().add((Class945)this.field_2.c());
        this.ah().add((Class945)this.field_3.c());
        field_5 = this;
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        try {
            this.c(130.0);
            if (!this.e()) {
                return;
            }
            if (this.field_4 == null) {
                return;
            }
            if (Class336.s().w() > 0) {
                Class938.field_6.j().c("Disable Optifine AA to use this feature", this.t(), this.k() + 20.0, -65536);
                return;
            }
            if (!Class336.s().z()) {
                return;
            }
            if (Class336.s().f() || Class336.s().f()) {
                Class938.field_6.j().c("Disable fast render to use this feature", this.t(), this.k() + 20.0, -65536);
                return;
            }
            if (this.field_4.g()) {
                double d3 = 73.0;
                double d4 = 130.0;
                d3 *= this.field_0.a().doubleValue();
                d4 *= this.field_0.a().doubleValue();
                boolean bl2 = GL11.glIsEnabled(3553);
                boolean bl3 = GL11.glIsEnabled(3008);
                boolean bl4 = GL11.glIsEnabled(3042);
                if (bl2) {
                    Class347.j();
                }
                if (!bl3) {
                    Class347.k();
                }
                if (!bl4) {
                    Class347.r();
                }
                GL11.glColor4f(0.1f, 0.1f, 0.1f, 0.2f);
                Class917.a((float)this.t(), (float)(this.k() + 19.5), (float)(this.t() + d4), (float)(this.k() + 19.5 + 130.0));
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                this.field_4.a(true, this.t() + 0.5, this.k() + 19.5 + 0.5, this.t() + d4 - 0.5, this.k() + 19.5 + 130.0 - 0.5);
                if (bl2) {
                    Class347.p();
                }
                if (!bl3) {
                    Class347.i();
                }
                if (!bl4) {
                    Class347.f();
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void am() {
        if (!this.e() || !this.ai() && !Class4.getGuiObject().equals(Class336.x().a())) {
            return;
        }
        if (Class336.k().e() || Class336.t().e()) {
            return;
        }
        if (this.field_4 != null) {
            this.field_4.a((int)(1000.0 / this.field_1.a()));
            this.field_4.d(this.field_3.u());
            this.field_4.b(this.field_2.a().intValue());
            this.field_4.f();
        } else {
            this.field_4 = new Class101();
        }
    }

    public static Class1061 al() {
        return field_5;
    }
}

