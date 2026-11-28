/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class336;
import manthe.Class363;
import manthe.Class422;
import manthe.Class441;
import manthe.Class769;
import manthe.Class789;
import manthe.Class835;
import org.lwjgl.opengl.GL11;

public class Class1469
extends Class1405 {
    private final Class133 field_0 = Class133.a(this, "Remove Nausea", true);
    private final Class133 field_1 = Class133.a(this, "Remove Blindness", true);
    private final Class133 field_2 = Class133.a(this, "Remove Slowness", true);
    private final Class133 field_3 = Class133.a((Object)this, "Remove Effects", false, "Removes non-visual effects from slowness\nCan be detected by anti-cheat");
    private float field_4;
    private float field_5;
    private float field_6;

    public Class1469() {
        super("AntiDebuff", -256, Class106.field_3, "Removes negative visual potion effects");
        this.a(this.field_0, this.field_1, this.field_2, this.field_3);
    }

    @Override
    public void b(Class769 class769) {
        Class363 class363;
        if (this.field_0.u().booleanValue()) {
            Class336.k().f(9);
        }
        if (this.field_1.u().booleanValue() && this.field_3.u().booleanValue()) {
            Class336.k().f(15);
        }
        if (this.field_2.u().booleanValue() && (class363 = Class336.k()).a(Class441.h())) {
            if (this.field_3.u().booleanValue()) {
                Class422 class422 = Class336.k().b(Class441.h());
                Class441[] class441Array = Class441.i();
                class441Array[2].a(class363, class363.aw(), class422.h());
            }
            class363.f(2);
        }
    }

    @Override
    public void a(Class835 class835) {
        Class363 class363 = Class336.k();
        if (this.field_1.u().booleanValue() && class363.a(Class441.s()) && class363.b(Class441.s()).f() > 1) {
            class835.getForgeEvent().a(true);
            class835.setDensity(0.1f);
        }
    }

    @Override
    public void a(Class789 class789) {
        Class363 class363 = Class336.k();
        if (this.field_1.u().booleanValue() && class363.a(Class441.s()) && class363.b(Class441.s()).f() > 1) {
            GL11.glFogf(2915, 990.0f);
            GL11.glFogf(2916, 1000.0f);
            class789.getRenderer().a(true);
            if (class789.getRed() == 0.0f) {
                class789.setRed(this.field_4);
            }
            if (class789.getGreen() == 0.0f) {
                class789.setGreen(this.field_5);
            }
            if (class789.getBlue() == 0.0f) {
                class789.setBlue(this.field_6);
            }
        } else {
            this.field_4 = class789.getRed();
            this.field_5 = class789.getGreen();
            this.field_6 = class789.getBlue();
        }
    }
}

