/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class106;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class166;
import manthe.Class205;
import manthe.Class255;
import manthe.Class336;
import manthe.Class363;
import manthe.Class386;
import manthe.Class404;
import manthe.Class466;
import manthe.Class773;
import manthe.Class971;
import org.lwjgl.opengl.GL11;

public class Class1474
extends Class1405 {
    private final Class386 field_0;
    private final Color field_1 = new Color(20, 20, 20, 128);
    private final Class137 field_2 = Class137.a((Object)this, "Scale", "#.#", "", 0.1, 1.0, 1.5, 0.1);
    private final Class133 field_3 = Class133.a(this, "Show distance", true);
    private final Class166 field_4 = Class166.a((Object)this, "Spawner names-whitelist", "Spawners", Class166.field_0, "Zombie", "Skeleton", "Creeper", "Spider");

    public Class1474() {
        super("SpawnerFinder", 9976573, Class106.field_3);
        this.field_0 = Class336.r();
        this.a(this.field_2, this.field_3, this.field_4);
    }

    @Override
    public void a(Class773 class773) {
        boolean bl = GL11.glIsEnabled(3042);
        Class336.M().a(1.0);
        GL11.glPushMatrix();
        if (!bl) {
            GL11.glEnable(3042);
        }
        GL11.glBlendFunc(770, 771);
        GL11.glLineWidth(1.5f);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        double d3 = this.field_0.m();
        double d4 = this.field_0.n();
        double d5 = this.field_0.j();
        Class363 class363 = Class336.k();
        for (Object e10 : Class336.t().h()) {
            Class466 class466;
            String string;
            if (!Class15.field_94.isInstance(e10) || !this.field_4.d(string = (class466 = new Class466(e10)).j().f())) continue;
            String string2 = "";
            if (this.field_3.u().booleanValue()) {
                String string3 = Class255.field_3 + "a[" + Class255.field_3 + "f" + (int)class363.a((double)class466.f(), (double)class466.g(), (double)class466.h()) + Class255.field_3 + "a]" + Class255.field_3 + "r";
                string2 = string2 + string3 + " ";
            }
            string2 = string2 + string + " spawner";
            Class205.a(string2, (double)class466.f() - d3 + 0.5, (double)class466.g() - d4 - 1.0, (double)class466.h() - d5 + 0.5, this.field_2.a(), Class971.b((Class404)class363, (double)class466.f(), (double)class466.g(), class466.h()), -1, this.field_1, 1.4);
        }
        GL11.glDepthMask((boolean)true);
        GL11.glEnable(2929);
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        if (!bl) {
            GL11.glDisable(3042);
        }
        GL11.glPopMatrix();
        Class336.M().b(1.0);
    }
}

