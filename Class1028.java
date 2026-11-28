/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1067;
import manthe.Class160;
import manthe.Class201;
import manthe.Class914;
import manthe.Class917;
import manthe.Class945;
import org.lwjgl.opengl.GL11;

public class Class1028
extends Class1067
implements Class914 {
    private boolean field_0 = false;
    private Color field_1;

    public Class1028(String string, boolean bl) {
        super(string, bl);
        this.a(new Class201(this));
        this.a(new Class160(this));
        this.j(false);
        this.z().j(false);
        this.z().b(Color.WHITE);
    }

    @Override
    public void b(Color color) {
        super.b(color);
    }

    @Override
    public void c(boolean bl) {
        if (this.e()) {
            boolean bl2 = GL11.glIsEnabled(3042);
            if (!bl2) {
                GL11.glEnable(3042);
            }
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            float f10 = 0.0f;
            Class917.a(new Color(0x20303030, true), (double)f10, this, 4);
            if (this.field_1 == null) {
                Class917.a(this.f(), this.t() + (double)f10, this.k() + this.b() - (double)f10, this.t() + this.q() - (double)f10, this.k() + this.b() - (double)f10, this.t() + this.q() - (double)f10, this.k() + (double)f10, this.t() + (double)f10, this.k() + (double)f10);
            } else {
                Class917.a(this.f(), this.field_1, this.t() + (double)f10, this.k() + this.b() - (double)f10, this.t() + this.q() - (double)f10, this.k() + this.b() - (double)f10, this.t() + this.q() - (double)f10, this.k() + (double)f10, this.t() + (double)f10, this.k() + (double)f10);
            }
            if (this.g()) {
                Class917.a(new Color(0x30000000, true), this.t() + (double)f10, this.k() + this.b() - (double)f10, this.t() + this.q() - (double)f10, this.k() + this.b() - (double)f10, this.t() + this.q() - (double)f10, this.k() + (double)f10, this.t() + (double)f10, this.k() + (double)f10);
            }
            GL11.glEnable(3553);
            if (!bl2) {
                GL11.glDisable(3042);
            }
            for (Class945 class945 : this.v()) {
                class945.c(bl);
            }
        }
    }

    @Override
    public void F() {
        this.g(!this.G());
    }

    @Override
    public boolean G() {
        return this.field_0;
    }

    @Override
    public void g(boolean bl) {
        this.field_0 = bl;
        this.j(this.G());
        if (this.p() != null) {
            this.p().d();
        }
    }

    public void d(Color color) {
        this.field_1 = color;
    }
}

