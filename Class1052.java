/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import manthe.Class1041;
import manthe.Class336;
import manthe.Class347;
import manthe.Class363;
import manthe.Class364;
import manthe.Class388;
import manthe.Class424;
import org.lwjgl.opengl.GL11;

public class Class1052
extends Class1041 {
    public Class1052() {
        super("Armor HUD", 80.0, 16.0);
    }

    @Override
    public void c(boolean bl) {
        int n;
        Class363 class363 = Class336.k();
        if (class363.e() || class363.i().e()) {
            return;
        }
        this.c(80.0);
        this.b(16.0);
        ArrayList<Class424> arrayList = new ArrayList<Class424>();
        for (n = 3; n >= 0; --n) {
            Object object = class363.aU().g()[n];
            if (object == null) continue;
            arrayList.add(new Class424(object));
        }
        if (class363.a_().d()) {
            arrayList.add(class363.a_());
        }
        if (arrayList.size() < 1) {
            return;
        }
        n = this.Y() ? 1 : 0;
        double d3 = 0.0;
        GL11.glPushMatrix();
        Class388.g();
        Class364 class364 = Class336.J();
        Iterator iterator = arrayList.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Class347.l();
                Class347.r();
                Class347.k();
                GL11.glEnable(3008);
                Class388.h();
                GL11.glPopMatrix();
                super.c(bl);
                return;
            }
            Class424 class424 = (Class424)iterator.next();
            GL11.glPushMatrix();
            float f10 = class364.g();
            GL11.glTranslated((double)(this.t() + d3), (double)this.k(), 0.0);
            class364.a(!bl ? -150.0f : 150.0f);
            class364.a(Class336.m(), Class336.l(), class424, 0, 0);
            class364.b(Class336.m(), Class336.l(), class424, 0, 0);
            class364.a(f10);
            GL11.glPopMatrix();
            d3 += 16.0;
        }
    }
}

