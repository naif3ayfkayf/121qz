/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1405;
import manthe.Class281;
import manthe.Class336;
import manthe.Class386;
import manthe.Class761;
import manthe.Class938;
import org.lwjgl.opengl.GL11;

public class Class773
extends Class761 {
    private final float field_0;
    private static float field_1 = -1.0f;
    private static Class281[] field_2;

    public Class773(float f10) {
        this.field_0 = f10;
    }

    @Override
    public boolean fire() {
        if (this.field_0 == field_1) {
            return false;
        }
        Class386.l();
        for (Class1405 object : Class938.field_6.H().e()) {
            if (!object.N()) continue;
            object.a(this);
        }
        boolean bl = Class336.s().q();
        Class336.s().c(false);
        Class336.M().a(this.field_0, 0);
        for (Class1405 class1405 : Class938.field_6.H().e()) {
            if (!class1405.N()) continue;
            class1405.b(this);
        }
        Class336.s().c(bl);
        if (Class336.s().i() > 0) {
            Class336.M().a(1.0);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        field_1 = this.field_0;
        return this.d();
    }

    public float getTicks() {
        return this.field_0;
    }

    static {
        Class773.a(null);
    }

    public static void a(Class281[] class281Array) {
        field_2 = class281Array;
    }

    public static Class281[] e() {
        return field_2;
    }
}

