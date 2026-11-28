/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1067;
import manthe.Class191;
import manthe.Class336;
import manthe.Class364;
import manthe.Class388;
import manthe.Class424;
import manthe.Class455;
import org.lwjgl.opengl.GL11;

public class Class1046
extends Class1067 {
    private Class455 field_0;
    private int field_1;
    private float field_2 = 1.0f;
    private Class424 field_3;

    public Class1046(int n, boolean bl) {
        super(bl);
        this.a(n);
    }

    @Override
    public void c(boolean bl) {
        super.c(true);
        String string = "";
        if (this.field_3 != null && this.field_3.d()) {
            string = this.field_3.j();
            GL11.glPushMatrix();
            Class364 class364 = Class336.J();
            float f10 = class364.g();
            class364.a(150.0f);
            Class388.h();
            Class388.g();
            double d3 = 1.0f / this.field_2;
            GL11.glScaled((double)this.field_2, (double)this.field_2, (double)this.field_2);
            class364.a(Class336.m(), Class336.l(), this.field_3, (int)((this.t() + 3.0) * d3), (int)((this.k() + 3.0) * d3));
            GL11.glScaled((double)d3, (double)d3, (double)d3);
            Class388.h();
            class364.a(f10);
            GL11.glPopMatrix();
        }
        this.b(string);
    }

    public void a(float f10) {
        this.field_2 = f10;
    }

    public void a(int n) {
        this.field_1 = n;
        this.field_0 = Class455.a(n);
        this.field_3 = this.field_0.d() ? Class424.a(this.field_0) : null;
    }

    public void a(Class455 class455) {
        this.field_1 = class455.h();
        this.field_0 = class455;
        if (class455 != null && class455.d()) {
            this.field_3 = Class424.a(class455);
        }
    }

    public void a(Class424 class424) {
        this.field_0 = class424.k();
        this.field_1 = this.field_0.h();
        this.field_3 = class424;
    }

    public void B() {
        this.field_0 = null;
        this.field_1 = 0;
        this.field_3 = null;
    }

    public Class424 C() {
        return this.field_3;
    }

    public Class455 D() {
        return this.field_0;
    }

    public Class191 x() {
        Class191 class191 = new Class191(this.field_1);
        if (this.field_3 != null) {
            class191.a(this.field_3.m());
        }
        return class191;
    }

    public Class1046 a(Class191 class191) {
        this.field_1 = class191.c();
        this.field_0 = Class455.a(this.field_1);
        if (this.field_0.d()) {
            this.field_3 = Class424.a(this.field_0);
            this.field_3.a(class191.h());
        } else {
            this.field_3 = null;
        }
        return this;
    }
}

