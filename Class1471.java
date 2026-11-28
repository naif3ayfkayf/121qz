/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.common.collect.Lists;
import java.awt.Color;
import java.util.ArrayList;
import manthe.Class106;
import manthe.Class133;
import manthe.Class136;
import manthe.Class1405;
import manthe.Class1461;
import manthe.Class15;
import manthe.Class169;
import manthe.Class192;
import manthe.Class305;
import manthe.Class332;
import manthe.Class336;
import manthe.Class347;
import manthe.Class356;
import manthe.Class363;
import manthe.Class390;
import manthe.Class404;
import manthe.Class721;
import manthe.Class726;
import manthe.Class752;
import manthe.Class766;
import manthe.Class793;
import manthe.Class821;
import manthe.Class917;
import manthe.Class938;
import org.lwjgl.opengl.GL11;

public class Class1471
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Hide Bots", false, "Doesn't apply chams on bots.");
    private final Class133 field_1 = Class133.a((Object)this, "Colored", false, "Colors entities.");
    private final Class136 field_2 = Class136.a((Object)this, "Visible Color", new Color(255, 0, 0));
    private final Class133 field_3 = Class133.a((Object)this, "Color Behind Walls", true, "Renders a different color when\nplayers are behind walls.");
    private final Class136 field_4 = Class136.a((Object)this, "Invisible Color", new Color(255, 255, 0));
    private boolean field_5;
    private Class390 field_6;
    private int field_7;

    public Class1471() {
        super("Chams", -16711936, Class106.field_3, "Render players through walls.");
        this.a(this.field_0, this.field_1.a(this.field_2, this.field_3.a(new Class169[]{this.field_4})), this.field_2, this.field_3, this.field_4);
    }

    @Override
    public void a(Class726 class726) {
        if (!this.field_5) {
            return;
        }
        if (Class336.t().e()) {
            return;
        }
        Class363 class363 = Class336.k();
        Class404 class404 = class726.getEntity();
        if (class404.equals(class363)) {
            return;
        }
        class726.a(true);
    }

    @Override
    public void a(Class793 class793) {
        if (class793.getClientPlayer().a(Class15.field_4)) {
            return;
        }
        Class305 class305 = (Class305)class793.getForgeEvent();
        if (!this.field_5) {
            return;
        }
        if (Class336.t().e()) {
            return;
        }
        class793.getForgeEvent().a(true);
        class305.c(false);
        class305.e(false);
        class305.d(false);
    }

    @Override
    public void a(Class821 class821) {
        if (this.field_5) {
            if (Class336.t().e()) {
                return;
            }
            Class332 class332 = (Class332)class821.getForgeEvent();
            class332.a(0);
        }
    }

    @Override
    public void a(Class721 class721) {
        if (class721.getEntity().a(Class15.field_3) && !class721.getEntity().a(Class15.field_4) && this.field_1.u().booleanValue() && this.field_5) {
            if (this.field_7 == 1) {
                Class917.a(this.field_3.u() != false ? this.field_4.K() : this.field_2.K());
            }
            if (this.field_7 == 2) {
                Class917.a(this.field_2.K());
            }
        }
    }

    @Override
    public void a(Class752 class752) {
        if (this.field_0.u().booleanValue() && Class938.field_6.t().b((Class404)class752.getEntityPlayer())) {
            return;
        }
        Class1461 class1461 = Class938.field_6.H().b(Class1461.class);
        if (this.field_5 || this.field_7 == 3 || class1461.N() && class1461.S()) {
            return;
        }
        if (!this.field_1.u().booleanValue()) {
            if (class752.getEntityPlayer().a(Class15.field_3) && !class752.getEntityPlayer().a(Class15.field_4)) {
                GL11.glEnable(32823);
                GL11.glPolygonOffset(1.0f, -2500000.0f);
            }
        } else if (class752.getEntityPlayer().d() && class752.getRenderer().d() && !class752.getEntityPlayer().a(Class15.field_4)) {
            if (Class192.c() == 13) {
                class752.a(true);
            }
            Class356 class356 = class752.getEntityPlayer();
            double d3 = class752.getX();
            double d4 = class752.getY();
            double d5 = class752.getZ();
            float f10 = class356.ag() + (class356.U() - class356.ag()) * class752.getPartialTicks();
            GL11.glPushMatrix();
            GL11.glDisable(2929);
            GL11.glDisable(3553);
            Class347.l();
            Class917.a(this.field_3.u() != false ? this.field_4.K() : this.field_2.K());
            ArrayList arrayList = null;
            if (Class192.c() > 13) {
                arrayList = Lists.newArrayList(class752.getRenderer().f());
                class752.getRenderer().f().clear();
            }
            try {
                this.field_5 = true;
                this.field_7 = 1;
                class752.getRenderer().a(class356, d3, d4, d5, f10, class752.getPartialTicks());
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.field_5 = false;
            GL11.glEnable(2929);
            GL11.glEnable(3553);
            if (Class192.c() == 13) {
                this.field_7 = 3;
                GL11.glPushMatrix();
                GL11.glEnable(2896);
                class752.getRenderer().a(class356, d3, d4, d5, f10, class752.getPartialTicks());
                GL11.glDepthMask((boolean)false);
                GL11.glDisable(2896);
                GL11.glPopMatrix();
            }
            this.field_5 = true;
            Class917.a(this.field_2.K());
            GL11.glDisable(3553);
            try {
                this.field_7 = 2;
                class752.getRenderer().a(class356, d3, d4, d5, f10, class752.getPartialTicks());
                this.field_5 = false;
            }
            catch (Exception exception) {
                // empty catch block
            }
            if (Class192.c() > 13) {
                class752.getRenderer().a(arrayList);
            }
            GL11.glEnable(3553);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            Class347.n();
            GL11.glPopMatrix();
            this.field_7 = -1;
            if (!class356.ae()) {
                this.field_6 = class356;
                class356.c(true);
            }
        }
    }

    @Override
    public void a(Class766 class766) {
        if (Class938.field_6.t().b((Class404)class766.getEntityPlayer()) && this.field_0.u().booleanValue()) {
            return;
        }
        if (this.field_1.u().booleanValue()) {
            if (this.field_6 != null) {
                Class356 class356 = class766.getEntityPlayer();
                class356.c(false);
                this.field_6 = null;
            }
            return;
        }
        if (class766.getEntityPlayer().a(Class15.field_3) && !class766.getEntityPlayer().a(Class15.field_4)) {
            GL11.glDisable(32823);
            GL11.glPolygonOffset(1.0f, 2500000.0f);
        }
    }
}

