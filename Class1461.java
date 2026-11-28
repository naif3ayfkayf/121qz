/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.common.collect.Lists;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import manthe.Class106;
import manthe.Class118;
import manthe.Class133;
import manthe.Class136;
import manthe.Class1405;
import manthe.Class1419;
import manthe.Class1421;
import manthe.Class1450;
import manthe.Class15;
import manthe.Class150;
import manthe.Class169;
import manthe.Class184;
import manthe.Class192;
import manthe.Class305;
import manthe.Class332;
import manthe.Class336;
import manthe.Class347;
import manthe.Class356;
import manthe.Class363;
import manthe.Class386;
import manthe.Class390;
import manthe.Class403;
import manthe.Class404;
import manthe.Class498;
import manthe.Class721;
import manthe.Class726;
import manthe.Class766;
import manthe.Class773;
import manthe.Class793;
import manthe.Class821;
import manthe.Class917;
import manthe.Class938;
import manthe.Class967;
import manthe.Class971;
import manthe.Class978;
import org.lwjgl.opengl.GL11;

public class Class1461
extends Class1405 {
    private final Class967 field_0 = new Class967("3D");
    private final Class967 field_1 = new Class967("2D");
    private final Class967 field_2 = new Class967("Outline");
    private final Class967 field_3 = new Class967("Skeleton");
    private final Class150 field_4;
    private final Class136 field_5 = Class136.a((Object)this, "Player Color", new Color(-14368924));
    private final Class133 field_6 = Class133.a((Object)this, "Invisibles", false, "Show invisibles.");
    private final Class1450 field_7 = new Class1450(this, "3D");
    private final Class1419 field_8 = new Class1419(this, "2D");
    private final Class1421 field_9 = new Class1421(this, "Skeleton");
    public Class133 field_10 = Class133.a((Object)this, "Enemy Only", false, "Only render enemies.");
    public Class133 field_11 = Class133.a((Object)this, "Priority Only", false, "Only shows the ESP box on friends/enemies.");
    public Class133 field_12 = Class133.a(this, "Enemies List Only", false);
    public Class133 field_13 = Class133.a(this, "Hide Bots", false);
    public Class133 field_14 = Class133.a((Object)this, "Hitbox", false, "Shows the current entity hitbox size.\n(HitBoxes expansion visible)\n(3D Only)");
    public Class133 field_15 = Class133.a((Object)this, "Show Normal", false, "Shows the true entity hitbox size.\n(3D Only)");
    public Class133 field_16 = Class133.a((Object)this, "Bounding Box", true, "Shows an ESP box that wraps around the players BoundingBox.");
    public Class133 field_17 = Class133.a((Object)this, "Health Bar", false, "Shows a healthbar next to the ESP box");
    public Class133 field_18 = Class133.a((Object)this, "Name", false, "Shows a nametag above the ESP box");
    public Class133 field_19 = Class133.a((Object)this, "Use Displayname", false, "Shows the tab list display name.");
    public Class133 field_20 = Class133.a((Object)this, "Show Background", false, "Renders a box behind the text.");
    public Class133 field_21 = Class133.a((Object)this, "Damage", false, "Shows enemy damage relative to yours");
    public Class386 field_22 = Class336.r();
    private boolean field_23 = false;
    private int field_24 = 0;
    private boolean field_25;

    public Class1461() {
        super("ESP", -16711936, Class106.field_3, "Extra Sensory Perception\nRenders an ESP on players.");
        this.field_14.a(new Class169[]{this.field_15});
        this.field_4 = Class150.a((Object)this, "Mode", this.field_0, this.field_0, this.field_1, this.field_3, this.field_2);
        this.field_16.a(new Class169[]{this.field_11});
        this.field_18.a(this.field_19, this.field_20);
        this.field_4.a(this.field_14, this.field_16, this.field_11, this.field_17, this.field_18);
        this.field_4.a((Class169)this.field_16, this.field_1);
        this.field_4.a((Class169)this.field_11, this.field_1);
        this.field_4.a((Class169)this.field_19, this.field_1);
        this.field_4.a((Class169)this.field_20, this.field_1);
        this.field_4.a((Class169)this.field_17, this.field_1);
        this.field_4.a((Class169)this.field_18, this.field_1);
        this.field_4.a((Class169)this.field_14, this.field_0);
        this.a(this.field_5, this.field_4, this.field_14, this.field_15, this.field_16, this.field_11, this.field_17, this.field_18, this.field_19, this.field_20, this.field_6, this.field_13);
    }

    public boolean S() {
        return this.field_4.v() == this.field_2 && this.field_25;
    }

    @Override
    public void t() {
        if (Class118.e()) {
            return;
        }
        if (this.field_4.v() == this.field_1) {
            this.field_8.t();
        }
    }

    @Override
    public void a(Class766 class766) {
        if (this.field_4.v() == this.field_3) {
            this.field_9.a(class766);
        }
    }

    @Override
    public void a(Class793 class793) {
        if (Class118.e()) {
            return;
        }
        if (Class938.field_6.t().b((Class404)class793.getClientPlayer()) && this.field_13.u().booleanValue()) {
            return;
        }
        if (this.field_10.u().booleanValue() && (this.field_12.u() != false ? !Class938.field_6.b().a(class793.getClientPlayer().S()) : !Class938.field_6.t().a((Class404)class793.getClientPlayer(), false))) {
            return;
        }
        if (this.field_4.v() == this.field_2) {
            if (Class336.t().e()) {
                return;
            }
            if (this.field_25) {
                class793.getForgeEvent().a(true);
                Class305 class305 = (Class305)class793.getForgeEvent();
                class305.c(false);
                class305.e(false);
                class305.d(false);
            }
        }
    }

    @Override
    public void a(Class821 class821) {
        if (Class118.e()) {
            return;
        }
        if (Class938.field_6.t().b(class821.getEntity()) && this.field_13.u().booleanValue()) {
            return;
        }
        if (this.field_10.u().booleanValue() && (this.field_12.u() != false ? !Class938.field_6.b().a(class821.getEntity().S()) : !Class938.field_6.t().a(class821.getEntity(), false))) {
            return;
        }
        if (this.field_4.v() == this.field_2) {
            if (Class336.t().e()) {
                return;
            }
            if (this.field_25) {
                Class332 class332 = (Class332)class821.getForgeEvent();
                class332.a(0);
            }
        }
    }

    @Override
    public void a(Class726 class726) {
        if (Class118.e()) {
            return;
        }
        if (Class938.field_6.t().b(class726.getEntity()) && this.field_13.u().booleanValue()) {
            return;
        }
        if (this.field_10.u().booleanValue() && (this.field_12.u() != false ? !Class938.field_6.b().a(class726.getEntity().S()) : !Class938.field_6.t().a(class726.getEntity(), false))) {
            return;
        }
        if (this.field_4.v() == this.field_2) {
            if (Class336.t().e()) {
                return;
            }
            Class363 class363 = Class336.k();
            Class404 class404 = class726.getEntity();
            if (class404.equals(class363)) {
                return;
            }
            if (this.field_25) {
                class726.a(true);
            }
            return;
        }
        if (this.field_4.v() == this.field_1) {
            this.field_8.a(class726);
        }
    }

    @Override
    public void a(Class773 class773) {
        if (Class118.e()) {
            return;
        }
        if (this.field_4.v() == this.field_1) {
            this.field_8.a(class773);
        }
        if (this.field_4.v() == this.field_3) {
            this.field_9.a(class773);
        }
        if (this.field_4.v() == this.field_0) {
            this.field_7.a(class773);
        }
        if (this.field_4.v() != this.field_2 || !this.field_23 || this.field_24 < 10) {
            return;
        }
        Class336.M().a(0.0);
        Class363 class363 = Class336.k();
        Class498 class498 = class363.i();
        Class978.j();
        int n = GL11.glGenLists(1);
        Class978.b().e();
        GL11.glPushMatrix();
        Class336.M().a(class773.getTicks(), 0);
        GL11.glDisable(2929);
        Class978.b().b(true);
        GL11.glNewList((int)n, 4864);
        GL11.glColor4d(0.0, 0.0, 0.0, 1.0);
        Class917.a(this.field_5.K().getRGB());
        Iterator iterator = class498.k().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Class336.M().a(0.0);
                GL11.glEndList();
                GL11.glPolygonMode(1032, 6913);
                GL11.glCallList((int)n);
                GL11.glPolygonMode(1032, 6912);
                GL11.glCallList((int)n);
                Class978.b().b(false);
                GL11.glPolygonMode(1032, 6914);
                GL11.glCallList((int)n);
                Class978.b().g();
                GL11.glPolygonMode(1032, 6913);
                GL11.glCallList((int)n);
                GL11.glPolygonMode(1032, 6912);
                GL11.glCallList((int)n);
                GL11.glPolygonMode(1032, 6914);
                Class978.b().i();
                GL11.glEnable(2929);
                GL11.glDeleteLists((int)n, 1);
                GL11.glPopMatrix();
                GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
                Class336.M().b(1.0);
                return;
            }
            Object e10 = iterator.next();
            Class404 class404 = new Class404(e10);
            if (Class938.field_6.t().b(class404) && this.field_13.u().booleanValue() || this.field_10.u().booleanValue() && (this.field_12.u() == false ? !Class938.field_6.t().a(class404, false) : !Class938.field_6.b().a(class404.S()))) continue;
            if (class404.equals(class363) || !class404.a(Class15.field_3)) continue;
            GL11.glPushMatrix();
            GL11.glLineWidth(3.0f);
            GL11.glEnable(3042);
            GL11.glEnable(2848);
            GL11.glDisable(3008);
            GL11.glDisable(3553);
            double d3 = class404.T() + (class404.z() - class404.T()) * (double)class773.getTicks() - Class336.r().m();
            double d4 = class404.R() + (class404.l() - class404.R()) * (double)class773.getTicks() - Class336.r().n();
            double d5 = class404.X() + (class404.g() - class404.X()) * (double)class773.getTicks() - Class336.r().j();
            Class403 class403 = new Class403(Class336.r().a(class404).a());
            if (class403.d()) {
                this.field_25 = true;
                Class347.l();
                ArrayList arrayList = null;
                if (Class192.c() > 13) {
                    arrayList = Lists.newArrayList(class403.f());
                    class403.f().clear();
                }
                GL11.glPushMatrix();
                Class336.M().a(0.0);
                class403.a(class404, d3, d4, d5, class773.getTicks(), class773.getTicks());
                Class917.a(this.field_5.K().getRGB());
                GL11.glPopMatrix();
                if (Class192.c() > 13) {
                    class403.a(arrayList);
                }
                Class347.n();
                this.field_25 = false;
            }
            GL11.glDisable(3042);
            GL11.glEnable(3553);
            GL11.glEnable(3008);
            GL11.glPopMatrix();
        }
    }

    public Color a(Object object) {
        if (Class118.e()) {
            return null;
        }
        if (!Class15.field_15.isInstance(object)) {
            return null;
        }
        if (object.equals(Class336.k())) {
            return null;
        }
        if (!this.field_6.u().booleanValue() && Class971.b(new Class390(object))) {
            return null;
        }
        Class390 class390 = new Class390(object);
        if (Class938.field_6.t().b(class390) && this.field_13.u().booleanValue()) {
            return null;
        }
        if (!Class15.field_32.isInstance(object)) {
            return null;
        }
        Class184 class184 = Class938.field_6.t().a(new Class356(object));
        if (class184 == null) {
            class184 = this.field_5.K();
        }
        return class184;
    }

    @Override
    public void a(Class721 class721) {
        if (Class118.e()) {
            return;
        }
        if (this.field_4.v() != this.field_2) {
            return;
        }
        if (this.field_25 && Class192.c() == 13) {
            Class917.a(this.field_5.K());
            return;
        }
        if (!class721.getEntity().a(Class15.field_4) && class721.getEntity().a(Class15.field_3)) {
            this.field_23 = true;
            ++this.field_24;
        }
    }
}

